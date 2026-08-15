package com.example.rtl8xxxu

import android.system.OsConstants
import com.example.bridge.DevDbg
import kotlinx.coroutines.delay
import kotlin.text.toString

fun  uDelay(micros: Int) {
    val start = System.nanoTime()
    val end = start + (micros * 1_000)
    while (System.nanoTime() < end) { /* Busy-waiting */ }
}

fun  Rtl8xxxuDriver.read8(address: Int): Int {
    synchronized(usbBufferMutex) {
        val ret = usbConnection.controlTransfer(REALTEK_USB_READ, REALTEK_USB_CMD_REQ, address, 0,
            usbBuffer, 1, RTW_USB_CONTROL_MSG_TIMEOUT)
        if (ret < 0) throw IllegalStateException("read8($address) failed")
        val value = usbBuffer[0].toInt() and 0xff
        DevDbg.log(RTL8XXXU_DEBUG_REG_READ,
            "read8(0x${address.toString(16).padStart(4, '0')})" +
                    " = 0x${value.toString(16).padStart(2, '0')}")
        return value
    }
}
fun  Rtl8xxxuDriver.read16(address: Int): Int {
    synchronized(usbBufferMutex) {
        val ret = usbConnection.controlTransfer(REALTEK_USB_READ, REALTEK_USB_CMD_REQ, address, 0,
            usbBuffer, 2, RTW_USB_CONTROL_MSG_TIMEOUT)
        if (ret < 0) throw IllegalStateException("read16($address) failed")
        val value = (usbBuffer[0].toInt() and 0xFF) or
                ((usbBuffer[1].toInt() and 0xFF) shl 8)
        DevDbg.log(RTL8XXXU_DEBUG_REG_READ,
            "read16(0x${address.toString(16).padStart(4, '0')})" +
                    " = 0x${value.toString(16).padStart(4, '0')}")
        return value
    }
}
fun  Rtl8xxxuDriver.read32(address: Int): Int {
    synchronized(usbBufferMutex) {
        val ret = usbConnection.controlTransfer(REALTEK_USB_READ, REALTEK_USB_CMD_REQ, address, 0,
            usbBuffer, 4, RTW_USB_CONTROL_MSG_TIMEOUT)
        if (ret < 0) throw IllegalStateException("read32($address) failed")
        val value = (usbBuffer[0].toInt() and 0xFF) or
                ((usbBuffer[1].toInt() and 0xFF) shl 8) or
                ((usbBuffer[2].toInt() and 0xFF) shl 16) or
                ((usbBuffer[3].toInt() and 0xFF) shl 24)
        DevDbg.log(RTL8XXXU_DEBUG_REG_READ,
            "read32(0x${address.toString(16).padStart(4, '0')})" +
                    " = 0x${value.toUInt().toString(16).padStart(8, '0')}")
        return value
    }
}
fun  Rtl8xxxuDriver.write8(address: Int, value: Int) {
    var ret: Int
    synchronized(usbBufferMutex) {
        usbBuffer[0] = value.toByte()
        ret = usbConnection.controlTransfer(REALTEK_USB_WRITE, REALTEK_USB_CMD_REQ, address, 0,
            usbBuffer, 1, RTW_USB_CONTROL_MSG_TIMEOUT)
    }
    if (ret < 0) throw IllegalStateException("write8($address) failed")
    DevDbg.log(RTL8XXXU_DEBUG_REG_READ,
        "write8(0x${address.toString(16).padStart(4, '0')})" +
                " = 0x${value.toString(16).padStart(2, '0')}")
}
fun  Rtl8xxxuDriver.write16(address: Int, value: Int) {
    var ret: Int
    synchronized(usbBufferMutex) {
        usbBuffer[0] = (value and 0xFF).toByte()
        usbBuffer[1] = ((value shr 8) and 0xFF).toByte()
        ret = usbConnection.controlTransfer(REALTEK_USB_WRITE, REALTEK_USB_CMD_REQ, address, 0,
            usbBuffer, 2, RTW_USB_CONTROL_MSG_TIMEOUT)
    }
    if (ret < 0) throw IllegalStateException("write16($address) failed")
    DevDbg.log(RTL8XXXU_DEBUG_REG_READ,
        "write16(0x${address.toString(16).padStart(4, '0')})" +
                " = 0x${value.toString(16).padStart(4, '0')}")
}
fun  Rtl8xxxuDriver.write32(address: Int, value: Int) {
    var ret: Int
    synchronized(usbBufferMutex) {
        usbBuffer[0] = (value and 0xFF).toByte()
        usbBuffer[1] = ((value shr 8) and 0xFF).toByte()
        usbBuffer[2] = ((value shr 16) and 0xFF).toByte()
        usbBuffer[3] = ((value shr 24) and 0xFF).toByte()
        ret = usbConnection.controlTransfer(REALTEK_USB_WRITE, REALTEK_USB_CMD_REQ, address, 0,
            usbBuffer, 4, RTW_USB_CONTROL_MSG_TIMEOUT)
    }
    if (ret < 0) throw IllegalStateException("write32($address) failed")
    DevDbg.log(RTL8XXXU_DEBUG_REG_READ,
        "write32(0x${address.toString(16).padStart(4, '0')})" +
                " = 0x${value.toUInt().toString(16).padStart(8, '0')}")
}

fun Rtl8xxxuDriver.writeN(address: Int, buffer: ByteArray, length: Int): Int {
    var currAddr = address
    val blocksize = writeNBlockSize
    var offset = 0

    val count = length / blocksize
    val remainder = length % blocksize

    var i = 0
    while (i < count) {
        val ret = usbConnection.controlTransfer(REALTEK_USB_WRITE, REALTEK_USB_CMD_REQ, currAddr, 0,
            buffer, offset, blocksize, RTW_USB_CONTROL_MSG_TIMEOUT)
        if (ret != blocksize) {
            DevDbg.log("Failed to write block to address: ${currAddr.toString(16).padStart(4, '0')}," +
                    " size: $blocksize")
            return OsConstants.EAGAIN
        }
        offset += blocksize
        currAddr += blocksize
        i++
    }

    if (remainder > 0) {
        val ret = usbConnection.controlTransfer(REALTEK_USB_WRITE, REALTEK_USB_CMD_REQ, currAddr, 0,
            buffer, offset, remainder, RTW_USB_CONTROL_MSG_TIMEOUT)
        if (ret != remainder) {
            DevDbg.log("Failed to write block to address: ${currAddr.toString(16).padStart(4, '0')}," +
                    " size: $remainder")
            return OsConstants.EAGAIN
        }
    }

    return length
}

fun Rtl8xxxuDriver.write32Mask(address: Int, mask: Int, value: Int) {
    val shift = if (mask == 0) 0 else Integer.numberOfTrailingZeros(mask)
    val orig = read32(address)
    val new = (orig and mask.inv()) or ((value shl shift) and mask)
    write32(address, new)
}

fun Rtl8xxxuDriver.readRfreg(path: Int, reg: Int): Int {
    var hssia: Int
    var val32: Int

    hssia = read32(REG_FPGA0_XA_HSSI_PARM2)
    val32 = if (path != 0) read32(rfregs[path].hssiparm2)
    else hssia

    val32 = val32 and FPGA0_HSSI_PARM2_ADDR_MASK.inv()
    val32 = val32 or (reg shl FPGA0_HSSI_PARM2_ADDR_SHIFT)
    val32 = val32 or FPGA0_HSSI_PARM2_EDGE_READ
    hssia = hssia and FPGA0_HSSI_PARM2_EDGE_READ.inv()
    write32(REG_FPGA0_XA_HSSI_PARM2, hssia)

    uDelay(10)

    write32(rfregs[path].hssiparm2, val32)
    uDelay(100)

    hssia = hssia or FPGA0_HSSI_PARM2_EDGE_READ
    write32(REG_FPGA0_XA_HSSI_PARM2, hssia)
    uDelay(10)

    val32 = read32(rfregs[path].hssiparm1)
    var retval = if ((val32 and FPGA0_HSSI_PARM1_PI) != 0) read32(rfregs[path].hspiread)
    else read32(rfregs[path].lssiread)

    retval = retval and 0xfffff

    DevDbg.log(RTL8XXXU_DEBUG_RFREG_READ, "readRfreg(${reg.toString(16).padStart(2, '0')})" +
            " = 0x${retval.toString(16).padStart(6, '0')}")

    return retval
}
fun Rtl8xxxuDriver.writeRfreg(path: Int, reg: Int, value: Int) {
    DevDbg.log(RTL8XXXU_DEBUG_REG_WRITE, "writeRfreg(${reg.toString(16).padStart(2, '0')})" +
            " = 0x${value.toString(16).padStart(6, '0')}")

    val data = value and FPGA0_LSSI_PARM_DATA_MASK
    val dataaddr = (reg shl FPGA0_LSSI_PARM_ADDR_SHIFT) or data

    if (rtlChip == RTL8192E) {
        val val32 = read32(REG_FPGA0_POWER_SAVE) and 0x20000.inv()
        write32(REG_FPGA0_POWER_SAVE, val32)
    }

    write32(rfregs[path].lssiparm, dataaddr)

    uDelay(1)

    if (rtlChip == RTL8192E) {
        val val32 = read32(REG_FPGA0_POWER_SAVE) or 0x20000
        write32(REG_FPGA0_POWER_SAVE, val32)
    }
}
