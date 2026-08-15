package com.example.rtl8xxxu

import android.content.Context
import android.hardware.usb.UsbConstants
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbEndpoint
import android.hardware.usb.UsbManager
import android.hardware.usb.UsbRequest
import android.system.OsConstants
import com.example.bridge.DevDbg
import kotlinx.coroutines.delay
import java.nio.ByteBuffer
import java.util.BitSet
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.locks.ReentrantLock


abstract class Rtl8xxxuDriver(
    protected val context: Context,
    usbDevice: UsbDevice,
    usbManager: UsbManager
) {
    val usbConnection = usbManager.openDevice(usbDevice)
        ?: throw IllegalStateException("Failed to open USB device")
    val usbInterface0 = usbDevice.getInterface(0)

    init {
        check(usbConnection.claimInterface(usbInterface0, true)) { "Failed to claim interface 0" }
    }

    /* rtl8xxxu_priv */
    object hwFeature { var maxBw = 0 }
    val rxLock = ReentrantLock()
    val rxRequests = mutableListOf<UsbRequest>()
    val rxBuffers = mutableMapOf<UsbRequest, ByteBuffer>()
    var shutdown = AtomicBoolean(true)
    var macAddr: ByteArray = ByteArray(6)
    var chipName = ""
    var chipVendor = ""
    var packageType = 0
    var chipCut = 0
    var romRev = 0
    var isMultiFunc = false
    var hasWifi = false
    var hasBluetooth = false
    var enableBluetooth = false
    var hasGps = false
    var hiPa = false
    var vendorUmc = 0
    var vendorSmic = 0
    var hasPolarityCtrl = false
    var hasEeprom = false
    var bootEeprom = false
    var usbInterrupts = 0
    var epTxHighQueue = 0
    var epTxNormalQueue = 0
    var epTxLowQueue = 0
    var rxBufAggregation = 0
    var cckAgcReportType = 0
    var cckNewAgc = 0
    var defaultCrystalCap = 0
    var rfeType = 0
    var pipeInterrupt: UsbEndpoint? = null
    var pipeIn: UsbEndpoint? = null
    var pipeOut: Array<UsbEndpoint?> = arrayOfNulls(TXDESC_QUEUE_MAX)
    var outEp: Array<UsbEndpoint?> = arrayOfNulls(RTL8XXXU_OUT_ENDPOINTS)
    var epTxCount = 0
    var rfPaths = 0
    var rxPaths = 0
    var txPaths = 0
    var rege94 = 0
    var rege9c = 0
    var regeb4 = 0
    var regebc = 0
    var regrcr = 0
    var nextMbox = 0
    var nrOutEps = 0
    var firmware: FirmwareHeader? = null
    var firmwareSize = 0
    val usbBufferMutex = Any()
    val usbBuffer = ByteArray(4)
    var efuseWifiRaw = ByteArray(EFUSE_MAP_LEN)
    var addaBackup = IntArray(RTL8XXXU_ADDA_REGS)
    var macBackup = IntArray(RTL8XXXU_MAC_REGS)
    var bbBackup = IntArray(RTL8XXXU_BB_REGS)
    var bbRecoveryBackup = IntArray(RTL8XXXU_BB_REGS)
    var rtlChip = 0
    var noPape = 0
    object cfoTracking {
        var adjust = false
        var atcStatus = 0
        var cfoTail = arrayOfNulls<Int>(2)
        var crystalCap = 0
        var packetCount = 0
        var packetCountPre = 0
    }
    var macIdMap = BitSet(RTL8XXXU_MAX_MAC_ID_NUM)
    var camMap = BitSet(RTL8XXXU_MAX_SEC_CAM_NUM)

    /* rtl8xxxu_fileops */
    abstract val writeNBlockSize: Int
    abstract val rxAggBufSize: Int
    abstract val txDescSize: Int
    abstract val rxDescSize: Int
    abstract val hasS0s1: Boolean
    abstract val hasTxReport: Boolean
    abstract val gen2ThermalMeter: Boolean
    abstract val needsFullInit: Boolean
    abstract val initRegRxfltmap: Boolean
    abstract val initRegPktLifeTime: Int
    abstract val initRegHmtfr: Boolean
    abstract val supportsConcurrent: Int
    abstract val hwFeatureReport: Boolean
    abstract val ampduMaxTime: Int
    abstract val ustimeTsfEdca: Int
    abstract val maxAggrNum: Int
    abstract val supportsAp: Boolean
    abstract val maxMacidNum: Int
    abstract val maxSecCamNum: Int
    abstract val adda1tInit: Int
    abstract val adda1tPathOn: Int
    abstract val adda2tPathOnA: Int
    abstract val adda2tPathOnB: Int
    abstract val trxffBoundary: Int
    abstract val pbpRx: Int
    abstract val pbpTx: Int
    abstract val mactable: Map<Int, Int> // reg, val
    abstract val totalPageNum: Int
    abstract val pageNumHi: Int
    abstract val pageNumLo: Int
    abstract val pageNumNorm: Int
    abstract val lastLltEntry: Int

    /* rtl8xxxu_driver */
    val name = DRIVER_NAME
    suspend fun probe() {
        // Skipping untested check
        parseUsb()
        identifyChip()
        readEfuse()
        dumpEfuse()
        parseEfuse()
        printChipinfo()
        loadFirmware()
        initDevice()
        // Skipping mac80211 related code
        initLed()
    }
    fun disconnect() {
        deinitLed()
        powerOff()
    }

    /* rtl8xxxu_ops */
    fun addChanctx() {}
    fun removeChanctx() {}
    fun changeChanctx() {}
    fun switchVifChanctx() {}
    fun tx() {}
    fun wakeTxQueue() {}
    fun addInterface() {}
    fun removeInterface() {}
    suspend fun config(channel: Int, channelWidth: Int, centerFreq: Int, centerFreq1: Int) {
        // Skipping the logging
        // Skipping setTxPower()
        configChannel(channel, channelWidth, centerFreq, centerFreq1)
    }
    fun confTx() {}
    fun bssInfoChanged() {}
    fun startAp() {}
    fun configureFilter(flags: Int) {
        DevDbg.log("${::configureFilter.name}:" +
                " changedFlags ${flags.toString(16).padStart(8, '0')}")

        var rcr = regrcr

        rcr = if ((flags and FIF_FCSFAIL) != 0) rcr or RCR_ACCEPT_CRC32
        else rcr and RCR_ACCEPT_CRC32.inv()

        rcr = if ((flags and FIF_BCN_PRBRESP_PROMISC) != 0)
            rcr and (RCR_CHECK_BSSID_BEACON or RCR_CHECK_BSSID_MATCH).inv()
        else rcr or RCR_CHECK_BSSID_BEACON or RCR_CHECK_BSSID_MATCH;

        /*
        if (priv->vifs[0] && priv->vifs[0]->type == NL80211_IFTYPE_AP)
        rcr &= ~(RCR_CHECK_BSSID_MATCH | RCR_CHECK_BSSID_BEACON);
        */

        rcr = if ((flags and FIF_CONTROL) != 0) rcr or RCR_ACCEPT_CTRL_FRAME
        else rcr and RCR_ACCEPT_CTRL_FRAME.inv()

        rcr = if ((flags and FIF_OTHER_BSS) != 0) rcr or RCR_ACCEPT_AP
        else rcr and RCR_ACCEPT_AP.inv()

        rcr = if ((flags and FIF_PSPOLL) != 0) rcr or RCR_ACCEPT_PM
        else rcr and RCR_ACCEPT_PM.inv()

        write32(REG_RCR, rcr)
        regrcr = rcr
    }
    fun setRtsThreshold() {}
    fun start() {
        enableRf()
        shutdown.set(false)
        // TODO: TX & RX URB setup
        write16(REG_RXFLTMAP2, 0xffff)
        write16(REG_RXFLTMAP1, 0xffff) /* Added */
        write16(REG_RXFLTMAP0, 0xffff)
        write32Mask(REG_OFDM0_XA_AGC_CORE1, OFDM0_X_AGC_CORE1_IGI_MASK, 0x1e)
    }
    fun stop() {
        write8(REG_TXPAUSE, 0xff)

        write16(REG_RXFLTMAP0, 0x0000)
        write16(REG_RXFLTMAP2, 0x0000)

        shutdown.set(true)

        write8(REG_TXPAUSE, 0xff)

        disableRf()

        if(usbInterrupts != 0) write32(REG_USB_HIMR, 0)
    }
    fun swScanStart() {
        var val8 = read8(REG_BEACON_CTRL)
        val8 = val8 or BEACON_DISABLE_TSF_UPDATE
        write8(REG_BEACON_CTRL, val8)
    }
    fun swScanComplete() {
        var val8 = read8(REG_BEACON_CTRL)
        val8 = val8 and BEACON_DISABLE_TSF_UPDATE.inv()
        write8(REG_BEACON_CTRL, val8)
    }
    fun setKey() {}
    fun ampduAction() {}
    fun staStatistics() {}
    fun getAntenna() {}
    fun setTim() {}
    fun staAdd() {}
    fun staRemove() {}


    /* rtl8xxxu_fileops */
    abstract fun identifyChip()
    open fun readEfuse() {
        var val8: Int
        var val16: Int
        var val32: Int
        var wordMask: Int
        var header: Int
        var extheader: Int
        var efuseAddr: Int
        var offset: Int

        val16 = read16(REG_9346CR)
        if ((val16 and EEPROM_ENABLE) != 0) hasEeprom = true
        if ((val16 and EEPROM_BOOT) != 0) bootEeprom = true

        if (isMultiFunc) {
            val32 = read32(REG_EFUSE_TEST)
            val32 = (val32 and EFUSE_SELECT_MASK.inv()) or EFUSE_WIFI_SELECT
            write32(REG_EFUSE_TEST, val32)
        }

        DevDbg.log(RTL8XXXU_DEBUG_EFUSE, ::readEfuse.name,
            "Booting from " + if(bootEeprom) "EEPROM" else "EFUSE")

        write8(REG_EFUSE_ACCESS, EFUSE_ACCESS_ENABLE)

        val16 = read16(REG_SYS_ISO_CTRL)
        if ((val16 and SYS_ISO_PWC_EV12V) == 0)
            write16(REG_SYS_ISO_CTRL, val16 or SYS_ISO_PWC_EV12V)

        val16 = read16(REG_SYS_FUNC)
        if ((val16 and SYS_FUNC_ELDR) == 0)
            write16(REG_SYS_FUNC, val16 or SYS_FUNC_ELDR)

        val16 = read16(REG_SYS_CLKR)
        if (((val16 and SYS_CLK_LOADER_ENABLE) == 0) or ((val16 and SYS_CLK_ANA8M) == 0))
            write16(REG_SYS_CLKR, val16 or SYS_CLK_LOADER_ENABLE or SYS_CLK_ANA8M)

        efuseWifiRaw.fill(0xff.toByte())

        efuseAddr = 0
        while (efuseAddr < EFUSE_REAL_CONTENT_LEN_8723A) {
            var mapAddr: Int

            header = readEfuse8(efuseAddr++)
            if (header == 0xff) break

            if ((header and 0x1f) == 0x0f) {
                offset = (header and 0xe0) shr 5
                extheader = readEfuse8(efuseAddr++)
                if ((extheader and 0x0f) == 0x0f) continue
                offset = offset or ((extheader and 0xf0) shr 1)
                wordMask = extheader and 0x0f
            } else {
                offset = (header shr 4) and 0x0f
                wordMask = header and 0x0f
            }

            mapAddr = offset * 8
            for (i in 0 until EFUSE_MAX_WORD_UNIT) {
                if ((wordMask and (1 shl i)) != 0) {
                    mapAddr += 2
                    continue
                }

                val8 = readEfuse8(efuseAddr++)
                check (mapAddr < EFUSE_MAP_LEN - 1) {
                    "Illegal mapAddr (${mapAddr.toString(16).padStart(4, '0')}), efuse corrupt!"
                }
                efuseWifiRaw[mapAddr++] = val8.toByte()

                efuseWifiRaw[mapAddr++] = readEfuse8(efuseAddr++).toByte()
            }
        }
        write8(REG_EFUSE_ACCESS, EFUSE_ACCESS_DISABLE)
    }
    abstract fun parseEfuse()
    abstract fun loadFirmware()
    protected fun loadFirmware(firmwareFile: String) {
        val inputStream = context.assets.open(firmwareFile)
        val bytes = inputStream.readBytes()
        inputStream.close()
        check (bytes.isNotEmpty()) { "Failed to load assets/$firmwareFile" }

        firmware = FirmwareHeader(bytes)
        firmwareSize = bytes.size - 32

        when (firmware!!.signature and 0xfff0) {
            0x92e0, 0x92c0, 0x88e0, 0x88c0, 0x5300, 0x2300, 0x88f0, 0x10b0, 0x92f0 -> {}
            else -> throw IllegalStateException(
                "Invalid firmware signature: 0x${firmware!!.signature.toHexString()}"
            )
        }

        DevDbg.log("Firmware revision ${firmware!!.majorVersion}.${firmware!!.minorVersion}" +
                " (signature 0x${firmware!!.signature.toString(16).padStart(4, '0')})")
    }
    abstract fun powerOn()
    abstract fun powerOff()
    open fun reset8051() {
        var val8: Int
        val sysFunc: Int

        val8 = read8(REG_RSV_CTRL + 1) and (1 shl 0).inv()
        write8(REG_RSV_CTRL + 1, val8)

        sysFunc = read16(REG_SYS_FUNC) and SYS_FUNC_CPU_ENABLE.inv()
        write16(REG_SYS_FUNC, sysFunc)

        val8 = read8(REG_RSV_CTRL + 1) or (1 shl 0)
        write8(REG_RSV_CTRL + 1, val8)

        write16(REG_SYS_FUNC, sysFunc or SYS_FUNC_CPU_ENABLE)
    }
    open fun lltInit() {
        var val32: Int

        val32 = read32(REG_AUTO_LLT) or AUTO_LLT_INIT_LLT
        write32(REG_AUTO_LLT, val32)

        var i = 500
        while (i > 0) {
            val32 = read32(REG_AUTO_LLT)
            if ((val32 and AUTO_LLT_INIT_LLT) == 0) break
            uDelay(3)
            i--
        }
        check(i != 0) { "LLT table init failed" }
    }
    open fun initPhyBb() {
        var val32: Int

        if (txPaths == 1 && rxPaths == 2) {
            val32 = read32(REG_FPGA0_TX_INFO)
            val32 = val32 and ((1 shl 0) or (1 shl 1)).inv()
            val32 = val32 or (1 shl 1)
            write32(REG_FPGA0_TX_INFO, val32)

            val32 = read32(REG_FPGA1_TX_INFO)
            val32 = val32 and 0x300033.inv()
            val32 = val32 or 0x200022
            write32(REG_FPGA1_TX_INFO, val32)

            val32 = read32(REG_CCK0_AFE_SETTING)
            val32 = val32 and CCK0_AFE_RX_MASK.inv()
            val32 = val32 and 0x00ffffff
            val32 = val32 or 0x40000000
            val32 = val32 or CCK0_AFE_RX_ANT_B
            write32(REG_CCK0_AFE_SETTING, val32)

            val32 = read32(REG_OFDM0_TRX_PATH_ENABLE)
            val32 = val32 and (OFDM_RF_PATH_RX_MASK or OFDM_RF_PATH_TX_MASK).inv()
            val32 = val32 or (OFDM_RF_PATH_RX_A or OFDM_RF_PATH_RX_B or
                    OFDM_RF_PATH_TX_B)
            write32(REG_OFDM0_TRX_PATH_ENABLE, val32)

            val32 = read32(REG_OFDM0_AGC_PARM1)
            val32 = val32 and ((1 shl 4) or (1 shl 5)).inv()
            val32 = val32 or (1 shl 4)
            write32(REG_OFDM0_AGC_PARM1, val32)

            val32 = read32(REG_TX_CCK_RFON)
            val32 = val32 and ((1 shl 27) or (1 shl 26)).inv()
            val32 = val32 or (1 shl 27)
            write32(REG_TX_CCK_RFON, val32)

            val32 = read32(REG_TX_CCK_BBON)
            val32 = val32 and ((1 shl 27) or (1 shl 26)).inv()
            val32 = val32 or (1 shl 27)
            write32(REG_TX_CCK_BBON, val32)

            val32 = read32(REG_TX_OFDM_RFON)
            val32 = val32 and ((1 shl 27) or (1 shl 26)).inv()
            val32 = val32 or (1 shl 27)
            write32(REG_TX_OFDM_RFON, val32)

            val32 = read32(REG_TX_OFDM_BBON)
            val32 = val32 and ((1 shl 27) or (1 shl 26)).inv()
            val32 = val32 or (1 shl 27)
            write32(REG_TX_OFDM_BBON, val32)

            val32 = read32(REG_TX_TO_TX)
            val32 = val32 and ((1 shl 27) or (1 shl 26)).inv()
            val32 = val32 or (1 shl 27)
            write32(REG_TX_TO_TX, val32)

            setCrystalCap(defaultCrystalCap)

            if (rtlChip == RTL8192E)
                write32(REG_AFE_XTAL_CTRL, 0x000f81fb)
        }
    }
    abstract suspend fun initPhyRf()
    suspend fun initPhyRf(table: List<Pair<Int, Int>>, rfpath: Int) {
        var val32: Int
        var val16: Int
        var rfsiRfenv: Int
        var regSwCtrl: Int
        var regIntOe: Int
        var regHssiParm2: Int

        when(rfpath) {
            // RF_A
            0 -> {
                regSwCtrl = REG_FPGA0_XA_RF_SW_CTRL
                regIntOe = REG_FPGA0_XA_RF_INT_OE
                regHssiParm2 = REG_FPGA0_XA_HSSI_PARM2
            }
            // RF_B
            1 -> {
                regSwCtrl = REG_FPGA0_XB_RF_SW_CTRL
                regIntOe = REG_FPGA0_XB_RF_INT_OE
                regHssiParm2 = REG_FPGA0_XB_HSSI_PARM2
            }
            else -> throw IllegalStateException("Unsupported RF path $rfpath")
        }

        rfsiRfenv = read16(regSwCtrl) and FPGA0_RF_RFENV

        val32 = read32(regIntOe)
        val32 = val32 or (1 shl 20) /* 0x10 << 16 */
        write32(regIntOe, val32)
        uDelay(1)

        val32 = read32(regIntOe)
        val32 = val32 or (1 shl 4)
        write32(regIntOe, val32)
        uDelay(1)
        
        val32 = read32(regHssiParm2)
        val32 = val32 and FPGA0_HSSI_3WIRE_ADDR_LEN.inv()
        write32(regHssiParm2, val32)
        uDelay(1)

        val32 = read32(regHssiParm2)
        val32 = val32 and FPGA0_HSSI_3WIRE_DATA_LEN.inv()
        write32(regHssiParm2, val32)
        uDelay(1)

        initRfRegs(table, rfpath)

        val16 = read16(regSwCtrl)
        val16 = val16 and FPGA0_RF_RFENV.inv()
        val16 = val16 or rfsiRfenv
        write16(regSwCtrl, val16)
    }
    abstract fun phyInitAntennaSelection()
    open suspend fun phyLcCalibrate() {
        var val32: Int
        var rfAmode = 0
        var rfBmode = 0
        var lstf: Int

        lstf = read32(REG_OFDM1_LSTF)

        if ((lstf and OFDM_LSTF_MASK) != 0) {
            val32 = lstf and OFDM_LSTF_MASK.inv()
            write32(REG_OFDM1_LSTF, val32)

            rfAmode = readRfreg(0, RF6052_REG_AC) // RF_A

            writeRfreg(0, RF6052_REG_AC, (rfAmode and 0x8ffff) or 0x10000) // RF_A

            if (txPaths > 1) {
                rfBmode = readRfreg(1, RF6052_REG_AC) // RF_B
                writeRfreg(1, RF6052_REG_AC, (rfBmode and 0x8ffff) or 0x10000) // RF_B
            }
        } else {
            write8(REG_TXPAUSE, 0xff)
        }

        if (hasS0s1)
            writeRfreg(0, RF6052_REG_S0S1, 0xdfbe0) // RF_A

        val32 = readRfreg(0, RF6052_REG_MODE_AG) or 0x08000 // RF_A
        writeRfreg(0, RF6052_REG_MODE_AG, val32) // RF_A

        uDelay(100)

        if (hasS0s1)
            writeRfreg(0, RF6052_REG_S0S1, 0xdffe0) // RF_A

        if ((lstf and OFDM_LSTF_MASK) != 0) {
            write32(REG_OFDM1_LSTF, lstf)
            writeRfreg(0, RF6052_REG_AC, rfAmode) // RF_A

            if (txPaths > 1)
                writeRfreg(1, RF6052_REG_AC, rfBmode) // RF_B
        } else {
            write8(REG_TXPAUSE, 0x00)
        }
    }
    abstract suspend fun phyIqCalibrate()
    /*
    open suspend fun configChannel(channel: Int, channelWidth: Int, centerFreq: Int, centerFreq1: Int) {
        var val32: Int
        var val8: Int
        var subchannel: Int
        var channel = channel
        var ht = true
        var rfModeBw: Int
        var secChAbove: Int

        rfModeBw = read16(REG_WMAC_TRXPTCL_CTL) and WMAC_TRXPTCL_CTL_BW_MASK.inv()

        /* HACK ? */

        subchannel = 0

        when(channelWidth) {
            // Skipping implementing NL80211_CHAN_WIDTH_20_NOHT
            NL80211_CHAN_WIDTH_20 -> {
                rfModeBw = rfModeBw or WMAC_TRXPTCL_CTL_BW_20
                subchannel = 0

                val32 = read32(REG_FPGA0_RF_MODE)
                val32 = val32 and FPGA_RF_MODE.inv()
                write32(REG_FPGA0_RF_MODE, val32)

                val32 = read32(REG_FPGA1_RF_MODE)
                val32 = val32 and FPGA_RF_MODE.inv()
                write32(REG_FPGA1_RF_MODE, val32)

                val32 = read32(REG_OFDM0_TX_PSDO_NOISE_WEIGHT)
                val32 = val32 and ((1 shl 30) or (1 shl 31)).inv()
                write32(REG_OFDM0_TX_PSDO_NOISE_WEIGHT, val32)
            }
            NL80211_CHAN_WIDTH_40 -> {
                rfModeBw = rfModeBw or WMAC_TRXPTCL_CTL_BW_40

                if (centerFreq1 >
                centerFreq) {
                    secChAbove = 1
                    channel += 2
                    subchannel = 2
                } else {
                    secChAbove = 0
                    channel -= 2
                    subchannel = 1
                }

                val32 = read32(REG_FPGA0_RF_MODE) or FPGA_RF_MODE
                write32(REG_FPGA0_RF_MODE, val32)

                val32 = read32(REG_FPGA1_RF_MODE) or FPGA_RF_MODE
                write32(REG_FPGA1_RF_MODE, val32)

                /*
                 * Set Control channel to upper or lower. These settings
                 * are required only for 40MHz
                 */
                val32 = read32(REG_CCK0_SYSTEM) and CCK0_SIDEBAND.inv()
                if (secChAbove == 0)
                    val32 = val32 or CCK0_SIDEBAND
                write32(REG_CCK0_SYSTEM, val32)

                val32 = read32(REG_OFDM1_LSTF) and OFDM_LSTF_PRIME_CH_MASK.inv() /* 0xc00 */
                val32 = if (secChAbove != 0) val32 or OFDM_LSTF_PRIME_CH_LOW
                else val32 or OFDM_LSTF_PRIME_CH_HIGH
                write32(REG_OFDM1_LSTF, val32)

                val32 = read32(REG_FPGA0_POWER_SAVE)
                val32 = val32 and (FPGA0_PS_LOWER_CHANNEL or FPGA0_PS_UPPER_CHANNEL).inv()
                val32 = if (secChAbove != 0) val32 or FPGA0_PS_UPPER_CHANNEL
                else val32 or FPGA0_PS_LOWER_CHANNEL
                write32(REG_FPGA0_POWER_SAVE, val32)
            }
        }

        for (i in RF_A until rfPaths) {
            val32 = readRfreg(i, RF6052_REG_MODE_AG)
            val32 = val32 and MODE_AG_CHANNEL_MASK.inv()
            val32 = val32 or channel
            writeRfreg(i, RF6052_REG_MODE_AG, val32)
        }

        write16(REG_WMAC_TRXPTCL_CTL, rfModeBw)
        write8(REG_DATA_SUBCHANNEL, subchannel)

        if (ht) val8 = 0x0e
        else val8 = 0x0a

        write8(REG_SIFS_CCK + 1, val8)
        write8(REG_SIFS_OFDM + 1, val8)

        write16(REG_R2T_SIFS, 0x0808)
        write16(REG_T2T_SIFS, 0x0a0a)

        for (i in RF_A until rfPaths) {
            val32 = readRfreg(i, RF6052_REG_MODE_AG)
            val32 = val32 and MODE_AG_BW_MASK.inv()
            when (channelWidth) {
                NL80211_CHAN_WIDTH_80 -> val32 = val32 or MODE_AG_BW_80MHZ_8723B
                NL80211_CHAN_WIDTH_40 -> val32 = val32 or MODE_AG_BW_40MHZ_8723B
                else -> val32 = val32 or MODE_AG_BW_20MHZ_8723B
            }
            writeRfreg(i, RF6052_REG_MODE_AG, val32)
        }

        dumpCurrentChannelConfig()
    }
    */
    open suspend fun configChannel(channel: Int, channelWidth: Int, centerFreq: Int, centerFreq1: Int) {
        var val32: Int
        var val8: Int
        var subchannel = 0
        var ht = true
        var rfModeBw: Int
        var secChAbove: Int

        // Preserve the pristine target physical channel for the RF hardware synthesizer
        val targetChannel = channel

        rfModeBw = read16(REG_WMAC_TRXPTCL_CTL) and WMAC_TRXPTCL_CTL_BW_MASK.inv()

        when (channelWidth) {
            NL80211_CHAN_WIDTH_20 -> {
                rfModeBw = rfModeBw or WMAC_TRXPTCL_CTL_BW_20
                subchannel = 0

                val32 = read32(REG_FPGA0_RF_MODE) and FPGA_RF_MODE.inv()
                write32(REG_FPGA0_RF_MODE, val32)

                val32 = read32(REG_FPGA1_RF_MODE) and FPGA_RF_MODE.inv()
                write32(REG_FPGA1_RF_MODE, val32)

                val32 = read32(REG_OFDM0_TX_PSDO_NOISE_WEIGHT) and ((1 shl 30) or (1 shl 31)).inv()
                write32(REG_OFDM0_TX_PSDO_NOISE_WEIGHT, val32)
            }
            NL80211_CHAN_WIDTH_40 -> {
                rfModeBw = rfModeBw or WMAC_TRXPTCL_CTL_BW_40

                if (centerFreq1 > centerFreq) {
                    secChAbove = 1
                    subchannel = 2
                } else {
                    secChAbove = 0
                    subchannel = 1
                }

                val32 = read32(REG_FPGA0_RF_MODE) or FPGA_RF_MODE
                write32(REG_FPGA0_RF_MODE, val32)

                val32 = read32(REG_FPGA1_RF_MODE) or FPGA_RF_MODE
                write32(REG_FPGA1_RF_MODE, val32)

                val32 = read32(REG_CCK0_SYSTEM) and CCK0_SIDEBAND.inv()
                if (secChAbove == 0) val32 = val32 or CCK0_SIDEBAND
                write32(REG_CCK0_SYSTEM, val32)

                val32 = read32(REG_OFDM1_LSTF) and OFDM_LSTF_PRIME_CH_MASK.inv()
                val32 = if (secChAbove != 0) val32 or OFDM_LSTF_PRIME_CH_LOW
                else val32 or OFDM_LSTF_PRIME_CH_HIGH
                write32(REG_OFDM1_LSTF, val32)

                val32 = read32(REG_FPGA0_POWER_SAVE) and (FPGA0_PS_LOWER_CHANNEL or FPGA0_PS_UPPER_CHANNEL).inv()
                val32 = if (secChAbove != 0) val32 or FPGA0_PS_UPPER_CHANNEL
                else val32 or FPGA0_PS_LOWER_CHANNEL
                write32(REG_FPGA0_POWER_SAVE, val32)
            }
        }

        // Apply MAC Bandwidth and Subchannel parameters
        write16(REG_WMAC_TRXPTCL_CTL, rfModeBw)
        write8(REG_DATA_SUBCHANNEL, subchannel)

        val8 = if (ht) 0x0e else 0x0a
        write8(REG_SIFS_CCK + 1, val8)
        write8(REG_SIFS_OFDM + 1, val8)
        write16(REG_R2T_SIFS, 0x0808)
        write16(REG_T2T_SIFS, 0x0a0a)

        // Tune the RF Synthesizer using the exact target channel and proper bandwidth mask
        for (i in RF_A until rfPaths) {
            var rfRegVal = readRfreg(i, RF6052_REG_MODE_AG)

            rfRegVal = rfRegVal and MODE_AG_CHANNEL_MASK.inv()
            rfRegVal = rfRegVal and MODE_AG_BW_MASK.inv()

            rfRegVal = rfRegVal or targetChannel

            rfRegVal = when (channelWidth) {
                NL80211_CHAN_WIDTH_80 -> rfRegVal or MODE_AG_BW_80MHZ_8723B
                NL80211_CHAN_WIDTH_40 -> rfRegVal or MODE_AG_BW_40MHZ_8723B
                else -> rfRegVal or MODE_AG_BW_20MHZ_8723B
            }

            writeRfreg(i, RF6052_REG_MODE_AG, rfRegVal)
        }

        dumpCurrentChannelConfig()
    }
    abstract fun parseRxDesc()
    abstract fun parsePhystats()
    abstract fun initAggregation()
    abstract fun initStatistics()
    abstract fun initBurst()
    abstract fun enableRf()
    abstract fun disableRf()
    open fun usbQuirks() {
        val val32 = read32(REG_TXDMA_OFFSET_CHK) or TXDMA_OFFSET_DROP_DATA_EN
        write32(REG_TXDMA_OFFSET_CHK, val32)
    }
    abstract fun setTxPower(channel: Int, ht40: Boolean)
    abstract fun updateRateMask()
    abstract fun reportConnect()
    abstract fun reportRssi()
    abstract fun fillTxdesc()
    abstract fun setCrystalCap(crystalCap: Int)
    abstract fun cckRssi()
    abstract fun ledClassdevBrightnessSet(brightness: Int)


    private fun parseUsb() {
        var j = 0
        for (i in 0 until usbInterface0.endpointCount) {
            val ep = usbInterface0.getEndpoint(i)
            DevDbg.log(RTL8XXXU_DEBUG_USB, ::parseUsb.name,
                    "Endpoint addr 0x${ep.address.toString(16).padStart(2, '0')}," +
                    " dir 0x${ep.direction.toString(16).padStart(2, '0')}," +
                    " num 0x${ep.endpointNumber.toString(16).padStart(2, '0')}" +
                    " type 0x${ep.type.toString(16).padStart(2, '0')}")
            when {
                ep.direction == UsbConstants.USB_DIR_IN &&
                ep.type == UsbConstants.USB_ENDPOINT_XFER_BULK -> {
                    check(pipeIn == null) { "Too many IN pipes" }
                    pipeIn = ep
                }
                ep.direction == UsbConstants.USB_DIR_OUT &&
                ep.type == UsbConstants.USB_ENDPOINT_XFER_INT -> {
                    check(pipeInterrupt == null) { "Too many INTERRUPT pipes" }
                    pipeInterrupt = ep
                }
                ep.direction == UsbConstants.USB_DIR_OUT &&
                ep.type == UsbConstants.USB_ENDPOINT_XFER_BULK -> {
                    check(j < RTL8XXXU_OUT_ENDPOINTS) { "Too many OUT pipes" }
                    outEp[j++] = ep
                }
            }
        }
        nrOutEps = j
    }

    protected fun identifyVendor2Bits(vendor: Int) {
        chipVendor = when (vendor) {
            SYS_CFG_VENDOR_ID_TSMC -> "TSMC"
            SYS_CFG_VENDOR_ID_SMIC -> "SMIC"
            SYS_CFG_VENDOR_ID_UMC -> "UMC"
            else -> "unknown"
        }
    }
    protected fun configEndpointsSie() {
        val val16 = read16(REG_NORMAL_SIE_EP_TX)
        if ((val16 and NORMAL_SIE_EP_TX_HIGH_MASK) != 0) {
            epTxHighQueue = 1
            epTxCount++
        }
        if ((val16 and NORMAL_SIE_EP_TX_NORMAL_MASK) != 0){
            epTxNormalQueue = 1
            epTxCount++
        }
        if ((val16 and NORMAL_SIE_EP_TX_LOW_MASK) != 0) {
            epTxLowQueue = 1
            epTxCount++
        }
    }
    protected fun configEndpointsNoSie() {
        check (nrOutEps in 1..6) { "Unsupported USB TX endpoints" }
        if (nrOutEps >= 3) {
            epTxLowQueue = 1
            epTxCount++
        }
        if (nrOutEps >= 2) {
            epTxNormalQueue = 1
            epTxCount++
        }
        if (nrOutEps >= 1) {
            epTxHighQueue = 1
            epTxCount++
        }
    }

    private fun readEfuse8(offset: Int): Int {
        var i: Int
        var val8: Int
        var val32: Int

        write8(REG_EFUSE_CTRL + 1, offset and 0xff)
        val8 = read8(REG_EFUSE_CTRL + 2) and 0xfc
        val8 = val8 or (offset shr 8) and 0x03
        write8(REG_EFUSE_CTRL + 2, val8)

        val8 = read8(REG_EFUSE_CTRL + 3)
        write8(REG_EFUSE_CTRL + 3, val8 and 0x7f)

        val32 = read32(REG_EFUSE_CTRL)
        i = 0
        while (i < RTL8XXXU_MAX_REG_POLL) {
            val32 = read32(REG_EFUSE_CTRL)
            if ((val32 and (1 shl 31)) != 0) break
            i++
        }

        check (i != RTL8XXXU_MAX_REG_POLL) {
            "readEFuse8(offset=${offset.toString(16).padStart(4, '0')}) failed"
        }

        uDelay(50)
        val32 = read32(REG_EFUSE_CTRL)

        return val32 and 0xff
    }

    private fun dumpEfuse() {
        DevDbg.log(RTL8XXXU_DEBUG_EFUSE, "Dumping efuse for RTL$chipName ($EFUSE_MAP_LEN bytes):")
        DevDbg.log(RTL8XXXU_DEBUG_EFUSE, efuseWifiRaw
            .joinToString(" ", "[", "]") {
                "0x%02x".format(it)
            }
        )
    }

    private fun printChipinfo() {
        val cut = ('A'.code + chipCut).toChar()
        DevDbg.log("RTL$chipName rev $cut ($chipVendor) romver $romRev,")
        DevDbg.log("${txPaths}T${rxPaths}R, TX queues $epTxCount,")
        DevDbg.log("WiFi=$hasWifi, BT=$hasBluetooth, GPS=$hasGps, HIPA=$hiPa")
        DevDbg.log("RTL$chipName MAC: ${macAddr.joinToString(":") { "%02x".format(it).uppercase() }}")
    }

    private suspend fun initDevice(){
        var macpower: Boolean
        var val8: Int
        var val16: Int
        var val32: Int

        val8 = read8(REG_CR)
        val16 = read16(REG_SYS_CLKR)

        macpower = if (val8 == 0xea || (val16 and SYS_CLK_MAC_CLK_ENABLE) == 0) false else true
        if (needsFullInit) macpower = false

        powerOn()

        if (!macpower) initQueueReservedPage()

        write16(REG_TRXFF_BNDY + 2, trxffBoundary)

        requestHwFeature()

        var ret = 0
        for (i in 1..5) {
            DevDbg.log("($i/5) Trying downloading firmware")
            ret = downloadFirmware()
            if (ret == 0) {
                DevDbg.log("Firmware download successful")
                break
            }
        }
        check(ret == 0) { "Firmware download failed" }

        startFirmware()

        dumpHwFeature()

        phyInitAntennaSelection()

        initMac()

        initPhyBb()

        initPhyRf()

        val32 = (FPGA0_RF_TRSW or FPGA0_RF_TRSWB or FPGA0_RF_ANTSW or
                FPGA0_RF_ANTSWB or
                ((FPGA0_RF_ANTSW or FPGA0_RF_ANTSWB) shl FPGA0_RF_BD_CTRL_SHIFT))
        if (noPape == 0) {
            val32 = val32 or (FPGA0_RF_PAPE or
                    (FPGA0_RF_PAPE shl FPGA0_RF_BD_CTRL_SHIFT))
        }
        write32(REG_FPGA0_XAB_RF_SW_CTRL, val32)

        if(!macpower) {
            val8 = totalPageNum + 1

            write8(REG_TXPKTBUF_BCNQ_BDNY, val8)
            write8(REG_TXPKTBUF_MGQ_BDNY, val8)
            write8(REG_TXPKTBUF_WMAC_LBK_BF_HD, val8)
            write8(REG_TRXFF_BNDY, val8)
            write8(REG_TDECTRL + 1, val8)
        }

        DevDbg.log("macpower: $macpower")
        if (!macpower) {
            lltInit()
            usbQuirks()
        }

        write8(REG_RX_DRVINFO_SZ, 4)

        // Disable Payload Truncation in REG_RXDMA_STATUS / REG_TXDMA_OFFSET_CHK
        // Ensures full payload buffer is DMA-transferred over USB
        val rxDmaCtrl = read32(REG_RXDMA_STATUS) and 0x00000008.inv() // Clear TRUNCATE_EN bit if present
        write32(REG_RXDMA_STATUS, rxDmaCtrl)

        if (rtlChip == RTL8192E) {
            write32(REG_HIMR0, 0x00)
            write32(REG_HIMR1, 0x00)
        }

        val32 = (RCR_ACCEPT_PHYS_MATCH or RCR_ACCEPT_MCAST or RCR_ACCEPT_BCAST or
                RCR_ACCEPT_MGMT_FRAME or RCR_HTC_LOC_CTRL or
                RCR_APPEND_PHYSTAT or RCR_APPEND_ICV or RCR_APPEND_MIC)

        write32(REG_RCR, val32)
        regrcr = val32

        if (initRegRxfltmap) {
            write16(REG_RXFLTMAP2, 0xffff)
            write16(REG_RXFLTMAP1, 0x400)
            write16(REG_RXFLTMAP0, 0xffff)
        }
        else {
            write32(REG_MAR, 0xffffffff.toInt())
            write32(REG_MAR + 4, 0xffffffff.toInt())
        }

        val32 = read32(REG_RESPONSE_RATE_SET)
        val32 = val32 and RESPONSE_RATE_BITMAP_ALL.inv()
        val32 = val32 or RESPONSE_RATE_RRSR_CCK_ONLY_1M
        write32(REG_RESPONSE_RATE_SET, val32)

        setSpecSifs(0x10, 0x10)
        setRetry(0x30, 0x30)
        setSpecSifs(0x0a, 0x10)

        write16(REG_MAC_SPEC_SIFS, 0x100a)
        write16(REG_SIFS_CCK, 0x100a)
        write16(REG_SIFS_OFDM, 0x100a)

        write32(REG_EDCA_BE_PARAM, 0x005ea42b)
        write32(REG_EDCA_BK_PARAM, 0x0000a44f)
        write32(REG_EDCA_VI_PARAM, 0x005ea324)
        write32(REG_EDCA_VO_PARAM, 0x002fa226)

        write32(REG_DARFRC, 0x00000000)
        write32(REG_DARFRC + 4, 0x10080404)
        write32(REG_RARFRC, 0x04030201)
        write32(REG_RARFRC + 4, 0x08070605)

        val8 = read8(REG_FWHW_TXQ_CTRL) or FWHW_TXQ_CTRL_AMPDU_RETRY
        write8(REG_FWHW_TXQ_CTRL, val8)

        write8(REG_ACKTO, 0x40)

        val16 = BEACON_DISABLE_TSF_UPDATE or (BEACON_DISABLE_TSF_UPDATE shl 8)
        write16(REG_BEACON_CTRL, val16)
        write16(REG_TBTT_PROHIBIT, 0x6404)
        if (rtlChip != RTL8188F && rtlChip != RTL8710B && rtlChip != RTL8192F) {
            write8(REG_DRIVER_EARLY_INT, DRIVER_EARLY_INT_TIME)
        }
        write8(REG_BEACON_DMA_TIME, BEACON_DMA_ATIME_INT_TIME)
        write16(REG_BEACON_TCFG, 0x660F)

        val32 = read32(REG_FPGA0_RF_MODE) or (FPGA_RF_MODE_CCK or FPGA_RF_MODE_OFDM)
        write32(REG_FPGA0_RF_MODE, val32)

        write32(REG_CAM_CMD, CAM_CMD_POLLING or (1 shl 30))

        // setTxPower(1, false)

        write8(REG_HWSEQ_CTRL, 0xff)

        write8(REG_BAR_MODE_CTRL, 0x0201ffff)

        // if (rtlChip != ...)
        write16(REG_FAST_EDCA_CTRL, 0)

        if (rtlChip == RTL8192E) {
            val8 = read8(REG_QUEUE_CTRL) and (1 shl 3).inv()
            write8(REG_QUEUE_CTRL, val8)
            write8(REG_ACLK_MON, 0x00)
        }

        phyLcCalibrate()
        phyIqCalibrate()

        if (gen2ThermalMeter) {
            writeRfreg(0, RF6052_REG_T_METER_8723B, 0x37cf8) // RF_A
        } else {
            writeRfreg(0, RF6052_REG_T_METER, 0x60)
        }

        val8 = ((30000 + NAV_UPPER_UNIT - 1) / NAV_UPPER_UNIT)
        write8(REG_NAV_UPPER, val8)

        write8(REG_USB_HRPWM, 0x00)

        val32 = read32(REG_FWHW_TXQ_CTRL) or FWHW_TXQ_CTRL_XMIT_MGMT_ACK
        write32(REG_FWHW_TXQ_CTRL, val32)

        if (rtlChip == RTL8192E) {
            val32 = (read32(REG_AFE_MISC) and 0xfff00fff.toInt()) or 0x0007e000
            write32(REG_8192E_LDOV12_CTRL, 0x75)
            write32(REG_AFE_MISC, val32)

            val32 = read32(REG_FPGA0_XA_HSSI_PARM2)
            cckAgcReportType = ((val32 and FPGA0_HSSI_PARM2_CCK_HIGH_PWR) shr 9)

            val32 = read32(REG_FPGA0_XB_HSSI_PARM2)
            if (cckAgcReportType != ((val32 and FPGA0_HSSI_PARM2_CCK_HIGH_PWR) shr 9)) {
                val32 = if (cckAgcReportType != 0) val32 or FPGA0_HSSI_PARM2_CCK_HIGH_PWR
                else val32 or FPGA0_HSSI_PARM2_CCK_HIGH_PWR.inv()
                write32(REG_FPGA0_XB_HSSI_PARM2, val32)
            }

            val32 = read32(REG_AGC_RPT)
            val32 = if (cckAgcReportType != 0) val32 or AGC_RPT_CCK
            else AGC_RPT_CCK.inv()
            write32(REG_AGC_RPT, val32)
        }

        val32 = read32(0xa9c)
        cckNewAgc = (val32 and (1 shl 17)) shr 17

        // if (priv->fops->set_crystal_cap) {
        val32 = read32(REG_OFDM1_CFO_TRACKING)
        cfoTracking.atcStatus = val32 and CFO_TRACKING_ATC_STATUS
        cfoTracking.adjust = true
        cfoTracking.crystalCap = defaultCrystalCap

        macIdMap.set(RTL8XXXU_BC_MC_MACID)
        macIdMap.set(RTL8XXXU_BC_MC_MACID1)
    }
    open fun disabledToEmu() { /* rtl8xxxu_disabled_to_emu() not implemented */ }
    private fun initQueueReservedPage() {
        var val16: Int
        var val32: Int
        val hi: Int
        val lo: Int
        val hiq: Int
        val mgq: Int
        val bkq: Int
        val beq: Int
        val viq: Int
        val voq: Int
        val hip: Int
        val mgp: Int
        val bkp: Int
        val bep: Int
        val vip: Int
        val vop: Int

        when(epTxCount) {
            1 -> {
                hi = if(epTxHighQueue != 0) TRXDMA_QUEUE_HIGH
                else if (epTxLowQueue != 0) TRXDMA_QUEUE_LOW
                else if (epTxNormalQueue != 0) TRXDMA_QUEUE_NORMAL
                else throw IllegalStateException("Unable to initialize priority queue")

                hiq = hi;
                mgq = hi;
                bkq = hi;
                beq = hi;
                viq = hi;
                voq = hi;

                hip = 0;
                mgp = 0;
                bkp = 0;
                bep = 0;
                vip = 0;
                vop = 0;
            }
            2 -> {
                if (epTxHighQueue != 0 && epTxLowQueue != 0) {
                    hi = TRXDMA_QUEUE_HIGH
                    lo = TRXDMA_QUEUE_LOW
                } else if (epTxNormalQueue != 0 && epTxLowQueue != 0) {
                    hi = TRXDMA_QUEUE_NORMAL
                    lo = TRXDMA_QUEUE_LOW
                } else if (epTxHighQueue != 0 && epTxNormalQueue != 0) {
                    hi = TRXDMA_QUEUE_HIGH
                    lo = TRXDMA_QUEUE_NORMAL
                } else throw IllegalStateException("Unable to initalize priority queue")

                hiq = hi;
                mgq = hi;
                bkq = lo;
                beq = lo;
                viq = hi;
                voq = hi;

                hip = 0;
                mgp = 0;
                bkp = 1;
                bep = 1;
                vip = 0;
                vop = 0;
            }
            3 -> {
                beq = TRXDMA_QUEUE_LOW
                bkq = TRXDMA_QUEUE_LOW
                viq = TRXDMA_QUEUE_NORMAL
                voq = TRXDMA_QUEUE_HIGH
                mgq = TRXDMA_QUEUE_HIGH
                hiq = TRXDMA_QUEUE_HIGH

                hip = hiq xor 3
                mgp = mgq xor 3
                bkp = bkq xor 3
                bep = beq xor 3
                vip = viq xor 3
                vop = viq xor 3
            }
            else -> throw IllegalStateException("Unable to initalize priority queue")
        }

        if (rtlChip == RTL8192F) {
            val32 = read32(REG_TRXDMA_CTRL) and 0x7
            val32 = val32 or
                    (voq shl TRXDMA_CTRL_VOQ_SHIFT_8192F) or
                    (viq shl TRXDMA_CTRL_VIQ_SHIFT_8192F) or
                    (beq shl TRXDMA_CTRL_BEQ_SHIFT_8192F) or
                    (bkq shl TRXDMA_CTRL_BKQ_SHIFT_8192F) or
                    (mgq shl TRXDMA_CTRL_MGQ_SHIFT_8192F) or
                    (hiq shl TRXDMA_CTRL_HIQ_SHIFT_8192F)
            write32(REG_TRXDMA_CTRL, val32)
        } else {
            val16 = read16(REG_TRXDMA_CTRL) and 0x7
            val16 = val16 or
                    (voq shl TRXDMA_CTRL_VOQ_SHIFT) or
                    (viq shl TRXDMA_CTRL_VIQ_SHIFT) or
                    (beq shl TRXDMA_CTRL_BEQ_SHIFT) or
                    (bkq shl TRXDMA_CTRL_BKQ_SHIFT) or
                    (mgq shl TRXDMA_CTRL_MGQ_SHIFT) or
                    (hiq shl TRXDMA_CTRL_HIQ_SHIFT)
            write16(REG_TRXDMA_CTRL, val16)
        }

        pipeOut[TXDESC_QUEUE_VO] = outEp[vop]
        pipeOut[TXDESC_QUEUE_VI] = outEp[vip]
        pipeOut[TXDESC_QUEUE_BE] = outEp[bep]
        pipeOut[TXDESC_QUEUE_BK] = outEp[bkp]
        pipeOut[TXDESC_QUEUE_BEACON] = outEp[0]
        pipeOut[TXDESC_QUEUE_MGNT] = outEp[mgp]
        pipeOut[TXDESC_QUEUE_HIGH] = outEp[hip]
        pipeOut[TXDESC_QUEUE_CMD] = outEp[0]
    }
    private fun requestHwFeature() {
        if (hwFeatureReport) return
        write8(REG_C2HEVT_MSG_NORMAL, C2H_HW_FEATURE_DUMP)
    }
    private fun downloadFirmware(): Int {
        var val8: Int
        var val16: Int
        var val32: Int
        var regMcuFwDl: Int
        var regFwStartAddress: Int

        regFwStartAddress = if (rtlChip == RTL8192F) REG_FW_START_ADDRESS_8192F
        else REG_FW_START_ADDRESS

        if (rtlChip == RTL8710B) regMcuFwDl = REG_8051FW_CTRL_V1_8710B
        else {
            regMcuFwDl = REG_MCU_FW_DL

            val8 = read8(REG_SYS_FUNC + 1) or 4
            write8(REG_SYS_FUNC + 1, val8)

            val16 = read16(REG_SYS_FUNC) or SYS_FUNC_CPU_ENABLE
            write16(REG_SYS_FUNC, val16)
        }

        val8 = read8(regMcuFwDl)
        if ((val8 and MCU_FW_RAM_SEL) != 0) {
            DevDbg.log("Firmware is already running, resetting the MCU.")
            write8(regMcuFwDl, 0x00)
            reset8051()
        }

        val8 = read8(regMcuFwDl) or MCU_FW_DL_ENABLE
        write8(regMcuFwDl, val8)

        val32 = read32(regMcuFwDl) and (1 shl 19).inv()
        write32(regMcuFwDl, val32)

        if (rtlChip == RTL8710B) {
            val8 = read8(regMcuFwDl + 1) or (1 shl 0)
            write8(regMcuFwDl + 1, val8)
        }

        val8 = read8(regMcuFwDl) or MCU_FW_DL_CSUM_REPORT
        write8(regMcuFwDl, val8)

        val pages = firmwareSize / RTL_FW_PAGE_SIZE
        val remainder = firmwareSize % RTL_FW_PAGE_SIZE
        val fwData = firmware!!.data
        var offset = 0
        var i = 0
        var ret = 0

        while (i < pages) {
            val8 = (read8(regMcuFwDl + 2) and 0xf8) or i
            write8(regMcuFwDl + 2, val8)

            val pageData = fwData.copyOfRange(offset, offset + RTL_FW_PAGE_SIZE)
            ret = writeN(regFwStartAddress, pageData, RTL_FW_PAGE_SIZE)
            if (ret != RTL_FW_PAGE_SIZE) {
                ret = OsConstants.EAGAIN
                break
            } else {
                ret = 0
            }

            offset += RTL_FW_PAGE_SIZE
            i++
        }

        if (ret == 0 && remainder > 0) {
            val8 = (read8(regMcuFwDl + 2) and 0xf8) or i
            write8(regMcuFwDl + 2, val8)

            val remainderData = fwData.copyOfRange(offset, offset + remainder)
            ret = writeN(regFwStartAddress, remainderData, remainder)
            if (ret != remainder) {
                ret = OsConstants.EAGAIN
            } else {
                ret = 0
            }
        }

        val16 = read16(regMcuFwDl) and MCU_FW_DL_ENABLE.inv()
        write16(regMcuFwDl, val16)

        return ret
    }

    private fun startFirmware() {
        var val32: Int
        var regMcuFwDl: Int
        var i: Int

        regMcuFwDl = if (rtlChip == RTL8710B) REG_8051FW_CTRL_V1_8710B
        else REG_MCU_FW_DL

        i = 0
        while (i < RTL8XXXU_FIRMWARE_POLL_MAX){
            val32 = read32(regMcuFwDl)
            if ((val32 and MCU_FW_DL_CSUM_REPORT) != 0) break
            i++
        }
        check (i != RTL8XXXU_FIRMWARE_POLL_MAX) { "Firmware checksum poll timed out" }

        val32 = (read32(regMcuFwDl) or MCU_FW_DL_READY) and MCU_WINT_INIT_READY.inv()
        write32(regMcuFwDl, val32)

        reset8051()

        i = 0
        while (i < RTL8XXXU_FIRMWARE_POLL_MAX) {
            val32 = read32(regMcuFwDl)
            if ((val32 and MCU_WINT_INIT_READY) != 0) break
            uDelay(100)
            i++
        }
        check (i != RTL8XXXU_FIRMWARE_POLL_MAX) { "Firmware failed to start" }

        if (initRegHmtfr) write8(REG_HMTFR, 0x0f)
    }
    private fun dumpHwFeature() {
        val bwMap = intArrayOf( 0, 0, 160, 5, 10, 20, 40, 80 )

        if (!hwFeatureReport) {
            hwFeature.maxBw = 40
            return
        }

        /* Skipped further implementation */
    }
    private fun initMac() {
        mactable.forEach { write8(it.key, it.value) }
        when(rtlChip) {
            RTL8188C, RTL8188R, RTL8191C, RTL8192C, RTL8723A -> write8(REG_MAX_AGGR_NUM, 0x0a)
            RTL8188E -> write16(REG_MAX_AGGR_NUM, 0x0707)
            else -> {}
        }
    }
    private fun setSpecSifs(cck: Int, ofdm: Int) {
        val val16 = ((cck shl SPEC_SIFS_CCK_SHIFT) and SPEC_SIFS_CCK_MASK) or
                ((ofdm shl SPEC_SIFS_OFDM_SHIFT) and SPEC_SIFS_OFDM_MASK)
        write16(REG_SPEC_SIFS, val16)
    }
    private fun setRetry(shortRetry: Int, longRetry: Int) {
        val val16 = ((shortRetry shl RETRY_LIMIT_SHORT_SHIFT) and
                RETRY_LIMIT_SHORT_MASK) or
                ((longRetry shl RETRY_LIMIT_LONG_SHIFT) and
                        RETRY_LIMIT_LONG_MASK)
        write16(REG_RETRY_LIMIT, val16)
    }

    fun initPhyRegs(reg32val: List<Pair<Int, Int>>) {
        reg32val.forEach {(reg, value) ->
            write32(reg, value)
            uDelay(1)
        }
    }
    suspend fun Rtl8xxxuDriver.initRfRegs(array: List<Pair<Int, Int>>, path: Int) {
        array.forEach { (reg, value) ->
            when(reg) {
                0xfe -> { delay(50); return@forEach }
                0xfd -> { delay(5); return@forEach }
                0xfc -> { delay(1); return@forEach }
                0xfb -> { delay(50); return@forEach }
                0xfa -> { delay(5); return@forEach }
                0xf9 -> { delay(1); return@forEach }
            }

            writeRfreg(path, reg, value)
            uDelay(1)
        }
    }
    fun gen2ChannelToGroup(channel: Int): Int {
        if (channel < 3) return 0
        else if (channel < 6) return 1
        else if (channel < 9) return 2
        else if (channel < 12) return 3
        else return 4
    }

    fun saveRegs(regs: IntArray, backup: IntArray, count: Int) {
        for (i in 0 until count) {
            backup[i] = read32(regs[i])
        }
    }
    fun saveMacRegs(regs: IntArray, backup: IntArray) {
        for (i in 0 until (RTL8XXXU_MAC_REGS - 1)) {
            backup[i] = read8(regs[i])
        }
        backup[RTL8XXXU_MAC_REGS - 1] = read32(regs[RTL8XXXU_MAC_REGS - 1])
    }
    fun pathAddaOn(regs: IntArray, pathAOn: Boolean) {
        var pathOn: Int

        if (txPaths == 1) {
            pathOn = adda1tPathOn
            write32(regs[0], adda1tInit)
        } else {
            pathOn = if(pathAOn) adda2tPathOnA else adda2tPathOnB
            write32(regs[0], pathOn)
        }

        for (i in 1 until RTL8XXXU_ADDA_REGS)
            write32(regs[i], pathOn)
    }
    fun macCalibration(regs: IntArray, backup: IntArray) {
        write8(regs[0], 0x3f)
        for (i in 1 until (RTL8XXXU_MAC_REGS - 1)) {
            write8(regs[i], (backup[i] and (1 shl 3).inv()))
        }
        write8(regs[RTL8XXXU_MAC_REGS - 1], (backup[RTL8XXXU_MAC_REGS - 1] and (1 shl 5).inv()))
    }
    fun restoreRegs(regs: IntArray, backup: IntArray, count: Int) {
        for (i in 0 until count) {
            write32(regs[i], backup[i])
        }
    }
    fun restoreMacRegs(regs: IntArray, backup: IntArray) {
        for (i in 0 until (RTL8XXXU_MAC_REGS - 1)) {
            write8(regs[i], backup[i])
        }
        write32(regs[RTL8XXXU_MAC_REGS - 1], backup[RTL8XXXU_MAC_REGS - 1])
    }
    fun gen2SimularityCompare(result: Array<IntArray>, c1: Int, c2: Int): Boolean {
        var i: Int
        var j: Int
        var diff: Int
        var simubitmap = 0
        val bound = if (txPaths > 1) 8 else 4
        val candidate = intArrayOf(-1, -1) // for path A and path B
        var tmp1: Int
        var tmp2: Int
        var retval = true

        for (idx in 0 until bound) {
            if ((idx and 1) != 0) {
                tmp1 = if ((result[c1][idx] and 0x00000200) != 0) {
                    result[c1][idx] or 0xfffffc00.toInt()
                } else {
                    result[c1][idx]
                }

                tmp2 = if ((result[c2][idx] and 0x00000200) != 0) {
                    result[c2][idx] or 0xfffffc00.toInt()
                } else {
                    result[c2][idx]
                }
            } else {
                tmp1 = result[c1][idx]
                tmp2 = result[c2][idx]
            }

            diff = if (tmp1 > tmp2) (tmp1 - tmp2) else (tmp2 - tmp1)

            if (diff > 5) { // MAX_TOLERANCE = 5
                if ((idx == 2 || idx == 6) && simubitmap == 0) {
                    if (result[c1][idx] + result[c1][idx + 1] == 0) {
                        candidate[idx / 4] = c2
                    } else if (result[c2][idx] + result[c2][idx + 1] == 0) {
                        candidate[idx / 4] = c1
                    } else {
                        simubitmap = simubitmap or (1 shl idx)
                    }
                } else {
                    simubitmap = simubitmap or (1 shl idx)
                }
            }
        }

        if (simubitmap == 0) {
            for (idx in 0 until (bound / 4)) {
                if (candidate[idx] >= 0) {
                    for (offset in (idx * 4) until ((idx + 1) * 4 - 2)) {
                        result[3][offset] = result[candidate[idx]][offset]
                    }
                    retval = false
                }
            }
            return retval
        } else {
            if ((simubitmap and 0x03) == 0) {
                // Path A TX OK
                for (idx in 0 until 2) {
                    result[3][idx] = result[c1][idx]
                }
            }

            if ((simubitmap and 0x0c) == 0) {
                // Path A RX OK
                for (idx in 2 until 4) {
                    result[3][idx] = result[c1][idx]
                }
            }

            if ((simubitmap and 0x30) == 0 && txPaths > 1) {
                // Path B TX OK
                for (idx in 4 until 6) {
                    result[3][idx] = result[c1][idx]
                }
            }

            if ((simubitmap and 0xc0) == 0 && txPaths > 1) {
                // Path B RX OK
                for (idx in 6 until 8) {
                    result[3][idx] = result[c1][idx]
                }
            }
        }

        return false
    }
    fun fillIqkMatrixA(iqk_ok: Boolean, result: Array<IntArray>, candidate: Int, tx_only: Boolean) {
        var oldval: Int
        var x: Int
        var tx0_a: Int
        var reg: Int
        var y: Int
        var tx0_c: Int
        var val32: Int

        if (!iqk_ok)
            return

        val32 = read32(REG_OFDM0_XA_TX_IQ_IMBALANCE)
        oldval = val32 shr 22

        x = result[candidate][0]
        if ((x and 0x00000200) != 0) x = x or 0xfffffc00.toInt()
        tx0_a = (x * oldval) shr 8

        val32 = read32(REG_OFDM0_XA_TX_IQ_IMBALANCE)
        val32 = val32 and 0x3ff.inv()
        val32 = val32 or tx0_a
        write32(REG_OFDM0_XA_TX_IQ_IMBALANCE, val32)

        val32 = read32(REG_OFDM0_ENERGY_CCA_THRES)
        val32 = val32 and (1 shl 31).inv()
        if (((x * oldval shr 7) and 0x1) != 0)
            val32 = val32 or (1 shl 31)
        write32(REG_OFDM0_ENERGY_CCA_THRES, val32)

        y = result[candidate][1]
        if ((y and 0x00000200) != 0) y = y or 0xfffffc00.toInt()
        tx0_c = (y * oldval) shr 8

        val32 = read32(REG_OFDM0_XC_TX_AFE)
        val32 = val32 and 0xf0000000.inv().toInt()
        val32 = val32 or (((tx0_c and 0x3c0) shr 6) shl 28)
        write32(REG_OFDM0_XC_TX_AFE, val32)

        val32 = read32(REG_OFDM0_XA_TX_IQ_IMBALANCE)
        val32 = val32 and 0x003f0000.inv()
        val32 = val32 or ((tx0_c and 0x3f) shl 16)
        write32(REG_OFDM0_XA_TX_IQ_IMBALANCE, val32)

        val32 = read32(REG_OFDM0_ENERGY_CCA_THRES)
        val32 = val32 and (1 shl 29).inv()
        if (((y * oldval shr 7) and 0x1) != 0) val32 = val32 or (1 shl 29)
        write32(REG_OFDM0_ENERGY_CCA_THRES, val32)

        if (tx_only) {
            DevDbg.log("only TX")
            return
        }

        reg = result[candidate][2]

        val32 = read32(REG_OFDM0_XA_RX_IQ_IMBALANCE)
        val32 = val32 and 0x3ff.inv()
        val32 = val32 or (reg and 0x3ff)
        write32(REG_OFDM0_XA_RX_IQ_IMBALANCE, val32)

        reg = result[candidate][3] and 0x3F

        val32 = read32(REG_OFDM0_XA_RX_IQ_IMBALANCE)
        val32 = val32 and 0xfc00.inv()
        val32 = val32 or ((reg shl 10) and 0xfc00)
        write32(REG_OFDM0_XA_RX_IQ_IMBALANCE, val32)

        reg = (result[candidate][3] shr 6) and 0xF

        val32 = read32(REG_OFDM0_RX_IQ_EXT_ANTA)
        val32 = val32 and 0xf0000000.inv().toInt()
        val32 = val32 or (reg shr 28)
        write32(REG_OFDM0_RX_IQ_EXT_ANTA, val32)
    }
    fun fillIqkMatrixB(iqk_ok: Boolean, result: Array<IntArray>, candidate: Int, tx_only: Boolean) {
        var oldval: Int
        var x: Int
        var tx1_a: Int
        var reg: Int
        var y: Int
        var tx1_c: Int
        var val32: Int

        if (!iqk_ok)
            return

        val32 = read32(REG_OFDM0_XB_TX_IQ_IMBALANCE)
        oldval = val32 shr 22

        x = result[candidate][4]
        if ((x and 0x00000200) != 0)
            x = x or 0xfffffc00.toInt()
        tx1_a = (x * oldval) shr 8

        val32 = read32(REG_OFDM0_XB_TX_IQ_IMBALANCE)
        val32 = val32 and  0x3ff.inv()
        val32 = val32 or  tx1_a
        write32(REG_OFDM0_XB_TX_IQ_IMBALANCE, val32)

        val32 = read32(REG_OFDM0_ENERGY_CCA_THRES)
        val32 = val32 and  (1 shl 27).inv()
        if (((x * oldval shr 7) and 0x1) != 0)
            val32 = val32 or  (1 shl 27)
        write32(REG_OFDM0_ENERGY_CCA_THRES, val32)

        y = result[candidate][5]
        if ((y and 0x00000200) != 0)
            y = y or 0xfffffc00.toInt()
        tx1_c = (y * oldval) shr 8

        val32 = read32(REG_OFDM0_XD_TX_AFE)
        val32 = val32 and  0xf0000000.inv().toInt()
        val32 = val32 or  (((tx1_c and 0x3c0) shr 6) shl 28)
        write32(REG_OFDM0_XD_TX_AFE, val32)

        val32 = read32(REG_OFDM0_XB_TX_IQ_IMBALANCE)
        val32 = val32 and  0x003f0000.inv()
        val32 = val32 or  ((tx1_c and 0x3f) shl 16)
        write32(REG_OFDM0_XB_TX_IQ_IMBALANCE, val32)

        val32 = read32(REG_OFDM0_ENERGY_CCA_THRES)
        val32 = val32 and  (1 shl 25).inv()
        if (((y * oldval shr 7) and 0x1) != 0)
            val32 = val32 or  (1 shl 25)
        write32(REG_OFDM0_ENERGY_CCA_THRES, val32)

        if (tx_only) {
            DevDbg.log("only TX")
            return
        }

        reg = result[candidate][6]

        val32 = read32(REG_OFDM0_XB_RX_IQ_IMBALANCE)
        val32 = val32 and  0x3ff.inv()
        val32 = val32 or  (reg and 0x3ff)
        write32(REG_OFDM0_XB_RX_IQ_IMBALANCE, val32)

        reg = result[candidate][7] and 0x3f

        val32 = read32(REG_OFDM0_XB_RX_IQ_IMBALANCE)
        val32 = val32 and  0xfc00.inv()
        val32 = val32 or  ((reg shl 10) and 0xfc00)
        write32(REG_OFDM0_XB_RX_IQ_IMBALANCE, val32)

        reg = (result[candidate][7] shr 6) and 0xf

        val32 = read32(REG_OFDM0_AGC_RSSI_TABLE)
        val32 = val32 and  0x0000f000.inv()
        val32 = val32 or  (reg shl 12)
        write32(REG_OFDM0_AGC_RSSI_TABLE, val32)
    }

    private fun initLed() {
        val maxBrightness = RTL8XXXU_HW_LED_CONTROL
        ledClassdevBrightnessSet(maxBrightness)
    }
    private fun deinitLed() {
        ledClassdevBrightnessSet(LED_OFF)
    }

    protected fun firmwareSelfReset() {
        var val16: Int

        write8(REG_HMTFR + 3, 0x20)

        var retry = 100
        do {
            val16 = read16(REG_SYS_FUNC)
            if ((val16 and SYS_FUNC_CPU_ENABLE) == 0) {
                DevDbg.log(::firmwareSelfReset.name, "Firmware self reset success!")
                break
            }
            uDelay(50)
        } while (retry-- > 0)

        if (retry == 0) {
            val16 = read16(REG_SYS_FUNC)
            val16 = val16 and SYS_FUNC_CPU_ENABLE.inv()
            write16( REG_SYS_FUNC, val16)
        }
    }

    fun dumpCurrentChannelConfig() {
        // 1. Read the RF register (Path A)
        val rfReg = readRfreg(0, RF6052_REG_MODE_AG)  // 0x00
        val rfChannelBits = (rfReg and MODE_AG_CHANNEL_MASK) shr 10
        val rfChannel = when (rfChannelBits) {
            in 1..14 -> rfChannelBits
            else -> "Invalid/Default (likely $rfChannelBits)"
        }

        // 2. Read the MAC Subchannel register (0x0642)
        val subchannel = read8(REG_DATA_SUBCHANNEL)
        val primaryHint = when (subchannel) {
            0 -> "20 MHz mode"
            1 -> "Primary is LOWER (e.g., 5 in 5+9)"
            2 -> "Primary is UPPER (e.g., 9 in 5+9)"
            else -> "Reserved"
        }

        // 3. Read the MAC Bandwidth register (0x01C0)
        val wmac = read16(REG_WMAC_TRXPTCL_CTL)
        val bwBits = (wmac and WMAC_TRXPTCL_CTL_BW_MASK) shr 8
        val width = when (bwBits) {
            0x00 -> "20 MHz"
            0x01 -> "40 MHz"
            0x02 -> "80 MHz"
            else -> "Unknown"
        }

        DevDbg.log("=== HARDWARE ACTUAL STATE ===")
        DevDbg.log("RF Register: 0x${rfReg.toString(16).padStart(8, '0')}")
        DevDbg.log("RF Channel bits (shifted): $rfChannelBits -> Physical Center: $rfChannel")
        DevDbg.log("MAC Bandwidth: $width")
        DevDbg.log("Subchannel: $subchannel -> $primaryHint")
    }
}


