package com.example.rtl8xxxu

import android.content.Context
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import java.nio.ByteBuffer
import java.nio.ByteOrder

const val RTL8XXXU_DEBUG_REG_WRITE = 0x01
const val RTL8XXXU_DEBUG_REG_READ = 0x02
const val RTL8XXXU_DEBUG_RFREG_WRITE = 0x04
const val RTL8XXXU_DEBUG_RFREG_READ = 0x08
const val RTL8XXXU_DEBUG_CHANNEL = 0x10
const val RTL8XXXU_DEBUG_TX = 0x20
const val RTL8XXXU_DEBUG_TX_DUMP = 0x40
const val RTL8XXXU_DEBUG_RX = 0x80
const val RTL8XXXU_DEBUG_RX_DUMP = 0x100
const val RTL8XXXU_DEBUG_USB = 0x200
const val RTL8XXXU_DEBUG_KEY = 0x400
const val RTL8XXXU_DEBUG_H2C = 0x800
const val RTL8XXXU_DEBUG_ACTION = 0x1000
const val RTL8XXXU_DEBUG_EFUSE = 0x2000

const val RTL8XXXU_DEBUG_INTERRUPT = 0x4000
const val RTW_USB_CONTROL_MSG_TIMEOUT = 500
const val RTL8XXXU_MAX_REG_POLL = 500

const val USB_INTR_CONTENT_LENGTH = 56

const val RTL8XXXU_OUT_ENDPOINTS = 6
const val REALTEK_USB_READ = 0xc0
const val REALTEK_USB_WRITE = 0x40
const val REALTEK_USB_CMD_REQ = 0x05

const val REALTEK_USB_CMD_IDX = 0x00
const val TX_TOTAL_PAGE_NUM = 0xf8
const val TX_TOTAL_PAGE_NUM_8188F = 0xf7
const val TX_TOTAL_PAGE_NUM_8188E = 0xa9
const val TX_TOTAL_PAGE_NUM_8192E = 0xf3
const val TX_TOTAL_PAGE_NUM_8723B = 0xf7
const val TX_TOTAL_PAGE_NUM_8192F = 0xf7
/* (HPQ + LPQ + NPQ + PUBQ) = TX_TOTAL_PAGE_NUM */
const val TX_PAGE_NUM_PUBQ = 0xe7
const val TX_PAGE_NUM_HI_PQ = 0x0c
const val TX_PAGE_NUM_LO_PQ = 0x02

const val TX_PAGE_NUM_NORM_PQ = 0x02
const val TX_PAGE_NUM_PUBQ_8188F = 0xe5
const val TX_PAGE_NUM_HI_PQ_8188F = 0x0c
const val TX_PAGE_NUM_LO_PQ_8188F = 0x02

const val TX_PAGE_NUM_NORM_PQ_8188F = 0x02
const val TX_PAGE_NUM_PUBQ_8188E = 0x47
const val TX_PAGE_NUM_HI_PQ_8188E = 0x29
const val TX_PAGE_NUM_LO_PQ_8188E = 0x1c

const val TX_PAGE_NUM_NORM_PQ_8188E = 0x1c
const val TX_PAGE_NUM_PUBQ_8192E = 0xe7
const val TX_PAGE_NUM_HI_PQ_8192E = 0x08
const val TX_PAGE_NUM_LO_PQ_8192E = 0x0c

const val TX_PAGE_NUM_NORM_PQ_8192E = 0x00
const val TX_PAGE_NUM_PUBQ_8723B = 0xe7
const val TX_PAGE_NUM_HI_PQ_8723B = 0x0c
const val TX_PAGE_NUM_LO_PQ_8723B = 0x02

const val TX_PAGE_NUM_NORM_PQ_8723B = 0x02
const val TX_PAGE_NUM_PUBQ_8192F = 0xde
const val TX_PAGE_NUM_HI_PQ_8192F = 0x08
const val TX_PAGE_NUM_LO_PQ_8192F = 0x08

const val TX_PAGE_NUM_NORM_PQ_8192F = 0x08
const val RTL_FW_PAGE_SIZE = 4096

const val RTL8XXXU_FIRMWARE_POLL_MAX = 1000
const val RTL8723A_CHANNEL_GROUPS = 3
const val RTL8723A_MAX_RF_PATHS = 2
const val RTL8723B_CHANNEL_GROUPS = 6
const val RTL8723B_TX_COUNT = 4
const val RTL8723B_MAX_RF_PATHS = 4
const val RTL8XXXU_MAX_CHANNEL_GROUPS = 6

const val RF6052_MAX_TX_PWR = 0x3f
const val EFUSE_MAP_LEN = 512
const val EFUSE_MAX_SECTION_8723A = 64
const val EFUSE_REAL_CONTENT_LEN_8723A = 512
const val EFUSE_BT_MAP_LEN_8723A = 1024
const val EFUSE_MAX_WORD_UNIT = 4
const val EFUSE_UNDEFINED = 0xff

const val TXDESC_QUEUE_BK = 0x2
const val TXDESC_QUEUE_BE = 0x0
const val TXDESC_QUEUE_VI = 0x5
const val TXDESC_QUEUE_VO = 0x7
const val TXDESC_QUEUE_BEACON = 0x10
const val TXDESC_QUEUE_HIGH = 0x11
const val TXDESC_QUEUE_MGNT = 0x12
const val TXDESC_QUEUE_CMD = 0x13
const val TXDESC_QUEUE_MAX = (TXDESC_QUEUE_CMD + 1)

// enum rtl8xxxu_rtl_chip {
const val RTL8192S = 0x81920
const val RTL8191S = 0x81910
const val RTL8192C = 0x8192c
const val RTL8191C = 0x8191c
const val RTL8188C = 0x8188c
const val RTL8188R = 0x81889
const val RTL8192D = 0x8192d
const val RTL8723A = 0x8723a
const val RTL8188E = 0x8188e
const val RTL8812  = 0x88120
const val RTL8821  = 0x88210
const val RTL8192E = 0x8192e
const val RTL8191E = 0x8191e
const val RTL8723B = 0x8723b
const val RTL8814A = 0x8814a
const val RTL8881A = 0x8881a
const val RTL8821B = 0x8821b
const val RTL8822B = 0x8822b
const val RTL8703B = 0x8703b
const val RTL8195A = 0x8195a
const val RTL8188F = 0x8188f
const val RTL8710B = 0x8710b
const val RTL8192F = 0x8192f
// }

// enum rtl8xxxu_rx_type {
const val RX_TYPE_DATA_PKT = 0
const val RX_TYPE_C2H = 1
const val RX_TYPE_ERROR = -1
// }

// enum rtl8xxxu_rx_desc_enc {
const val RX_DESC_ENC_NONE = 0
const val RX_DESC_ENC_WEP40 = 1
const val RX_DESC_ENC_TKIP_WO_MIC = 2
const val RX_DESC_ENC_TKIP_MIC = 3
const val RX_DESC_ENC_AES = 4
const val RX_DESC_ENC_WEP104 = 5
// }

const val RTL8XXXU_ADDA_REGS = 16
const val RTL8XXXU_MAC_REGS = 4
const val RTL8XXXU_BB_REGS = 9

const val LED_OFF = 0
const val LED_ON = 1

const val RTL8XXXU_HW_LED_CONTROL = 2
const val RTL8XXXU_MAX_MAC_ID_NUM = 128
const val RTL8XXXU_BC_MC_MACID = 0
const val RTL8XXXU_BC_MC_MACID1 = 1
const val RTL8XXXU_MAX_SEC_CAM_NUM = 64

const val DRIVER_NAME = "rtl8xxxu"

const val RTL8XXXU_RX_URBS = 32
const val RTL8XXXU_RX_URB_PENDING_WATER = 8
const val RTL8XXXU_TX_URBS = 64
const val RTL8XXXU_TX_URB_LOW_WATER = 25
const val RTL8XXXU_TX_URB_HIGH_WATER = 32

const val MAX_TOLERANCE = 5

// enum rtl8xxxu_rfpath {
const val RF_A = 0
const val RF_B = 1
// }

data class Rfregs(
    val hssiparm1: Int,
    val hssiparm2: Int,
    val lssiparm: Int,
    val hspiread: Int,
    val lssiread: Int,
    val rfSwCtrl: Int,
)

val rfregs = listOf<Rfregs>(
    /* RF_A */
    Rfregs(REG_FPGA0_XA_HSSI_PARM1,
        REG_FPGA0_XA_HSSI_PARM2,
        REG_FPGA0_XA_LSSI_PARM,
        REG_HSPI_XA_READBACK,
        REG_FPGA0_XA_LSSI_READBACK,
        REG_FPGA0_XA_RF_SW_CTRL),
    /* RF_B */
    Rfregs(REG_FPGA0_XB_HSSI_PARM1,
        REG_FPGA0_XB_HSSI_PARM2,
        REG_FPGA0_XB_LSSI_PARM,
        REG_HSPI_XB_READBACK,
        REG_FPGA0_XB_LSSI_READBACK,
        REG_FPGA0_XB_RF_SW_CTRL)
)

val iqkPhyIqBbReg = intArrayOf(
    REG_OFDM0_XA_RX_IQ_IMBALANCE,
    REG_OFDM0_XB_RX_IQ_IMBALANCE,
    REG_OFDM0_ENERGY_CCA_THRES,
    REG_OFDM0_AGC_RSSI_TABLE,
    REG_OFDM0_XA_TX_IQ_IMBALANCE,
    REG_OFDM0_XB_TX_IQ_IMBALANCE,
    REG_OFDM0_XC_TX_AFE,
    REG_OFDM0_XD_TX_AFE,
    REG_OFDM0_RX_IQ_EXT_ANTA
)

/**
 * The following code is OOP implementation of
 * USB_DEVICE_AND_INTERFACE_INFO and dev_table.
 */
data class UsbDeviceInfo(val venderId: Int, val productId: Int)
val deviceTable = mapOf(
    // D-Link Corp. DWA-131 Wireless N Nano Adapter (Rev. E1)
    UsbDeviceInfo(0x2001, 0x3319) to { c: Context, d: UsbDevice, m: UsbManager ->
        Rtl8192euDriver(c, d, m) },
)

class FirmwareHeader(private val raw: ByteArray) {
    val buffer = ByteBuffer.wrap(raw).order(ByteOrder.LITTLE_ENDIAN)
    val signature: Int get() = buffer.getShort(0).toInt() and 0xffff
    val category: Int get() = buffer.get(0x02).toInt() and 0xff
    val majorVersion: Int get() = buffer.getShort(0x04).toInt() and 0xffff
    val minorVersion: Int get() = buffer.get(0x06).toInt() and 0xff
    val month: Int get() = buffer.get(0x08).toInt() and 0xff
    val date: Int get() = buffer.get(0x09).toInt() and 0xff
    val hour: Int get() = buffer.get(0x0a).toInt() and 0xff
    val minute: Int get() = buffer.get(0x0b).toInt() and 0xff
    val ramcodesize: Int get() = buffer.getShort(0x0c).toInt() and 0xffff
    val data: ByteArray by lazy {
        val arr = ByteArray(raw.size - 32)
        buffer.position(32)
        buffer.get(arr)
        arr
    }
}

// enum ieee80211_filter_flags {
const val FIF_PROMISC_IN_BSS = 0
const val FIF_ALLMULTI = 1
const val FIF_FCSFAIL = 2
const val FIF_PLCPFAIL = 3
const val FIF_BCN_PRBRESP_PROMISC = 4
const val FIF_CONTROL = 5
const val FIF_OTHER_BSS = 6
const val FIF_PSPOLL = 7
const val FIF_PROBE_REQ = 8
// }

// enum nl80211_chan_width {
const val NL80211_CHAN_WIDTH_20_NOHT = 0
const val NL80211_CHAN_WIDTH_20 = 1
const val NL80211_CHAN_WIDTH_40 = 2
const val NL80211_CHAN_WIDTH_80 = 3
const val NL80211_CHAN_WIDTH_80P80 = 4
const val NL80211_CHAN_WIDTH_160 = 5
const val NL80211_CHAN_WIDTH_5 = 6
const val NL80211_CHAN_WIDTH_10 = 7
const val NL80211_CHAN_WIDTH_1 = 8
const val NL80211_CHAN_WIDTH_2 = 9
const val NL80211_CHAN_WIDTH_4 = 10
const val NL80211_CHAN_WIDTH_8 = 11
const val NL80211_CHAN_WIDTH_16 = 12
const val NL80211_CHAN_WIDTH_320 = 13
// };