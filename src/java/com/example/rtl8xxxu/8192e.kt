package com.example.rtl8xxxu

import android.content.Context
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import com.example.bridge.DevDbg
import kotlinx.coroutines.delay
import java.nio.ByteBuffer
import java.nio.ByteOrder

class Rtl8192euDriver(context: Context, usbDevice: UsbDevice, usbManager: UsbManager)
    : Rtl8xxxuDriver(context, usbDevice, usbManager) {

    override val writeNBlockSize = 128
    override val rxAggBufSize = 4096 // 8192
    override val txDescSize = 0
    override val rxDescSize = 0
    override val hasS0s1 = false
    override val hasTxReport = false
    override val gen2ThermalMeter = true
    override val needsFullInit = true
    override val initRegRxfltmap = false
    override val initRegPktLifeTime = 0
    override val initRegHmtfr = false
    override val supportsConcurrent = 0
    override val hwFeatureReport = false
    override val ampduMaxTime = 0
    override val ustimeTsfEdca = 0
    override val maxAggrNum = 0
    override val supportsAp = true
    override val maxMacidNum = 128
    override val maxSecCamNum = 64
    override val adda1tInit = 0x0fc01616
    override val adda1tPathOn = 0x0fc01616
    override val adda2tPathOnA = 0x0fc01616
    override val adda2tPathOnB = 0x0fc01616
    override val trxffBoundary = 0x3cff
    override val pbpRx = 0
    override val pbpTx = 0
    override val mactable = mapOf(
        0x011 to 0xeb, 0x012 to 0x07, 0x014 to 0x75, 0x303 to 0xa7,
        0x428 to 0x0a, 0x429 to 0x10, 0x430 to 0x00, 0x431 to 0x00,
        0x432 to 0x00, 0x433 to 0x01, 0x434 to 0x04, 0x435 to 0x05,
        0x436 to 0x07, 0x437 to 0x08, 0x43c to 0x04, 0x43d to 0x05,
        0x43e to 0x07, 0x43f to 0x08, 0x440 to 0x5d, 0x441 to 0x01,
        0x442 to 0x00, 0x444 to 0x10, 0x445 to 0x00, 0x446 to 0x00,
        0x447 to 0x00, 0x448 to 0x00, 0x449 to 0xf0, 0x44a to 0x0f,
        0x44b to 0x3e, 0x44c to 0x10, 0x44d to 0x00, 0x44e to 0x00,
        0x44f to 0x00, 0x450 to 0x00, 0x451 to 0xf0, 0x452 to 0x0f,
        0x453 to 0x00, 0x456 to 0x5e, 0x460 to 0x66, 0x461 to 0x66,
        0x4c8 to 0xff, 0x4c9 to 0x08, 0x4cc to 0xff, 0x4cd to 0xff,
        0x4ce to 0x01, 0x500 to 0x26, 0x501 to 0xa2, 0x502 to 0x2f,
        0x503 to 0x00, 0x504 to 0x28, 0x505 to 0xa3, 0x506 to 0x5e,
        0x507 to 0x00, 0x508 to 0x2b, 0x509 to 0xa4, 0x50a to 0x5e,
        0x50b to 0x00, 0x50c to 0x4f, 0x50d to 0xa4, 0x50e to 0x00,
        0x50f to 0x00, 0x512 to 0x1c, 0x514 to 0x0a, 0x516 to 0x0a,
        0x525 to 0x4f, 0x540 to 0x12, 0x541 to 0x64, 0x550 to 0x10,
        0x551 to 0x10, 0x559 to 0x02, 0x55c to 0x50, 0x55d to 0xff,
        0x605 to 0x30, 0x608 to 0x0e, 0x609 to 0x2a, 0x620 to 0xff,
        0x621 to 0xff, 0x622 to 0xff, 0x623 to 0xff, 0x624 to 0xff,
        0x625 to 0xff, 0x626 to 0xff, 0x627 to 0xff, 0x638 to 0x50,
        0x63c to 0x0a, 0x63d to 0x0a, 0x63e to 0x0e, 0x63f to 0x0e,
        0x640 to 0x40, 0x642 to 0x40, 0x643 to 0x00, 0x652 to 0xc8,
        0x66e to 0x05, 0x700 to 0x21, 0x701 to 0x43, 0x702 to 0x65,
        0x703 to 0x87, 0x708 to 0x21, 0x709 to 0x43, 0x70a to 0x65,
        0x70b to 0x87,
        /* 0xffff to 0xff, commented out as I am using forEach() instead of a magic value check */
        )
    override val totalPageNum = TX_TOTAL_PAGE_NUM_8192E
    override val pageNumHi = TX_PAGE_NUM_HI_PQ_8192E
    override val pageNumLo = TX_PAGE_NUM_LO_PQ_8192E
    override val pageNumNorm = TX_PAGE_NUM_NORM_PQ_8192E
    override val lastLltEntry = 0

    private class Efuse(private val raw: ByteArray) {
        private val buffer = ByteBuffer.wrap(raw).order(ByteOrder.LITTLE_ENDIAN)
        val rtlId: Int get() = buffer.getShort(0x00).toInt() and 0xffff
        val xtalK: Int get() = buffer.get(0xb9).toInt() and 0xff
        val lnaType2g: Int get() = buffer.get(0xbd).toInt() and 0xff
        val lnaType5g: Int get() = buffer.get(0xbf).toInt() and 0xff
        val eepromVersion: Int get() = buffer.get(0xc4).toInt() and 0xff
        val eepromCustomerId: Int get() = buffer.get(0xc5).toInt() and 0xff
        val vid: Int get() = buffer.getShort(0xd0).toInt() and 0xffff
        val pid: Int get() = buffer.getShort(0xd2).toInt() and 0xffff
        val macAddr: ByteArray by lazy {
            val arr = ByteArray(6) // ETH_ALEN is 6
            buffer.position(0xd7)
            buffer.get(arr)
            arr
        }
    }
    private var efuse: Efuse? = null

    companion object {
        private val phyInitTable = listOf(
            0x800 to 0x80040000, 0x804 to 0x00000003,
            0x808 to 0x0000fc00, 0x80c to 0x0000000a,
            0x810 to 0x10001331, 0x814 to 0x020c3d10,
            0x818 to 0x02220385, 0x81c to 0x00000000,
            0x820 to 0x01000100, 0x824 to 0x00390204,
            0x828 to 0x01000100, 0x82c to 0x00390204,
            0x830 to 0x32323232, 0x834 to 0x30303030,
            0x838 to 0x30303030, 0x83c to 0x30303030,
            0x840 to 0x00010000, 0x844 to 0x00010000,
            0x848 to 0x28282828, 0x84c to 0x28282828,
            0x850 to 0x00000000, 0x854 to 0x00000000,
            0x858 to 0x009a009a, 0x85c to 0x01000014,
            0x860 to 0x66f60000, 0x864 to 0x061f0000,
            0x868 to 0x30303030, 0x86c to 0x30303030,
            0x870 to 0x00000000, 0x874 to 0x55004200,
            0x878 to 0x08080808, 0x87c to 0x00000000,
            0x880 to 0xb0000c1c, 0x884 to 0x00000001,
            0x888 to 0x00000000, 0x88c to 0xcc0000c0,
            0x890 to 0x00000800, 0x894 to 0xfffffffe,
            0x898 to 0x40302010, 0x900 to 0x00000000,
            0x904 to 0x00000023, 0x908 to 0x00000000,
            0x90c to 0x81121313, 0x910 to 0x806c0001,
            0x914 to 0x00000001, 0x918 to 0x00000000,
            0x91c to 0x00010000, 0x924 to 0x00000001,
            0x928 to 0x00000000, 0x92c to 0x00000000,
            0x930 to 0x00000000, 0x934 to 0x00000000,
            0x938 to 0x00000000, 0x93c to 0x00000000,
            0x940 to 0x00000000, 0x944 to 0x00000000,
            0x94c to 0x00000008, 0xa00 to 0x00d0c7c8,
            0xa04 to 0x81ff000c, 0xa08 to 0x8c838300,
            0xa0c to 0x2e68120f, 0xa10 to 0x95009b78,
            0xa14 to 0x1114d028, 0xa18 to 0x00881117,
            0xa1c to 0x89140f00, 0xa20 to 0x1a1b0000,
            0xa24 to 0x090e1317, 0xa28 to 0x00000204,
            0xa2c to 0x00d30000, 0xa70 to 0x101fff00,
            0xa74 to 0x00000007, 0xa78 to 0x00000900,
            0xa7c to 0x225b0606, 0xa80 to 0x218075b1,
            0xb38 to 0x00000000, 0xc00 to 0x48071d40,
            0xc04 to 0x03a05633, 0xc08 to 0x000000e4,
            0xc0c to 0x6c6c6c6c, 0xc10 to 0x08800000,
            0xc14 to 0x40000100, 0xc18 to 0x08800000,
            0xc1c to 0x40000100, 0xc20 to 0x00000000,
            0xc24 to 0x00000000, 0xc28 to 0x00000000,
            0xc2c to 0x00000000, 0xc30 to 0x69e9ac47,
            0xc34 to 0x469652af, 0xc38 to 0x49795994,
            0xc3c to 0x0a97971c, 0xc40 to 0x1f7c403f,
            0xc44 to 0x000100b7, 0xc48 to 0xec020107,
            0xc4c to 0x007f037f,
            0xc50 to 0x00340020,
            0xc54 to 0x0080801f,
            0xc58 to 0x00000020,
            0xc5c to 0x00248492, 0xc60 to 0x00000000,
            0xc64 to 0x7112848b, 0xc68 to 0x47c00bff,
            0xc6c to 0x00000036, 0xc70 to 0x00000600,
            0xc74 to 0x02013169, 0xc78 to 0x0000001f,
            0xc7c to 0x00b91612,
            0xc80 to 0x40000100,
            0xc84 to 0x21f60000,
            0xc88 to 0x40000100,
            0xc8c to 0xa0e40000, 0xc90 to 0x00121820,
            0xc94 to 0x00000000, 0xc98 to 0x00121820,
            0xc9c to 0x00007f7f, 0xca0 to 0x00000000,
            0xca4 to 0x000300a0, 0xca8 to 0x00000000,
            0xcac to 0x00000000, 0xcb0 to 0x00000000,
            0xcb4 to 0x00000000, 0xcb8 to 0x00000000,
            0xcbc to 0x28000000, 0xcc0 to 0x00000000,
            0xcc4 to 0x00000000, 0xcc8 to 0x00000000,
            0xccc to 0x00000000, 0xcd0 to 0x00000000,
            0xcd4 to 0x00000000, 0xcd8 to 0x64b22427,
            0xcdc to 0x00766932, 0xce0 to 0x00222222,
            0xce4 to 0x00040000, 0xce8 to 0x77644302,
            0xcec to 0x2f97d40c, 0xd00 to 0x00080740,
            0xd04 to 0x00020403, 0xd08 to 0x0000907f,
            0xd0c to 0x20010201, 0xd10 to 0xa0633333,
            0xd14 to 0x3333bc43, 0xd18 to 0x7a8f5b6b,
            0xd1c to 0x0000007f, 0xd2c to 0xcc979975,
            0xd30 to 0x00000000, 0xd34 to 0x80608000,
            0xd38 to 0x00000000, 0xd3c to 0x00127353,
            0xd40 to 0x00000000, 0xd44 to 0x00000000,
            0xd48 to 0x00000000, 0xd4c to 0x00000000,
            0xd50 to 0x6437140a, 0xd54 to 0x00000000,
            0xd58 to 0x00000282, 0xd5c to 0x30032064,
            0xd60 to 0x4653de68, 0xd64 to 0x04518a3c,
            0xd68 to 0x00002101, 0xd6c to 0x2a201c16,
            0xd70 to 0x1812362e, 0xd74 to 0x322c2220,
            0xd78 to 0x000e3c24, 0xd80 to 0x01081008,
            0xd84 to 0x00000800, 0xd88 to 0xf0b50000,
            0xe00 to 0x30303030, 0xe04 to 0x30303030,
            0xe08 to 0x03903030, 0xe10 to 0x30303030,
            0xe14 to 0x30303030, 0xe18 to 0x30303030,
            0xe1c to 0x30303030, 0xe28 to 0x00000000,
            0xe30 to 0x1000dc1f, 0xe34 to 0x10008c1f,
            0xe38 to 0x02140102, 0xe3c to 0x681604c2,
            0xe40 to 0x01007c00, 0xe44 to 0x01004800,
            0xe48 to 0xfb000000, 0xe4c to 0x000028d1,
            0xe50 to 0x1000dc1f, 0xe54 to 0x10008c1f,
            0xe58 to 0x02140102, 0xe5c to 0x28160d05,
            0xe60 to 0x00000008, 0xe68 to 0x0fc05656,
            0xe6c to 0x03c09696, 0xe70 to 0x03c09696,
            0xe74 to 0x0c005656, 0xe78 to 0x0c005656,
            0xe7c to 0x0c005656, 0xe80 to 0x0c005656,
            0xe84 to 0x03c09696, 0xe88 to 0x0c005656,
            0xe8c to 0x03c09696, 0xed0 to 0x03c09696,
            0xed4 to 0x03c09696, 0xed8 to 0x03c09696,
            0xedc to 0x0000d6d6, 0xee0 to 0x0000d6d6,
            0xeec to 0x0fc01616, 0xee4 to 0xb0000c1c,
            0xee8 to 0x00000001, 0xf14 to 0x00000003,
            0xf4c to 0x00000000, 0xf00 to 0x00000300,
            /* 0xffff to 0xffffffff commented out as I am using forEach() instead of magic value */
        ).map { (reg, value) -> reg to value.toInt() }
        private val agc8192euHighpaTable = listOf(
            0xc78 to 0xfa000001, 0xc78 to 0xf9010001,
            0xc78 to 0xf8020001, 0xc78 to 0xf7030001,
            0xc78 to 0xf6040001, 0xc78 to 0xf5050001,
            0xc78 to 0xf4060001, 0xc78 to 0xf3070001,
            0xc78 to 0xf2080001, 0xc78 to 0xf1090001,
            0xc78 to 0xf00a0001, 0xc78 to 0xef0b0001,
            0xc78 to 0xee0c0001, 0xc78 to 0xed0d0001,
            0xc78 to 0xec0e0001, 0xc78 to 0xeb0f0001,
            0xc78 to 0xea100001, 0xc78 to 0xe9110001,
            0xc78 to 0xe8120001, 0xc78 to 0xe7130001,
            0xc78 to 0xe6140001, 0xc78 to 0xe5150001,
            0xc78 to 0xe4160001, 0xc78 to 0xe3170001,
            0xc78 to 0xe2180001, 0xc78 to 0xe1190001,
            0xc78 to 0x8a1a0001, 0xc78 to 0x891b0001,
            0xc78 to 0x881c0001, 0xc78 to 0x871d0001,
            0xc78 to 0x861e0001, 0xc78 to 0x851f0001,
            0xc78 to 0x84200001, 0xc78 to 0x83210001,
            0xc78 to 0x82220001, 0xc78 to 0x6a230001,
            0xc78 to 0x69240001, 0xc78 to 0x68250001,
            0xc78 to 0x67260001, 0xc78 to 0x66270001,
            0xc78 to 0x65280001, 0xc78 to 0x64290001,
            0xc78 to 0x632a0001, 0xc78 to 0x622b0001,
            0xc78 to 0x612c0001, 0xc78 to 0x602d0001,
            0xc78 to 0x472e0001, 0xc78 to 0x462f0001,
            0xc78 to 0x45300001, 0xc78 to 0x44310001,
            0xc78 to 0x43320001, 0xc78 to 0x42330001,
            0xc78 to 0x41340001, 0xc78 to 0x40350001,
            0xc78 to 0x40360001, 0xc78 to 0x40370001,
            0xc78 to 0x40380001, 0xc78 to 0x40390001,
            0xc78 to 0x403a0001, 0xc78 to 0x403b0001,
            0xc78 to 0x403c0001, 0xc78 to 0x403d0001,
            0xc78 to 0x403e0001, 0xc78 to 0x403f0001,
            0xc78 to 0xfa400001, 0xc78 to 0xf9410001,
            0xc78 to 0xf8420001, 0xc78 to 0xf7430001,
            0xc78 to 0xf6440001, 0xc78 to 0xf5450001,
            0xc78 to 0xf4460001, 0xc78 to 0xf3470001,
            0xc78 to 0xf2480001, 0xc78 to 0xf1490001,
            0xc78 to 0xf04a0001, 0xc78 to 0xef4b0001,
            0xc78 to 0xee4c0001, 0xc78 to 0xed4d0001,
            0xc78 to 0xec4e0001, 0xc78 to 0xeb4f0001,
            0xc78 to 0xea500001, 0xc78 to 0xe9510001,
            0xc78 to 0xe8520001, 0xc78 to 0xe7530001,
            0xc78 to 0xe6540001, 0xc78 to 0xe5550001,
            0xc78 to 0xe4560001, 0xc78 to 0xe3570001,
            0xc78 to 0xe2580001, 0xc78 to 0xe1590001,
            0xc78 to 0x8a5a0001, 0xc78 to 0x895b0001,
            0xc78 to 0x885c0001, 0xc78 to 0x875d0001,
            0xc78 to 0x865e0001, 0xc78 to 0x855f0001,
            0xc78 to 0x84600001, 0xc78 to 0x83610001,
            0xc78 to 0x82620001, 0xc78 to 0x6a630001,
            0xc78 to 0x69640001, 0xc78 to 0x68650001,
            0xc78 to 0x67660001, 0xc78 to 0x66670001,
            0xc78 to 0x65680001, 0xc78 to 0x64690001,
            0xc78 to 0x636a0001, 0xc78 to 0x626b0001,
            0xc78 to 0x616c0001, 0xc78 to 0x606d0001,
            0xc78 to 0x476e0001, 0xc78 to 0x466f0001,
            0xc78 to 0x45700001, 0xc78 to 0x44710001,
            0xc78 to 0x43720001, 0xc78 to 0x42730001,
            0xc78 to 0x41740001, 0xc78 to 0x40750001,
            0xc78 to 0x40760001, 0xc78 to 0x40770001,
            0xc78 to 0x40780001, 0xc78 to 0x40790001,
            0xc78 to 0x407a0001, 0xc78 to 0x407b0001,
            0xc78 to 0x407c0001, 0xc78 to 0x407d0001,
            0xc78 to 0x407e0001, 0xc78 to 0x407f0001,
            0xc50 to 0x00040222, 0xc50 to 0x00040220,
            /* 0xffff to 0xffffffff */
        ).map { (reg, value) -> reg to value.toInt() }
        private val agc8192euStdTable = listOf(
            0xc78 to 0xfb000001, 0xc78 to 0xfb010001,
            0xc78 to 0xfb020001, 0xc78 to 0xfb030001,
            0xc78 to 0xfb040001, 0xc78 to 0xfb050001,
            0xc78 to 0xfa060001, 0xc78 to 0xf9070001,
            0xc78 to 0xf8080001, 0xc78 to 0xf7090001,
            0xc78 to 0xf60a0001, 0xc78 to 0xf50b0001,
            0xc78 to 0xf40c0001, 0xc78 to 0xf30d0001,
            0xc78 to 0xf20e0001, 0xc78 to 0xf10f0001,
            0xc78 to 0xf0100001, 0xc78 to 0xef110001,
            0xc78 to 0xee120001, 0xc78 to 0xed130001,
            0xc78 to 0xec140001, 0xc78 to 0xeb150001,
            0xc78 to 0xea160001, 0xc78 to 0xe9170001,
            0xc78 to 0xe8180001, 0xc78 to 0xe7190001,
            0xc78 to 0xc81a0001, 0xc78 to 0xc71b0001,
            0xc78 to 0xc61c0001, 0xc78 to 0x071d0001,
            0xc78 to 0x061e0001, 0xc78 to 0x051f0001,
            0xc78 to 0x04200001, 0xc78 to 0x03210001,
            0xc78 to 0xaa220001, 0xc78 to 0xa9230001,
            0xc78 to 0xa8240001, 0xc78 to 0xa7250001,
            0xc78 to 0xa6260001, 0xc78 to 0x85270001,
            0xc78 to 0x84280001, 0xc78 to 0x83290001,
            0xc78 to 0x252a0001, 0xc78 to 0x242b0001,
            0xc78 to 0x232c0001, 0xc78 to 0x222d0001,
            0xc78 to 0x672e0001, 0xc78 to 0x662f0001,
            0xc78 to 0x65300001, 0xc78 to 0x64310001,
            0xc78 to 0x63320001, 0xc78 to 0x62330001,
            0xc78 to 0x61340001, 0xc78 to 0x45350001,
            0xc78 to 0x44360001, 0xc78 to 0x43370001,
            0xc78 to 0x42380001, 0xc78 to 0x41390001,
            0xc78 to 0x403a0001, 0xc78 to 0x403b0001,
            0xc78 to 0x403c0001, 0xc78 to 0x403d0001,
            0xc78 to 0x403e0001, 0xc78 to 0x403f0001,
            0xc78 to 0xfb400001, 0xc78 to 0xfb410001,
            0xc78 to 0xfb420001, 0xc78 to 0xfb430001,
            0xc78 to 0xfb440001, 0xc78 to 0xfb450001,
            0xc78 to 0xfa460001, 0xc78 to 0xf9470001,
            0xc78 to 0xf8480001, 0xc78 to 0xf7490001,
            0xc78 to 0xf64a0001, 0xc78 to 0xf54b0001,
            0xc78 to 0xf44c0001, 0xc78 to 0xf34d0001,
            0xc78 to 0xf24e0001, 0xc78 to 0xf14f0001,
            0xc78 to 0xf0500001, 0xc78 to 0xef510001,
            0xc78 to 0xee520001, 0xc78 to 0xed530001,
            0xc78 to 0xec540001, 0xc78 to 0xeb550001,
            0xc78 to 0xea560001, 0xc78 to 0xe9570001,
            0xc78 to 0xe8580001, 0xc78 to 0xe7590001,
            0xc78 to 0xe65a0001, 0xc78 to 0xe55b0001,
            0xc78 to 0xe45c0001, 0xc78 to 0xe35d0001,
            0xc78 to 0xe25e0001, 0xc78 to 0xe15f0001,
            0xc78 to 0x8a600001, 0xc78 to 0x89610001,
            0xc78 to 0x88620001, 0xc78 to 0x87630001,
            0xc78 to 0x86640001, 0xc78 to 0x85650001,
            0xc78 to 0x84660001, 0xc78 to 0x83670001,
            0xc78 to 0x82680001, 0xc78 to 0x6b690001,
            0xc78 to 0x6a6a0001, 0xc78 to 0x696b0001,
            0xc78 to 0x686c0001, 0xc78 to 0x676d0001,
            0xc78 to 0x666e0001, 0xc78 to 0x656f0001,
            0xc78 to 0x64700001, 0xc78 to 0x63710001,
            0xc78 to 0x62720001, 0xc78 to 0x61730001,
            0xc78 to 0x49740001, 0xc78 to 0x48750001,
            0xc78 to 0x47760001, 0xc78 to 0x46770001,
            0xc78 to 0x45780001, 0xc78 to 0x44790001,
            0xc78 to 0x437a0001, 0xc78 to 0x427b0001,
            0xc78 to 0x417c0001, 0xc78 to 0x407d0001,
            0xc78 to 0x407e0001, 0xc78 to 0x407f0001,
            0xc50 to 0x00040022, 0xc50 to 0x00040020,
            /* 0xffff to 0xffffffff */
        ).map { (reg, value) -> reg to value.toInt() }
        private val radioaInitTable = listOf(
            0x7f to 0x00000082, 0x81 to 0x0003fc00,
            0x00 to 0x00030000, 0x08 to 0x00008400,
            0x18 to 0x00000407, 0x19 to 0x00000012,
            0x1b to 0x00000064, 0x1e to 0x00080009,
            0x1f to 0x00000880, 0x2f to 0x0001a060,
            0x3f to 0x00000000, 0x42 to 0x000060c0,
            0x57 to 0x000d0000, 0x58 to 0x000be180,
            0x67 to 0x00001552, 0x83 to 0x00000000,
            0xb0 to 0x000ff9f1, 0xb1 to 0x00055418,
            0xb2 to 0x0008cc00, 0xb4 to 0x00043083,
            0xb5 to 0x00008166, 0xb6 to 0x0000803e,
            0xb7 to 0x0001c69f, 0xb8 to 0x0000407f,
            0xb9 to 0x00080001, 0xba to 0x00040001,
            0xbb to 0x00000400, 0xbf to 0x000c0000,
            0xc2 to 0x00002400, 0xc3 to 0x00000009,
            0xc4 to 0x00040c91, 0xc5 to 0x00099999,
            0xc6 to 0x000000a3, 0xc7 to 0x00088820,
            0xc8 to 0x00076c06, 0xc9 to 0x00000000,
            0xca to 0x00080000, 0xdf to 0x00000180,
            0xef to 0x000001a0, 0x51 to 0x00069545,
            0x52 to 0x0007e45e, 0x53 to 0x00000071,
            0x56 to 0x00051ff3, 0x35 to 0x000000a8,
            0x35 to 0x000001e2, 0x35 to 0x000002a8,
            0x36 to 0x00001c24, 0x36 to 0x00009c24,
            0x36 to 0x00011c24, 0x36 to 0x00019c24,
            0x18 to 0x00000c07, 0x5a to 0x00048000,
            0x19 to 0x000739d0,
            0x34 to 0x0000add7, 0x34 to 0x00009dd4,
            0x34 to 0x00008dd1, 0x34 to 0x00007dce,
            0x34 to 0x00006dcb, 0x34 to 0x00005dc8,
            0x34 to 0x00004dc5, 0x34 to 0x000034cc,
            0x34 to 0x0000244f, 0x34 to 0x0000144c,
            0x34 to 0x00000014,
            0x00 to 0x00030159,
            0x84 to 0x00068180,
            0x86 to 0x0000014e,
            0x87 to 0x00048e00,
            0x8e to 0x00065540,
            0x8f to 0x00088000,
            0xef to 0x000020a0,
            0x3b to 0x000f02b0,
            0x3b to 0x000ef7b0, 0x3b to 0x000d4fb0,
            0x3b to 0x000cf060, 0x3b to 0x000b0090,
            0x3b to 0x000a0080, 0x3b to 0x00090080,
            0x3b to 0x0008f780,
            0x3b to 0x00078730,
            0x3b to 0x00060fb0, 0x3b to 0x0005ffa0,
            0x3b to 0x00040620, 0x3b to 0x00037090,
            0x3b to 0x00020080, 0x3b to 0x0001f060,
            0x3b to 0x0000ffb0, 0xef to 0x000000a0,
            0xfe to 0x00000000, 0x18 to 0x0000fc07,
            0xfe to 0x00000000, 0xfe to 0x00000000,
            0xfe to 0x00000000, 0xfe to 0x00000000,
            0x1e to 0x00000001, 0x1f to 0x00080000,
            0x00 to 0x00033e70,
            /* 0xff to 0xffffffff */
        )
        private val radiobInitTable = listOf(
            0x7f to 0x00000082, 0x81 to 0x0003fc00,
            0x00 to 0x00030000, 0x08 to 0x00008400,
            0x18 to 0x00000407, 0x19 to 0x00000012,
            0x1b to 0x00000064, 0x1e to 0x00080009,
            0x1f to 0x00000880, 0x2f to 0x0001a060,
            0x3f to 0x00000000, 0x42 to 0x000060c0,
            0x57 to 0x000d0000, 0x58 to 0x000be180,
            0x67 to 0x00001552, 0x7f to 0x00000082,
            0x81 to 0x0003f000, 0x83 to 0x00000000,
            0xdf to 0x00000180, 0xef to 0x000001a0,
            0x51 to 0x00069545, 0x52 to 0x0007e42e,
            0x53 to 0x00000071, 0x56 to 0x00051ff3,
            0x35 to 0x000000a8, 0x35 to 0x000001e0,
            0x35 to 0x000002a8, 0x36 to 0x00001ca8,
            0x36 to 0x00009c24, 0x36 to 0x00011c24,
            0x36 to 0x00019c24, 0x18 to 0x00000c07,
            0x5a to 0x00048000, 0x19 to 0x000739d0,
            0x34 to 0x0000add7, 0x34 to 0x00009dd4,
            0x34 to 0x00008dd1, 0x34 to 0x00007dce,
            0x34 to 0x00006dcb, 0x34 to 0x00005dc8,
            0x34 to 0x00004dc5, 0x34 to 0x000034cc,
            0x34 to 0x0000244f, 0x34 to 0x0000144c,
            0x34 to 0x00000014,
            0x00 to 0x00030159, 0x84 to 0x00068180,
            0x86 to 0x000000ce, 0x87 to 0x00048a00,
            0x8e to 0x00065540, 0x8f to 0x00088000,
            0xef to 0x000020a0,
            0x3b to 0x000f02b0,
            0x3b to 0x000ef7b0, 0x3b to 0x000d4fb0,
            0x3b to 0x000cf060, 0x3b to 0x000b0090,
            0x3b to 0x000a0080, 0x3b to 0x00090080,
            0x3b to 0x0008f780,
            0x3b to 0x00078730,
            0x3b to 0x00060fb0, 0x3b to 0x0005ffa0,
            0x3b to 0x00040620, 0x3b to 0x00037090,
            0x3b to 0x00020080, 0x3b to 0x0001f060,
            0x3b to 0x0000ffb0, 0xef to 0x000000a0,
            0x00 to 0x00010159, 0xfe to 0x00000000,
            0xfe to 0x00000000, 0xfe to 0x00000000,
            0xfe to 0x00000000, 0x1e to 0x00000001,
            0x1f to 0x00080000, 0x00 to 0x00033e70,
            /* 0xff to 0xffffffff */
        )
    }

    override fun identifyChip() {
        val val32: Int
        val bonding: Int
        val sysCfg: Int
        val vendor: Int

        sysCfg = read32(REG_SYS_CFG)
        chipCut = (sysCfg and SYS_CFG_CHIP_VERSION_MASK) shr 12
        check ((sysCfg and SYS_CFG_TRP_VAUX_EN) == 0) { "Unsupported test chip" }

        bonding = read32(REG_HPON_FSM) and HPON_FSM_BONDING_MASK
        if (bonding == HPON_FSM_BONDING_1T2R) {
            chipName = "8191EU"
            txPaths = 1
            rtlChip = RTL8192E
        } else {
            chipName = "8192EU"
            txPaths = 2
            rtlChip = RTL8192E
        }
        rfPaths = 2
        rxPaths = 2
        hasWifi = true

        vendor = sysCfg and SYS_CFG_VENDOR_EXT_MASK
        identifyVendor2Bits(vendor)

        val32 = read32(REG_GPIO_OUTSTS)
        romRev = (val32 and GPIO_RF_RL_ID) shr 28

        configEndpointsSie();

        if (epTxCount == 0)
            configEndpointsNoSie()
    }
    override fun parseEfuse() {
        efuse = Efuse(efuseWifiRaw)
        check (efuse!!.rtlId == 0x8129) { "rtlId doesn't match" }
        macAddr = efuse!!.macAddr
        defaultCrystalCap = efuse!!.xtalK and 0x3f
    }

    override fun loadFirmware() {
        loadFirmware("rtl8192eu_nic.bin")
    }
    override fun powerOn() {
        var val16: Int
        var val32: Int

        val32 = read32(REG_SYS_CFG)
        if ((val32 and SYS_CFG_SPS_LDO_SEL) != 0)
            write8(REG_LDO_SW_CTRL, 0xc3)
        else {
            val32 = read32(REG_8192E_LDOV12_CTRL) and 0xff0fffff.toInt() or 0x00500000
            write32(REG_8192E_LDOV12_CTRL, val32)
            write8(REG_LDO_SW_CTRL, 0x83)
        }

        cystralAfeAdjust()
        disabledToEmu()
        emuToActive()

        write16(REG_CR, 0x0000)

        val16 = read16(REG_CR) or (CR_HCI_TXDMA_ENABLE or CR_HCI_RXDMA_ENABLE or
                CR_TXDMA_ENABLE or CR_RXDMA_ENABLE or
                CR_PROTOCOL_ENABLE or CR_SCHEDULE_ENABLE or
                CR_MAC_TX_ENABLE or CR_MAC_RX_ENABLE or
                CR_SECURITY_ENABLE or CR_CALTIMER_ENABLE)
        write16(REG_CR, val16)
    }
    override fun powerOff() {
        var val8: Int
        var val16: Int

        val8 = read8(REG_TX_REPORT_CTRL)
        val8 = val8 and TX_REPORT_CTRL_TIMER_ENABLE.inv()
        write8(REG_TX_REPORT_CTRL, val8)

        write8(REG_RF_CTRL, 0x00)

        activeToLps()

        if ((read8(REG_MCU_FW_DL) and MCU_FW_RAM_SEL) != 0) firmwareSelfReset()

        val16 = read16(REG_SYS_FUNC)
        val16 = val16 and SYS_FUNC_CPU_ENABLE.inv()
        write16(REG_SYS_FUNC, val16)

        write8(REG_MCU_FW_DL, 0x00)

        reset8051()

        activeToEmu()
        emuToDisabled()
    }
    override fun initPhyBb() {
        var val8: Int
        var val16: Int

        val16 = read16(REG_SYS_FUNC) or SYS_FUNC_BB_GLB_RSTN or
                SYS_FUNC_BBRSTB or SYS_FUNC_DIO_RF
        write16(REG_SYS_FUNC, val16)

        val8 = RF_ENABLE or RF_RSTB or RF_SDMRSTB
        write8(REG_RF_CTRL, val8)

        val16 = read16(REG_SYS_FUNC) or SYS_FUNC_USBA or
                SYS_FUNC_USBD or SYS_FUNC_DIO_RF or
                SYS_FUNC_BB_GLB_RSTN or SYS_FUNC_BBRSTB
        write16(REG_SYS_FUNC, val16)

        val8 = RF_ENABLE or RF_RSTB or RF_SDMRSTB
        write8(REG_RF_CTRL, val8)

        initPhyRegs(phyInitTable)

        if (hiPa) initPhyRegs(agc8192euHighpaTable)
        else initPhyRegs(agc8192euStdTable)

        super.initPhyBb()
    }
    override suspend fun initPhyRf() {
        initPhyRf(radioaInitTable, 0) // RF_A = 0
        initPhyRf(radiobInitTable, 1) // RF_B = 1
    }
    override fun phyInitAntennaSelection() {}
    private suspend fun phyIqCalibrate(result: Array<IntArray>, t: Int) {
        var val32: Int
        var pathAOk = 0
        var pathBOk = 0
        val retry = 2

        val addaRegs = intArrayOf(
            REG_FPGA0_XCD_SWITCH_CTRL, REG_BLUETOOTH,
            REG_RX_WAIT_CCA, REG_TX_CCK_RFON,
            REG_TX_CCK_BBON, REG_TX_OFDM_RFON,
            REG_TX_OFDM_BBON, REG_TX_TO_RX,
            REG_TX_TO_TX, REG_RX_CCK,
            REG_RX_OFDM, REG_RX_WAIT_RIFS,
            REG_RX_TO_RX, REG_STANDBY,
            REG_SLEEP, REG_PMPD_ANAEN
        )

        val iqkMacRegs = intArrayOf(
            REG_TXPAUSE, REG_BEACON_CTRL,
            REG_BEACON_CTRL_1, REG_GPIO_MUXCFG
        )

        val iqkBbRegs = intArrayOf(
            REG_OFDM0_TRX_PATH_ENABLE, REG_OFDM0_TR_MUX_PAR,
            REG_FPGA0_XCD_RF_SW_CTRL, REG_CONFIG_ANT_A, REG_CONFIG_ANT_B,
            REG_FPGA0_XAB_RF_SW_CTRL, REG_FPGA0_XA_RF_INT_OE,
            REG_FPGA0_XB_RF_INT_OE, REG_CCK0_AFE_SETTING
        )

        val xaAgc = read32(REG_OFDM0_XA_AGC_CORE1) and 0xff
        val xbAgc = read32(REG_OFDM0_XB_AGC_CORE1) and 0xff

        if (t == 0) {
            saveRegs(addaRegs, addaBackup, RTL8XXXU_ADDA_REGS)
            saveMacRegs(iqkMacRegs, macBackup)
            saveRegs(iqkBbRegs, bbBackup, RTL8XXXU_BB_REGS)
        }

        pathAddaOn(addaRegs, true)

        macCalibration(iqkMacRegs, macBackup)

        val32 = read32(REG_CCK0_AFE_SETTING)
        val32 = val32 or 0x0f000000
        write32(REG_CCK0_AFE_SETTING, val32)

        write32(REG_OFDM0_TRX_PATH_ENABLE, 0x03a05600)
        write32(REG_OFDM0_TR_MUX_PAR, 0x000800e4)
        write32(REG_FPGA0_XCD_RF_SW_CTRL, 0x22208200)

        val32 = read32(REG_FPGA0_XAB_RF_SW_CTRL)
        val32 = val32 or (FPGA0_RF_PAPE or (FPGA0_RF_PAPE shl FPGA0_RF_BD_CTRL_SHIFT))
        write32(REG_FPGA0_XAB_RF_SW_CTRL, val32)

        val32 = read32(REG_FPGA0_XA_RF_INT_OE)
        val32 = val32 or (1 shl 10)
        write32(REG_FPGA0_XA_RF_INT_OE, val32)

        val32 = read32(REG_FPGA0_XB_RF_INT_OE)
        val32 = val32 or (1 shl 10)
        write32(REG_FPGA0_XB_RF_INT_OE, val32)

        write32(REG_FPGA0_IQK, 0x80800000.toInt())
        write32(REG_TX_IQK, 0x01007c00)
        write32(REG_RX_IQK, 0x01004800)

        /*
        for (idx in 0 until retry) {
            pathAOk = iqkPathA()
            if (pathAOk == 0x01) {
                val32 = read32(REG_TX_POWER_BEFORE_IQK_A)
                result[t][0] = (val32 ushr 16) and 0x3ff
                val32 = read32(REG_TX_POWER_AFTER_IQK_A)
                result[t][1] = (val32 ushr 16) and 0x3ff
                break
            }
        }
        */
        pathAOk = 0x01

        check (pathAOk != 0) { "Path A TX IQK failed!" }

        for (idx in 0 until retry) {
            pathAOk = rxIqkPathA()
            if (pathAOk == 0x03) {
                val32 = read32(REG_RX_POWER_BEFORE_IQK_A_2)
                result[t][2] = (val32 ushr 16) and 0x3ff
                val32 = read32(REG_RX_POWER_AFTER_IQK_A_2)
                result[t][3] = (val32 ushr 16) and 0x3ff
                break
            }
        }

        check (pathAOk != 0) { "Path A RX IQK failed!" }

        if (rfPaths > 1) {
            write32(REG_FPGA0_IQK, 0x00000000)
            writeRfreg(0, RF6052_REG_AC, 0x10000) // RF_A
            write32(REG_FPGA0_IQK, 0x80800000.toInt())

            pathAddaOn(addaRegs, false)

            write32(REG_FPGA0_IQK, 0x80800000.toInt())
            write32(REG_TX_IQK, 0x01007c00)
            write32(REG_RX_IQK, 0x01004800)

            /*
            for (idx in 0 until retry) {
                pathBOk = iqkPathB()
                if (pathBOk == 0x01) {
                    val32 = read32(REG_TX_POWER_BEFORE_IQK_B)
                    result[t][4] = (val32 ushr 16) and 0x3ff
                    val32 = read32(REG_TX_POWER_AFTER_IQK_B)
                    result[t][5] = (val32 ushr 16) and 0x3ff
                    break
                }
            }
            */
            pathBOk = 0x01

            check (pathBOk != 0) { "Path B TX IQK failed!" }

            for (idx in 0 until retry) {
                pathBOk = rxIqkPathB()
                if (pathBOk == 0x03) {
                    val32 = read32(REG_RX_POWER_BEFORE_IQK_B_2)
                    result[t][6] = (val32 ushr 16) and 0x3ff
                    val32 = read32(REG_RX_POWER_AFTER_IQK_B_2)
                    result[t][7] = (val32 ushr 16) and 0x3ff
                    break
                }
            }

            check (pathBOk != 0) { "Path B RX IQK failed!" }
        }

        write32(REG_FPGA0_IQK, 0x00000000)

        if (t != 0) {
            restoreRegs(addaRegs, addaBackup, RTL8XXXU_ADDA_REGS)
            restoreMacRegs(iqkMacRegs, macBackup)
            restoreRegs(iqkBbRegs, bbBackup, RTL8XXXU_BB_REGS)

            val32 = read32(REG_OFDM0_XA_AGC_CORE1)
            val32 = val32 and 0xffffff00.toInt()
            write32(REG_OFDM0_XA_AGC_CORE1, val32 or 0x50)
            write32(REG_OFDM0_XA_AGC_CORE1, val32 or xaAgc)

            if (rfPaths > 1) {
                val32 = read32(REG_OFDM0_XB_AGC_CORE1)
                val32 = val32 and 0xffffff00.toInt()
                write32(REG_OFDM0_XB_AGC_CORE1, val32 or 0x50)
                write32(REG_OFDM0_XB_AGC_CORE1, val32 or xbAgc)
            }

            write32(REG_TX_IQK_TONE_A, 0x01008c00)
            write32(REG_RX_IQK_TONE_A, 0x01008c00)
        }
    }
    override suspend fun phyIqCalibrate() {
        val result = Array(4) { IntArray(8) }
        var candidate = -1
        var pathAOk = false
        var pathBOk = false
        var reg_e94 = 0
        var reg_e9c = 0
        var reg_ea4 = 0
        var reg_eac = 0
        var reg_eb4 = 0
        var reg_ebc = 0
        var reg_ec4 = 0
        var reg_ecc = 0
        var simu: Boolean

        for (i in 0 until 3) {
            phyIqCalibrate(result, i)

            if (i == 1) {
                simu = gen2SimularityCompare(result, 0, 1)
                if (simu) {
                    candidate = 0
                    break
                }
            }

            if (i == 2) {
                simu = gen2SimularityCompare(result, 0, 2)
                if (simu) {
                    candidate = 0
                    break
                }

                simu = gen2SimularityCompare(result, 1, 2)
                candidate = if (simu) 1 else 3
            }
        }

        for (i in 0 until 4) {
            reg_e94 = result[i][0]
            reg_e9c = result[i][1]
            reg_ea4 = result[i][2]
            reg_eb4 = result[i][4]
            reg_ebc = result[i][5]
            reg_ec4 = result[i][6]
        }

        if (candidate >= 0) {
            reg_e94 = result[candidate][0]
            rege94 = reg_e94
            reg_e9c = result[candidate][1]
            rege9c = reg_e9c
            reg_ea4 = result[candidate][2]
            reg_eac = result[candidate][3]
            reg_eb4 = result[candidate][4]
            regeb4 = reg_eb4
            reg_ebc = result[candidate][5]
            regebc = reg_ebc
            reg_ec4 = result[candidate][6]
            reg_ecc = result[candidate][7]

            DevDbg.log("phyIqCalibrate: candidate is $candidate")
            DevDbg.log("phyIqCalibrate: e94=$reg_e94 e9c=$reg_e9c ea4=$reg_ea4 eac=$reg_eac eb4=$reg_eb4 ebc=$reg_ebc ec4=$reg_ec4 ecc=$reg_ecc")

            pathAOk = true
            pathBOk = true
        } else {
            reg_e94 = 0x100
            reg_eb4 = 0x100
            rege94 = reg_e94
            regeb4 = reg_eb4
            reg_e9c = 0x0
            reg_ebc = 0x0
            rege9c = reg_e9c
            regebc = reg_ebc
        }

        if (reg_e94 != 0 && candidate >= 0) {
            fillIqkMatrixA(pathAOk, result, candidate, (reg_ea4 == 0))
        }

        if (rfPaths > 1) {
            fillIqkMatrixB(pathBOk, result, candidate, (reg_ec4 == 0))
        }

        saveRegs(iqkPhyIqBbReg, bbRecoveryBackup, RTL8XXXU_BB_REGS)
    }

    override fun parseRxDesc() {}
    override fun parsePhystats() {}
    override fun initAggregation() {}
    override fun initStatistics() {}
    override fun initBurst() {}
    override fun enableRf() {
        var val8: Int
        var val32: Int

        val32 = read32(REG_RX_WAIT_CCA)
        val32 = val32 or ((1 shl 22) or (1 shl 23))
        write32(REG_RX_WAIT_CCA, val32)

        val8 = read8(REG_GPIO_MUXCFG)
        val8 = val8 or (1 shl 5)
        write8(REG_GPIO_MUXCFG, val8)
        
        write8(REG_WLAN_ACT_CONTROL_8723B, 0x04)

        val32 = read32(REG_PWR_DATA)
        val32 = val32 or PWR_DATA_EEPRPAD_RFE_CTRL_EN
        write32(REG_PWR_DATA, val32)

        val32 = read32(REG_RFE_BUFFER)
        val32 = val32 or ((1 shl 0) or (1 shl 1))
        write32(REG_RFE_BUFFER, val32)

        write8(REG_RFE_CTRL_ANTA_SRC, 0x77)

        val32 = read32(REG_LEDCFG0)
        val32 = val32 and (1 shl 24).inv()
        val32 = val32 or (1 shl 23)
        write32(REG_LEDCFG0, val32)

        val8 = read8(REG_PAD_CTRL1)
        val8 = val8 and (1 shl 0).inv()
        write8(REG_PAD_CTRL1, val8)
        
        write8(REG_TXPAUSE, 0x00)
    }
    override fun disableRf() {}
    override fun setTxPower(channel: Int, ht40: Boolean) {}
    override fun updateRateMask() {}
    override fun reportConnect() {}
    override fun reportRssi() {}
    override fun fillTxdesc() {}
    override fun setCrystalCap(crystalCap: Int) {
        var val32: Int
        val XTAL1 = 0x00FC0000 // GENMASK(23, 18)
        val XTAL0 = 0x0003F000 // GENMASK(17, 12)

        if (crystalCap == cfoTracking.crystalCap) return

        val32 = read32(REG_MAC_PHY_CTRL)
        val32 = val32 and (XTAL1 or XTAL0).inv()
        val32 = val32 or ((crystalCap shl 18) and XTAL1) or
                ((crystalCap shl 12) and XTAL0)
        write32(REG_MAC_PHY_CTRL, val32)

        cfoTracking.crystalCap = crystalCap
    }
    override fun cckRssi() {}
    override fun ledClassdevBrightnessSet(brightness: Int) {
        var ledcfg = read8(REG_LEDCFG1)
        if (brightness == LED_OFF) {
            ledcfg = ledcfg and LEDCFG1_HW_LED_CONTROL.inv()
            ledcfg = ledcfg or LEDCFG1_LED_DISABLE
        } else if (brightness == LED_ON) {
            ledcfg = ledcfg and (LEDCFG1_HW_LED_CONTROL or LEDCFG1_LED_DISABLE).inv()
        } else if (brightness == RTL8XXXU_HW_LED_CONTROL) {
            ledcfg = ledcfg and LEDCFG1_LED_DISABLE.inv()
            ledcfg = ledcfg or LEDCFG1_HW_LED_CONTROL
        }
        write8(REG_LEDCFG1, ledcfg)
    }

    private fun cystralAfeAdjust() {
        var val8: Int
        var val32: Int

        val8 = read8(REG_AFE_PLL_CTRL) and 0xfb
        write8(REG_AFE_PLL_CTRL, val8)

        val32 = read32(REG_AFE_CTRL4) and 0xfffffc7f.toInt()
        write32(REG_AFE_CTRL4, val32)

        val8 = read8(REG_AFE_PLL_CTRL) and 0xbf
        write8(REG_AFE_PLL_CTRL, val8)

        val32 = read32(REG_AFE_CTRL4) and 0xffdfffff.toInt()
        write32(REG_AFE_CTRL4, val32)
    }
    override fun disabledToEmu() {
        var val8: Int

        val8 = read8(REG_APS_FSMCO + 1) and ((1 shl 3) or (1 shl 4)).inv()
        write8(REG_APS_FSMCO + 1, val8)
    }
    private fun emuToActive() {
        var val8: Int
        var val32: Int
        var count: Int

        val8 = read8(REG_APS_FSMCO + 1) and (1 shl 7).inv()
        write8(REG_APS_FSMCO + 1, val8)

        val8 = read8(REG_APS_FSMCO + 1) and (1 shl 2).inv()
        write8(REG_APS_FSMCO + 1, val8)

        val8 = read8(REG_APS_FSMCO + 1) and ((1 shl 3) or (1 shl 4)).inv()
        write8(REG_APS_FSMCO + 1, val8)

        count = RTL8XXXU_MAX_REG_POLL
        while (count > 0) {
            val32 = read32(REG_APS_FSMCO)
            if (val32 and (1 shl 17) != 0) break
            uDelay(10)
            count--
        }
        check (count != 0) { "Device is busy" }

        val8 = read8(REG_APS_FSMCO + 2) or (1 shl 0)
        write8(REG_APS_FSMCO + 2, val8)

        val32 = read32(REG_APS_FSMCO) or APS_FSMCO_MAC_ENABLE
        write32(REG_APS_FSMCO, val32)

        count = RTL8XXXU_MAX_REG_POLL
        while (count > 0) {
            val32 = read32(REG_APS_FSMCO);
            if ((val32 and APS_FSMCO_MAC_ENABLE) == 0) break
            uDelay(10)
            count--
        }
        check (count != 0) { "Device is busy" }
    }

    private suspend fun iqkPathA(): Int {
        var reg_eac: Int
        var reg_e94: Int
        var reg_e9c: Int

        write32(REG_FPGA0_IQK, 0x00000000)
        writeRfreg(0, RF6052_REG_GAIN_CCA, 0x00180) // RF_A

        writeRfreg(0, RF6052_REG_WE_LUT, 0x800a0) // RF_A
        writeRfreg(0, RF6052_REG_RCK_OS, 0x20000) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G1, 0x0000f) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G2, 0x07f77) // RF_A

        write32(REG_FPGA0_IQK, 0x80800000.toInt())


        /* Path A IQK setting */
        write32(REG_TX_IQK_TONE_A, 0x18008c1c)
        write32(REG_RX_IQK_TONE_A, 0x38008c1c)
        write32(REG_TX_IQK_TONE_B, 0x38008c1c)
        write32(REG_RX_IQK_TONE_B, 0x38008c1c)

        write32(REG_TX_IQK_PI_A, 0x82140303.toInt())
        write32(REG_RX_IQK_PI_A, 0x68160000)


        /* LO calibration setting */
        write32(REG_IQK_AGC_RSP, 0x00462911)


        /* One shot, path A LOK & IQK */
        write32(REG_IQK_AGC_PTS, 0xf9000000.toInt())
        write32(REG_IQK_AGC_PTS, 0xf8000000.toInt())

        delay(10)
        
        /* Check failed */
        reg_eac = read32(REG_RX_POWER_AFTER_IQK_A_2)
        reg_e94 = read32(REG_TX_POWER_BEFORE_IQK_A)
        reg_e9c = read32(REG_TX_POWER_AFTER_IQK_A)

        if ((reg_eac and (1 shl 28)) != 0 &&
            ((reg_e94 and 0x03ff0000) != 0x01420000) &&
            ((reg_e9c and 0x03ff0000) != 0x00420000))
            return 0x01

        return 0
    }
    private suspend fun rxIqkPathA(): Int {
        var reg_ea4: Int
        var reg_eac: Int
        var reg_e94: Int
        var reg_e9c: Int
        var val32: Int
        var result = 0

        /* Leave IQK mode */
        write32(REG_FPGA0_IQK, 0x00);

        /* Enable path A PA in TX IQK mode */
        writeRfreg(0, RF6052_REG_WE_LUT, 0x800a0) // RF_A
        writeRfreg(0, RF6052_REG_RCK_OS, 0x30000) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G1, 0x0000f) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G2, 0xf1173) // RF_A

        writeRfreg(1, RF6052_REG_WE_LUT, 0x800a0) // RF_B
        writeRfreg(1, RF6052_REG_RCK_OS, 0x30000) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G1, 0x0000f) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G2, 0xf1173) // RF_B

        /* PA/PAD control by 0x56, and set = 0x0 */
        writeRfreg(0, RF6052_REG_GAIN_CCA, 0x00980) // RF_A
        writeRfreg(0, RF6052_REG_PAD_TXG, 0x511e0) // RF_A

        /* Enter IQK mode */
        write32(REG_FPGA0_IQK, 0x80800000.toInt())

        /* TX IQK setting */
        write32(REG_TX_IQK, 0x01007c00)
        write32(REG_RX_IQK, 0x01004800)

        /* path-A IQK setting */
        write32(REG_TX_IQK_TONE_A, 0x18008c1c)
        write32(REG_RX_IQK_TONE_A, 0x38008c1c)
        write32(REG_TX_IQK_TONE_B, 0x38008c1c)
        write32(REG_RX_IQK_TONE_B, 0x38008c1c)

        write32(REG_TX_IQK_PI_A, 0x8216031f.toInt())
        write32(REG_RX_IQK_PI_A, 0x6816031f)

        /* LO calibration setting */
        write32(REG_IQK_AGC_RSP, 0x0046a911)

        /* One shot, path A LOK & IQK */
        write32(REG_IQK_AGC_PTS, 0xf9000000.toInt())
        write32(REG_IQK_AGC_PTS, 0xf8000000.toInt())

        delay(10);

        /* Check failed */
        reg_eac = read32(REG_RX_POWER_AFTER_IQK_A_2)
        reg_e94 = read32(REG_TX_POWER_BEFORE_IQK_A)
        reg_e9c = read32(REG_TX_POWER_AFTER_IQK_A)

        if ((reg_eac and (1 shl 28)) == 0 &&
        ((reg_e94 and 0x03ff0000) != 0x01420000) &&
        ((reg_e9c and 0x03ff0000) != 0x00420000)) {
            result = result or 0x01
        } else {
            /* PA/PAD controlled by 0x0 */
            write32(REG_FPGA0_IQK, 0x00000000)
            writeRfreg(0, RF6052_REG_GAIN_CCA, 0x180) // RF_A
            return result
        }

        val32 = 0x80007c00.toInt() or (reg_e94 and 0x03ff0000) or ((reg_e9c shr 16) and 0x03ff)
        write32(REG_TX_IQK, val32)

        /* Modify RX IQK mode table */
        write32(REG_FPGA0_IQK, 0x00000000)

        writeRfreg(0, RF6052_REG_WE_LUT, 0x800a0) // RF_A
        writeRfreg(0, RF6052_REG_RCK_OS, 0x30000) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G1, 0x0000f) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G2, 0xf7ff2) // RF_A

        writeRfreg(1, RF6052_REG_WE_LUT, 0x800a0) // RF_B
        writeRfreg(1, RF6052_REG_RCK_OS, 0x30000) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G1, 0x0000f) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G2, 0xf7ff2) // RF_B

        /* PA/PAD control by 0x56, and set = 0x0 */
        writeRfreg(0, RF6052_REG_GAIN_CCA, 0x00980) // RF_A
        writeRfreg(0, RF6052_REG_PAD_TXG, 0x510e0) // RF_A

        /* Enter IQK mode */
        write32(REG_FPGA0_IQK, 0x80800000.toInt())

        /* IQK setting */
        write32(REG_RX_IQK, 0x01004800)

        /* Path A IQK setting */
        write32(REG_TX_IQK_TONE_A, 0x38008c1c)
        write32(REG_RX_IQK_TONE_A, 0x18008c1c)
        write32(REG_TX_IQK_TONE_B, 0x38008c1c)
        write32(REG_RX_IQK_TONE_B, 0x38008c1c)

        write32(REG_TX_IQK_PI_A, 0x821608ff.toInt())
        write32(REG_RX_IQK_PI_A, 0x281608ff)

        /* LO calibration setting */
        write32(REG_IQK_AGC_RSP, 0x0046a891)

        /* One shot, path A LOK & IQK */
        write32(REG_IQK_AGC_PTS, 0xf9000000.toInt())
        write32(REG_IQK_AGC_PTS, 0xf8000000.toInt())

        delay(10)

        reg_eac = read32(REG_RX_POWER_AFTER_IQK_A_2)
        reg_ea4 = read32(REG_RX_POWER_BEFORE_IQK_A_2)

        write32(REG_FPGA0_IQK, 0x00000000)
        writeRfreg(0, RF6052_REG_GAIN_CCA, 0x180) // RF_A

        if ((reg_eac and (1 shl 27)) == 0 &&
            ((reg_ea4 and 0x03ff0000) != 0x01320000) &&
            ((reg_eac and 0x03ff0000) != 0x00360000))
        result =  result or 0x02

        return result;
    }
    private suspend fun iqkPathB(): Int {
        var reg_eac: Int
        var reg_eb4: Int
        var reg_ebc: Int

        write32(REG_FPGA0_IQK, 0x00000000)
        writeRfreg(1, RF6052_REG_GAIN_CCA, 0x00180) // RF_B

        writeRfreg(1, RF6052_REG_WE_LUT, 0x800a0) // RF_B
        writeRfreg(1, RF6052_REG_RCK_OS, 0x20000) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G1, 0x0000f) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G2, 0x07f77) // RF_B

        write32(REG_FPGA0_IQK, 0x80800000.toInt())

        /* Path B IQK setting */
        write32(REG_TX_IQK_TONE_A, 0x38008c1c)
        write32(REG_RX_IQK_TONE_A, 0x38008c1c)
        write32(REG_TX_IQK_TONE_B, 0x18008c1c)
        write32(REG_RX_IQK_TONE_B, 0x38008c1c)

        write32(REG_TX_IQK_PI_B, 0x82140303.toInt())
        write32(REG_RX_IQK_PI_B, 0x68160000)

        /* LO calibration setting */
        write32(REG_IQK_AGC_RSP, 0x00462911)

        /* One shot, path A LOK & IQK */
        write32(REG_IQK_AGC_PTS, 0xfa000000.toInt())
        write32(REG_IQK_AGC_PTS, 0xf8000000.toInt())

        delay(10)

        /* Check failed */
        reg_eac = read32(REG_RX_POWER_AFTER_IQK_A_2)
        reg_eb4 = read32(REG_TX_POWER_BEFORE_IQK_B)
        reg_ebc = read32(REG_TX_POWER_AFTER_IQK_B)

        if ((reg_eac and (1 shl 31)) == 0 &&
        ((reg_eb4 and 0x03ff0000) != 0x01420000) &&
        ((reg_ebc and 0x03ff0000) != 0x00420000))
        return 0x01

        return 0
    }
    private suspend fun rxIqkPathB(): Int {
        var reg_eac:Int
        var reg_eb4:Int
        var reg_ebc:Int
        var reg_ec4:Int
        var reg_ecc:Int
        var val32:Int
        var result = 0

        /* Leave IQK mode */
        write32(REG_FPGA0_IQK, 0x00000000)

        /* Enable path A PA in TX IQK mode */
        writeRfreg(1, RF6052_REG_WE_LUT, 0x800a0) // RF_B
        writeRfreg(1, RF6052_REG_RCK_OS, 0x30000) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G1, 0x0000f) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G2, 0xf1173) // RF_B

        writeRfreg(0, RF6052_REG_WE_LUT, 0x800a0) // RF_A
        writeRfreg(0, RF6052_REG_RCK_OS, 0x30000) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G1, 0x0000f) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G2, 0xf1173) // RF_A

        /* PA/PAD control by 0x56, and set = 0x0 */
        writeRfreg(1, RF6052_REG_GAIN_CCA, 0x00980) // RF_B
        writeRfreg(1, RF6052_REG_PAD_TXG, 0x511e0) // RF_B

        /* Enter IQK mode */
        write32(REG_FPGA0_IQK, 0x80800000.toInt())

        /* TX IQK setting */
        write32(REG_TX_IQK, 0x01007c00)
        write32(REG_RX_IQK, 0x01004800)

        /* path-A IQK setting */
        write32(REG_TX_IQK_TONE_A, 0x38008c1c)
        write32(REG_RX_IQK_TONE_A, 0x38008c1c)
        write32(REG_TX_IQK_TONE_B, 0x18008c1c)
        write32(REG_RX_IQK_TONE_B, 0x38008c1c)

        write32(REG_TX_IQK_PI_B, 0x8216031f.toInt())
        write32(REG_RX_IQK_PI_B, 0x6816031f)

        /* LO calibration setting */
        write32(REG_IQK_AGC_RSP, 0x0046a911)

        /* One shot, path A LOK & IQK */
        write32(REG_IQK_AGC_PTS, 0xfa000000.toInt())
        write32(REG_IQK_AGC_PTS, 0xf8000000.toInt())

        delay(10)

        /* Check failed */
        reg_eac = read32(REG_RX_POWER_AFTER_IQK_A_2)
        reg_eb4 = read32(REG_TX_POWER_BEFORE_IQK_B)
        reg_ebc = read32(REG_TX_POWER_AFTER_IQK_B)

        if ((reg_eac and (1 shl 31)) == 0 &&
        ((reg_eb4 and 0x03ff0000) != 0x01420000) &&
        ((reg_ebc and 0x03ff0000) != 0x00420000)) {
            result = result or 0x01
        } else {
            /*
             * PA/PAD controlled by 0x0
             * Vendor driver restores RF_A here which I believe is a bug
             */
            write32(REG_FPGA0_IQK, 0x00000000)
            writeRfreg(1, RF6052_REG_GAIN_CCA, 0x180) // RF_B
            return result
        }

        val32 = 0x80007c00.toInt() or (reg_eb4 and 0x03ff0000) or ((reg_ebc shr 16) and 0x03ff)
        write32(REG_TX_IQK, val32)

        /* Modify RX IQK mode table */
        write32(REG_FPGA0_IQK, 0x00000000)

        writeRfreg(1, RF6052_REG_WE_LUT, 0x800a0) // RF_B
        writeRfreg(1, RF6052_REG_RCK_OS, 0x30000) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G1, 0x0000f) // RF_B
        writeRfreg(1, RF6052_REG_TXPA_G2, 0xf7ff2) // RF_B

        writeRfreg(0, RF6052_REG_WE_LUT, 0x800a0) // RF_A
        writeRfreg(0, RF6052_REG_RCK_OS, 0x30000) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G1, 0x0000f) // RF_A
        writeRfreg(0, RF6052_REG_TXPA_G2, 0xf7ff2) // RF_A

        /* PA/PAD control by 0x56, and set = 0x0 */
        writeRfreg(1, RF6052_REG_GAIN_CCA, 0x00980) // RF_B
        writeRfreg(1, RF6052_REG_PAD_TXG, 0x510e0) // RF_B

        /* Enter IQK mode */
        write32(REG_FPGA0_IQK, 0x80800000.toInt())

        /* IQK setting */
        write32(REG_RX_IQK, 0x01004800)

        /* Path A IQK setting */
        write32(REG_TX_IQK_TONE_A, 0x38008c1c)
        write32(REG_RX_IQK_TONE_A, 0x38008c1c)
        write32(REG_TX_IQK_TONE_B, 0x38008c1c)
        write32(REG_RX_IQK_TONE_B, 0x18008c1c)

        write32(REG_TX_IQK_PI_A, 0x821608ff.toInt())
        write32(REG_RX_IQK_PI_A, 0x281608ff)

        /* LO calibration setting */
        write32(REG_IQK_AGC_RSP, 0x0046a891)

        /* One shot, path A LOK & IQK */
        write32(REG_IQK_AGC_PTS, 0xfa000000.toInt())
        write32(REG_IQK_AGC_PTS, 0xf8000000.toInt())

        delay(10)

        reg_eac = read32(REG_RX_POWER_AFTER_IQK_A_2)
        reg_ec4 = read32(REG_RX_POWER_BEFORE_IQK_B_2)
        reg_ecc = read32(REG_RX_POWER_AFTER_IQK_B_2)

        write32(REG_FPGA0_IQK, 0x00000000)
        writeRfreg(1, RF6052_REG_GAIN_CCA, 0x180) // RF_B

        if ((reg_eac and (1 shl 30)) == 0 &&
            ((reg_ec4 and 0x03ff0000) != 0x01320000) &&
            ((reg_ecc and 0x03ff0000) != 0x00360000))
            result = result or 0x02

        return result
    }

    private fun activeToLps() {
        var val8: Int
        var val16: Int
        var val32: Int

        write8(REG_TXPAUSE, 0xff)

        var retry = 100
        do {
            val32 = read32(REG_SCH_TX_CMD);
            if (val32 == 0) break
        } while(retry-- > 0)
        check(retry > 0) { "Failed to flush TX queue" }


        /* Disable CCK and OFDM, clock gated */
        val8 = read8(REG_SYS_FUNC)
        val8 = val8 and SYS_FUNC_BBRSTB.inv()
        write8(REG_SYS_FUNC, val8)

        uDelay(2)

        /* Reset whole BB */
        val8 = read8(REG_SYS_FUNC)
        val8 = val8 and SYS_FUNC_BB_GLB_RSTN.inv()
        write8(REG_SYS_FUNC, val8)

        /* Reset MAC TRX */
        val16 = read16(REG_CR)
        val16 = val16 and 0xff00
        val16 = val16 or (CR_HCI_TXDMA_ENABLE or CR_HCI_RXDMA_ENABLE)
        write16(REG_CR, val16)

        val16 = read16(REG_CR)
        val16 = val16 and CR_SECURITY_ENABLE.inv()
        write16(REG_CR, val16)

        val8 = read8(REG_DUAL_TSF_RST)
        val8 = val8 or DUAL_TSF_TX_OK
        write8(REG_DUAL_TSF_RST, val8)
    }
    private fun activeToEmu() {
        var val8:Int

        /* Turn off RF */
        val8 = read8(REG_RF_CTRL)
        val8 = val8 and RF_ENABLE.inv()
        write8(REG_RF_CTRL, val8)

        /* Switch DPDT_SEL_P output from register 0x65[2] */
        val8 = read8(REG_LEDCFG2)
        val8 = val8 and LEDCFG2_DPDT_SELECT.inv()
        write8(REG_LEDCFG2, val8)

        /* 0x0005[1] = 1 turn off MAC by HW state machine*/
        val8 = read8(REG_APS_FSMCO + 1)
        val8 = val8 or (1 shl 1)
        write8(REG_APS_FSMCO + 1, val8)

        var count = RTL8XXXU_MAX_REG_POLL
        while (count > 0) {
            val8 = read8(REG_APS_FSMCO + 1)
            if ((val8 and (1 shl 1)) == 0) break
            uDelay(10)
            count--
        }

        check(count == 0) { "Disabling MAC timed out" }
    }
    private fun emuToDisabled() {
        var val8 = read8(REG_APS_FSMCO + 1)
        val8 = val8 and ((1 shl 3) or (1 shl 4)).inv()
        val8 = val8 or (1 shl 3)
        write8(REG_APS_FSMCO + 1, val8)
    }
}
