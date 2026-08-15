package com.example.wifimon

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.os.Environment
import android.text.method.ScrollingMovementMethod
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import com.example.bridge.DevDbg
import com.example.rtl8xxxu.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.BufferedWriter
import java.io.FileWriter
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock
import java.io.BufferedOutputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.concurrent.withLock

class MainActivity : AppCompatActivity() {
    private lateinit var textViewInfo: TextView
    private lateinit var usbDriver: Rtl8xxxuDriver
    private lateinit var usbManager: UsbManager
    private lateinit var packetLogger: PacketLogger

    private val isReading = AtomicBoolean(false)
    private var readThread: Thread? = null
    private var packetCount = 0
    private var currentChannel = 1

    companion object {
        private const val PERMISSION_REQUEST_CODE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textViewInfo = findViewById(R.id.textViewInfo)
        textViewInfo.movementMethod = ScrollingMovementMethod()

        // Request storage permissions
        if (!checkStoragePermission()) {
            requestStoragePermission()
        }

        packetLogger = PacketLogger(this)

        DevDbg.configFlags = 0
        DevDbg.logAction = { message ->
            runOnUiThread {
                textViewInfo.append("$message\n")
            }
        }

        val usbDevice: UsbDevice = intent
            .getParcelableExtra(UsbManager.EXTRA_DEVICE, UsbDevice::class.java)
            ?: throw IllegalArgumentException("UsbDevice not found in intent extras")

        usbManager = getSystemService(USB_SERVICE) as UsbManager

        usbDriver = deviceTable[UsbDeviceInfo(usbDevice.vendorId, usbDevice.productId)]
            ?.invoke(applicationContext, usbDevice, usbManager)
            ?: throw IllegalStateException("Unsupported UsbDevice")

        lifecycleScope.launch {
            try {
                usbDriver.probe()
                usbDriver.start()
                usbDriver.configureFilter(FIF_PROMISC_IN_BSS or FIF_OTHER_BSS or
                        FIF_FCSFAIL or FIF_CONTROL or FIF_BCN_PRBRESP_PROMISC
                )

                var rcr = usbDriver.read32(REG_RCR)
                rcr = rcr or RCR_ACCEPT_AP           // Accept unicast packets
                rcr = rcr and RCR_ACCEPT_PHYS_MATCH.inv()   // Accept physical MAC matches
                rcr = rcr or RCR_ACCEPT_MCAST        // Accept multicast frames
                rcr = rcr or RCR_ACCEPT_BCAST        // Accept broadcast frames
                rcr = rcr or RCR_ACCEPT_DATA_FRAME   // Accept ALL data frames (CRITICAL for Wi-Fi traffic)
                rcr = rcr or RCR_ACCEPT_CTRL_FRAME   // Accept control frames (RTS, CTS, ACK)
                rcr = rcr or RCR_ACCEPT_MGMT_FRAME   // Accept management frames (Beacons, Probes)
                rcr = rcr and (RCR_CHECK_BSSID_MATCH or RCR_CHECK_BSSID_BEACON or RCR_ACCEPT_CRC32).inv()
                usbDriver.write32(REG_RCR, rcr)

                val RCR_APP_MAX_LEN = (1 shl 28)
                val RCR_APP_AMPDU   = (1 shl 29)

                // rcr = rcr or RCR_APP_MAX_LEN
                // rcr = rcr and RCR_APP_AMPDU.inv()

                // usbDriver.write32(REG_RCR, rcr)

                usbDriver.write16(REG_RXFLTMAP0, 0xffff) // Mgmt frames
                usbDriver.write16(REG_RXFLTMAP1, 0xffff) // Ctrl frames
                usbDriver.write16(REG_RXFLTMAP2, 0xffff) // Data frames (QoS, Null, Data)

                usbDriver.write8(REG_MSR, MSR_LINKTYPE_NONE)
                usbDriver.write8(REG_BEACON_CTRL, BEACON_DISABLE_TSF_UPDATE)

                // usbDriver.write8(REG_RX_PKT_LIMIT, 0x01)
                // usbDriver.write8(REG_RXDMA_AGG_PG_TH, 0x00)

                DevDbg.log("Device initialized and started")
                DevDbg.log("Logging packets to: ${packetLogger.currentFile}")

                startAsyncReadLoop()

                currentChannel = 9
                usbDriver.config(currentChannel, NL80211_CHAN_WIDTH_40, 9, 7)

                while (isActive) {
                    delay(2000)
                    val fileSize = packetLogger.currentFile?.length() ?: 0 / 1024
                    runOnUiThread {
                        textViewInfo.append("Packets: $packetCount | File size: ${fileSize} KB\n")
                    }
                }
            } catch (e: Exception) {
                DevDbg.log("\n!!!\n${e.stackTraceToString()}")
            }
        }
    }

    private fun startAsyncReadLoop() {
        val connection = usbDriver.usbConnection
        val endpoint = usbDriver.pipeIn

        if (endpoint == null) {
            DevDbg.log("pipeIn is null!")
            return
        }

        isReading.set(true)
        readThread = Thread {
            val buffer = ByteArray(usbDriver.rxAggBufSize)

            try {
                while (isReading.get() && !Thread.currentThread().isInterrupted) {
                    val bytesRead = connection.bulkTransfer(endpoint, buffer, buffer.size, 5000)
                    if (bytesRead > 0) {
                        val frameData = buffer.copyOf(bytesRead)
                        processUsbData(frameData, currentChannel)
                    } else if (bytesRead == -1) {
                        // Timeout - continue
                    }
                }
            } catch (e: Exception) {
                DevDbg.log("Read loop exception: ${e.stackTraceToString()}")
            } finally {
                DevDbg.log("Read loop ended")
            }
        }.apply {
            name = "USB-ReadWorker"
            priority = Thread.MAX_PRIORITY
            start()
        }
    }



    private fun checkStoragePermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // For Android 11+, request MANAGE_EXTERNAL_STORAGE
            // You need to add this to manifest and handle intent
            Toast.makeText(this, "Please grant storage permission in settings", Toast.LENGTH_LONG).show()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                PERMISSION_REQUEST_CODE
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Storage permission granted", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Storage permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun processUsbData(data: ByteArray, channel: Int) {
        var offset = 0
        val totalLen = data.size

        // Realtek RX descriptors are typically 24 bytes
        while (offset + 24 <= totalLen) {
            val bb = ByteBuffer.wrap(data, offset, 24).order(ByteOrder.LITTLE_ENDIAN)
            val w0 = bb.int.toLong() and 0xFFFFFFFFL

            val pktlen = ((w0 shr 0) and 0x3FFF).toInt() // Frame payload length
            val drvinfoSz = (((w0 shr 16) and 0xF) * 8).toInt() // Driver info size in bytes
            val shift = ((w0 shr 24) and 0x3).toInt() // EXTRACT SHIFT HERE

            if (pktlen == 0) break // End of aggregated buffer

            // Total size MUST include the shift padding to avoid truncating
            // the frame and misaligning the next packet in the buffer.
            val descSize = 24 + drvinfoSz
            val totalPacketSize = descSize + shift + pktlen

            if (offset + totalPacketSize > totalLen) break

            // Extract this specific frame (Descriptor + Padding + Payload)
            val singlePacket = data.copyOfRange(offset, offset + totalPacketSize)

            packetCount++
            packetLogger.logPacket(singlePacket, channel)

            // Realtek aligns subframes to 8-byte boundaries in USB aggregation
            val alignedLen = (totalPacketSize + 7) and 7.inv()
            offset += alignedLen
        }
    }

    override fun onDestroy() {
        isReading.set(false)
        readThread?.interrupt()
        packetLogger.close()

        usbDriver.stop()
        usbDriver.disconnect()
        DevDbg.configure(0, null)
        super.onDestroy()
    }
}

class PacketLogger(private val context: Context) {
    private val lock = ReentrantLock()
    private var outputStream: DataOutputStream? = null
    var currentFile: File? = null
        private set

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault())

    // PCAP Link-Layer Type for raw IEEE 802.11 frames (without radiotap header)
    private val DLT_IEEE802_11 = 105 // LINKTYPE_IEEE802_11

    init {
        openLogFile()
    }

    private fun openLogFile() {
        try {
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            if (!downloadsDir.exists()) {
                downloadsDir.mkdirs()
            }

            val timestamp = dateFormat.format(Date())
            val fileName = "wifimon_${timestamp}.pcap"
            currentFile = File(downloadsDir, fileName)

            outputStream = DataOutputStream(BufferedOutputStream(
                FileOutputStream(
                    currentFile,
                    true
                )
            ))

            writePcapHeader()

            println("PCAP log file created: ${currentFile?.absolutePath}")
        } catch (e: Exception) {
            println("Failed to open PCAP file: ${e.message}")
            e.printStackTrace()
        }
    }

    /**
     * Writes the 24-byte Global PCAP Header.
     */
    private fun writePcapHeader() {
        val stream = outputStream ?: return
        try {
            stream.writeInt(0xa1b2c3d4.toInt()) // Magic number (big-endian)
            stream.writeShort(2)                 // Major version: 2
            stream.writeShort(4)                 // Minor version: 4
            stream.writeInt(0)                   // GMT to local correction
            stream.writeInt(0)                   // Accuracy of timestamps
            stream.writeInt(65535)               // Max length of captured packets (snapshot length)
            stream.writeInt(DLT_IEEE802_11)      // Data link type (105 = IEEE 802.11 wireless)
            stream.flush()
        } catch (e: Exception) {
            println("Failed to write PCAP header: ${e.message}")
        }
    }

    fun logPacket(data: ByteArray, channel: Int) {
        if (data.size < 24) return // Must contain 24-byte RX Descriptor

        lock.withLock {
            try {
                var stream = outputStream
                if (stream == null) {
                    openLogFile()
                    stream = outputStream ?: return
                }

                // --- Read Word 0 (Little-Endian) ---
                val w0 = (data[0].toLong() and 0xFFL) or
                        ((data[1].toLong() and 0xFFL) shl 8) or
                        ((data[2].toLong() and 0xFFL) shl 16) or
                        ((data[3].toLong() and 0xFFL) shl 24)

                // --- Extract Bitfields ---
                var pktLen = (w0 and 0x3FFFL).toInt()          // Bits 0..13: Exact 802.11 frame length
                val crc32Err = ((w0 shr 14) and 0x1L).toInt()  // Bit 14: CRC32 error flag
                val drvinfoSz = ((w0 shr 16) and 0xFL).toInt()  // Bits 16..19: Driver info size (*8 bytes)
                val shift = ((w0 shr 24) and 0x3L).toInt()     // Bits 24..25: Alignment shift (0-3 bytes)

                // Skip packets with hardware CRC errors if desired
                if (crc32Err != 0) return

                // Calculate true start of IEEE 802.11 Header
                val headerOffset = 24 + (drvinfoSz * 8) + shift

                // Strip the 4-byte trailing FCS/CRC if included in pktLen
                // if (pktLen > 4) {
                //    pktLen -= 4
                // }

                // Sanity check buffer boundaries
                if (headerOffset + pktLen > data.size || pktLen <= 0) return

                // --- PCAP Record Header (16 bytes, Big-Endian) ---
                val currentTimeMillis = System.currentTimeMillis()
                val tsSec = (currentTimeMillis / 1000).toInt()
                val tsUsec = ((currentTimeMillis % 1000) * 1000).toInt()

                stream.writeInt(tsSec)   // Timestamp seconds
                stream.writeInt(tsUsec)  // Timestamp microseconds
                stream.writeInt(pktLen)  // Captured length
                stream.writeInt(pktLen)  // Original length

                // --- Write Pure IEEE 802.11 Payload ---
                stream.write(data, headerOffset, pktLen)
                stream.flush()

            } catch (e: Exception) {
                println("Failed to log packet: ${e.message}")
            }
        }
    }

    fun close() {
        lock.withLock {
            try {
                outputStream?.close()
                outputStream = null
                println("PCAP log file closed")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}