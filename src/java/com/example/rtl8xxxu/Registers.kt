package com.example.rtl8xxxu

/* 0x0000 ~ 0x00FF = System Configuration */
const val REG_SYS_ISO_CTRL = 0x0000
const val  SYS_ISO_MD2PP = (1 shl 0)
const val  SYS_ISO_ANALOG_IPS = (1 shl 5)
const val  SYS_ISO_DIOR = (1 shl 9)
const val  SYS_ISO_PWC_EV25V = (1 shl 14)
const val  SYS_ISO_PWC_EV12V = (1 shl 15)

const val REG_SYS_FUNC = 0x0002
const val  SYS_FUNC_BBRSTB = (1 shl 0)
const val  SYS_FUNC_BB_GLB_RSTN = (1 shl 1)
const val  SYS_FUNC_USBA = (1 shl 2)
const val  SYS_FUNC_UPLL = (1 shl 3)
const val  SYS_FUNC_USBD = (1 shl 4)
const val  SYS_FUNC_DIO_PCIE = (1 shl 5)
const val  SYS_FUNC_PCIEA = (1 shl 6)
const val  SYS_FUNC_PPLL = (1 shl 7)
const val  SYS_FUNC_PCIED = (1 shl 8)
const val  SYS_FUNC_DIOE = (1 shl 9)
const val  SYS_FUNC_CPU_ENABLE = (1 shl 10)
const val  SYS_FUNC_DCORE = (1 shl 11)
const val  SYS_FUNC_ELDR = (1 shl 12)
const val  SYS_FUNC_DIO_RF = (1 shl 13)
const val  SYS_FUNC_HWPDN = (1 shl 14)
const val  SYS_FUNC_MREGEN = (1 shl 15)

const val REG_APS_FSMCO = 0x0004
const val  APS_FSMCO_PFM_ALDN = (1 shl 1)
const val  APS_FSMCO_PFM_WOWL = (1 shl 3)
const val  APS_FSMCO_ENABLE_POWERDOWN = (1 shl 4)
const val  APS_FSMCO_MAC_ENABLE = (1 shl 8)
const val  APS_FSMCO_MAC_OFF = (1 shl 9)
const val  APS_FSMCO_SW_LPS = (1 shl 10)
const val  APS_FSMCO_HW_SUSPEND = (1 shl 11)
const val  APS_FSMCO_PCIE = (1 shl 12)
const val  APS_FSMCO_HOST = (1 shl 14)
const val  APS_FSMCO_HW_POWERDOWN = (1 shl 15)
const val  APS_FSMCO_WLON_RESET = (1 shl 16)

const val REG_SYS_CLKR = 0x0008
const val  SYS_CLK_ANAD16V_ENABLE = (1 shl 0)
const val  SYS_CLK_ANA8M = (1 shl 1)
const val  SYS_CLK_MACSLP = (1 shl 4)
const val  SYS_CLK_LOADER_ENABLE = (1 shl 5)
const val  SYS_CLK_80M_SSC_DISABLE = (1 shl 7)
const val  SYS_CLK_80M_SSC_ENABLE_HO = (1 shl 8)
const val  SYS_CLK_PHY_SSC_RSTB = (1 shl 9)
const val  SYS_CLK_SEC_CLK_ENABLE = (1 shl 10)
const val  SYS_CLK_MAC_CLK_ENABLE = (1 shl 11)
const val  SYS_CLK_ENABLE = (1 shl 12)
const val  SYS_CLK_RING_CLK_ENABLE = (1 shl 13)

const val REG_9346CR = 0x000a
const val  EEPROM_BOOT = (1 shl 4)
const val  EEPROM_ENABLE = (1 shl 5)

const val REG_EE_VPD = 0x000c
const val REG_AFE_MISC = 0x0010
const val  AFE_MISC_WL_XTAL_CTRL = (1 shl 6)

const val REG_SPS0_CTRL = 0x0011
const val REG_SPS_OCP_CFG = 0x0018
const val REG_8192E_LDOV12_CTRL = 0x0014
const val REG_SYS_SWR_CTRL2 = 0x0014
const val REG_RSV_CTRL = 0x001c
const val  RSV_CTRL_WLOCK_1C = (1 shl 5)
const val  RSV_CTRL_DIS_PRST = (1 shl 6)

const val REG_RF_CTRL = 0x001f
const val  RF_ENABLE = (1 shl 0)
const val  RF_RSTB = (1 shl 1)
const val  RF_SDMRSTB = (1 shl 2)

const val REG_LDOA15_CTRL = 0x0020
const val  LDOA15_ENABLE = (1 shl 0)
const val  LDOA15_STANDBY = (1 shl 1)
const val  LDOA15_OBUF = (1 shl 2)
const val  LDOA15_REG_VOS = (1 shl 3)
const val  LDOA15_VOADJ_SHIFT = 4

const val REG_LDOV12D_CTRL = 0x0021
const val  LDOV12D_ENABLE = (1 shl 0)
const val  LDOV12D_STANDBY = (1 shl 1)
const val  LDOV12D_VADJ_SHIFT = 4

const val REG_LDOHCI12_CTRL = 0x0022

const val REG_LPLDO_CTRL = 0x0023
const val  LPLDO_HSM = (1 shl 2)
const val  LPLDO_LSM_DIS = (1 shl 3)

const val REG_AFE_XTAL_CTRL = 0x0024
const val  AFE_XTAL_ENABLE = (1 shl 0)
const val  AFE_XTAL_B_SELECT = (1 shl 1)
const val  AFE_XTAL_GATE_USB = (1 shl 8)
const val  AFE_XTAL_GATE_AFE = (1 shl 11)
const val  AFE_XTAL_RF_GATE = (1 shl 14)
const val  AFE_XTAL_GATE_DIG = (1 shl 17)
const val  AFE_XTAL_BT_GATE = (1 shl 20)

/*
 * 0x0028 is also known as REG_AFE_CTRL2 on 8723bu/8192eu
 */
const val REG_AFE_PLL_CTRL = 0x0028
const val  AFE_PLL_ENABLE = (1 shl 0)
const val  AFE_PLL_320_ENABLE = (1 shl 1)
const val  APE_PLL_FREF_SELECT = (1 shl 2)
const val  AFE_PLL_EDGE_SELECT = (1 shl 3)
const val  AFE_PLL_WDOGB = (1 shl 4)
const val  AFE_PLL_LPF_ENABLE = (1 shl 5)

const val REG_MAC_PHY_CTRL = 0x002c

const val REG_EFUSE_CTRL = 0x0030
const val REG_EFUSE_TEST = 0x0034
const val  EFUSE_TRPT = (1 shl 7)
/*  00: Wifi Efuse, 01: BT Efuse0, 10: BT Efuse1, 11: BT Efuse2 */
const val  EFUSE_CELL_SEL = ((1 shl 8) or (1 shl 9))
const val  EFUSE_LDOE25_ENABLE = (1 shl 31)
const val  EFUSE_SELECT_MASK = 0x0300
const val  EFUSE_WIFI_SELECT = 0x0000
const val  EFUSE_BT0_SELECT = 0x0100
const val  EFUSE_BT1_SELECT = 0x0200
const val  EFUSE_BT2_SELECT = 0x0300

const val  EFUSE_ACCESS_ENABLE = 0x69	/* RTL8723 only */
const val  EFUSE_ACCESS_DISABLE = 0x00	/* RTL8723 only */

const val REG_PWR_DATA = 0x0038
const val  PWR_DATA_EEPRPAD_RFE_CTRL_EN = (1 shl 11)

const val REG_CAL_TIMER = 0x003c
const val REG_ACLK_MON = 0x003e
const val REG_GPIO_MUXCFG = 0x0040
const val  GPIO_MUXCFG_IO_SEL_ENBT = (1 shl 5)
const val REG_GPIO_IO_SEL = 0x0042
const val REG_MAC_PINMUX_CFG = 0x0043
const val REG_GPIO_PIN_CTRL = 0x0044
const val REG_GPIO_INTM = 0x0048
const val  GPIO_INTM_EDGE_TRIG_IRQ = (1 shl 9)

const val REG_LEDCFG0 = 0x004c
// // const val  LEDCFG0_LED0CM = GENMASK(2, 0)
// const val  LEDCFG0_LED1CM = GENMASK(10, 8)
const val   LED_MODE_SW_CTRL = 0x0
const val   LED_MODE_TX_OR_RX_EVENTS = 0x3
const val  LEDCFG0_LED0SV = (1 shl 3)
const val  LEDCFG0_LED1SV = (1 shl 11)
const val   LED_SW_OFF = 0x0
const val   LED_SW_ON = 0x1
const val  LEDCFG0_LED0_IO_MODE = (1 shl 7)
const val  LEDCFG0_LED1_IO_MODE = (1 shl 15)
const val   LED_IO_MODE_OUTPUT = 0x0
const val   LED_IO_MODE_INPUT = 0x1
const val  LEDCFG0_LED2EN = (1 shl 21)
const val   LED_GPIO_DISABLE = 0x0
const val   LED_GPIO_ENABLE = 0x1
const val  LEDCFG0_DPDT_SELECT = (1 shl 23)
const val REG_LEDCFG1 = 0x004d
const val  LEDCFG1_HW_LED_CONTROL = (1 shl 1)
const val  LEDCFG1_LED_DISABLE = (1 shl 7)
const val REG_LEDCFG2 = 0x004e
const val  LEDCFG2_HW_LED_CONTROL = (1 shl 1)
const val  LEDCFG2_HW_LED_ENABLE = (1 shl 5)
const val  LEDCFG2_SW_LED_DISABLE = (1 shl 3)
const val  LEDCFG2_SW_LED_CONTROL = (1 shl 5)
const val  LEDCFG2_DPDT_SELECT = (1 shl 7)
const val REG_LEDCFG3 = 0x004f
const val REG_LEDCFG = REG_LEDCFG2
const val REG_FSIMR = 0x0050
const val REG_FSISR = 0x0054
const val REG_HSIMR = 0x0058
const val REG_HSISR = 0x005c
/*  RTL8723 WIFI/BT/GPS Multi-Function GPIO Pin Control. */
const val REG_GPIO_PIN_CTRL_2 = 0x0060
/*  RTL8723 WIFI/BT/GPS Multi-Function GPIO Select. */
const val REG_GPIO_IO_SEL_2 = 0x0062
const val  GPIO_IO_SEL_2_GPIO09_INPUT = (1 shl 1)
const val  GPIO_IO_SEL_2_GPIO09_IRQ = (1 shl 9)

/*  RTL8723B */
const val REG_PAD_CTRL1 = 0x0064
const val  PAD_CTRL1_SW_DPDT_SEL_DATA = (1 shl 0)

/*  RTL8723 only WIFI/BT/GPS Multi-Function control source. */
const val REG_MULTI_FUNC_CTRL = 0x0068

const val  MULTI_FN_WIFI_HW_PWRDOWN_EN = (1 shl 0)	/* Enable GPIO[9] as WiFi HW
						   powerdown source */
const val  MULTI_FN_WIFI_HW_PWRDOWN_SL = (1 shl 1)	/* WiFi HW powerdown polarity
						   control */
const val  MULTI_WIFI_FUNC_EN = (1 shl 2)	/* WiFi function enable */

const val  MULTI_WIFI_HW_ROF_EN = (1 shl 3)	/* Enable GPIO[9] as WiFi RF HW
						   powerdown source */
const val  MULTI_BT_HW_PWRDOWN_EN = (1 shl 16)	/* Enable GPIO[11] as BT HW
						   powerdown source */
const val  MULTI_BT_HW_PWRDOWN_SL = (1 shl 17)	/* BT HW powerdown polarity
						   control */
const val  MULTI_BT_FUNC_EN = (1 shl 18)	/* BT function enable */
const val  MULTI_BT_HW_ROF_EN = (1 shl 19)	/* Enable GPIO[11] as BT/GPS
						   RF HW powerdown source */
const val  MULTI_GPS_HW_PWRDOWN_EN = (1 shl 20)	/* Enable GPIO[10] as GPS HW
						   powerdown source */
const val  MULTI_GPS_HW_PWRDOWN_SL = (1 shl 21)	/* GPS HW powerdown polarity
						   control */
const val  MULTI_GPS_FUNC_EN = (1 shl 22)	/* GPS function enable */

const val REG_AFE_CTRL4 = 0x0078	/* 8192eu/8723bu */
const val REG_LDO_SW_CTRL = 0x007c	/* 8192eu */

const val REG_MCU_FW_DL = 0x0080
const val  MCU_FW_DL_ENABLE = (1 shl 0)
const val  MCU_FW_DL_READY = (1 shl 1)
const val  MCU_FW_DL_CSUM_REPORT = (1 shl 2)
const val  MCU_MAC_INIT_READY = (1 shl 3)
const val  MCU_BB_INIT_READY = (1 shl 4)
const val  MCU_RF_INIT_READY = (1 shl 5)
const val  MCU_WINT_INIT_READY = (1 shl 6)
const val  MCU_FW_RAM_SEL = (1 shl 7)	/* 1: RAM, 0:ROM */
const val  MCU_CP_RESET = (1 shl 23)

const val REG_HMBOX_EXT_0 = 0x0088
const val REG_HMBOX_EXT_1 = 0x008a
const val REG_HMBOX_EXT_2 = 0x008c
const val REG_HMBOX_EXT_3 = 0x008e

const val REG_RSVD_1 = 0x0097

/* Interrupt registers for 8192e/8723bu/8812 */
const val REG_HIMR0 = 0x00b0
const val IMR0_TXCCK = (1 shl 30)	/* TXRPT interrupt when CCX bit
						   of the packet is set */
const val IMR0_PSTIMEOUT = (1 shl 29)	/* Power Save Time Out Int */
const val IMR0_GTINT4 = (1 shl 28)	/* Set when GTIMER4 expires */
const val IMR0_GTINT3 = (1 shl 27)	/* Set when GTIMER3 expires */
const val IMR0_TBDER = (1 shl 26)	/* Transmit Beacon0 Error */
const val IMR0_TBDOK = (1 shl 25)	/* Transmit Beacon0 OK */
const val IMR0_TSF_BIT32_TOGGLE = (1 shl 24)	/* TSF Timer BIT32 toggle
						   indication interrupt */
const val IMR0_BCNDMAINT0 = (1 shl 20)	/* Beacon DMA Interrupt 0 */
const val IMR0_BCNDERR0 = (1 shl 16)	/* Beacon Queue DMA Error 0 */
const val IMR0_HSISR_IND_ON_INT = (1 shl 15)	/* HSISR Indicator (HSIMR &
						   HSISR is true) */
const val IMR0_BCNDMAINT_E = (1 shl 14)	/* Beacon DMA Interrupt
						   Extension for Win7 */
const val IMR0_ATIMEND = (1 shl 12)	/* CTWidnow End or
						   ATIM Window End */
const val IMR0_HISR1_IND_INT = (1 shl 11)	/* HISR1 Indicator
						   (HISR1 & HIMR1 is true) */
const val IMR0_C2HCMD = (1 shl 10)	/* CPU to Host Command INT
						   Status, Write 1 to clear */
const val IMR0_CPWM2 = (1 shl 9)	/* CPU power Mode exchange INT
						   Status, Write 1 to clear */
const val IMR0_CPWM = (1 shl 8)	/* CPU power Mode exchange INT
						   Status, Write 1 to clear */
const val IMR0_HIGHDOK = (1 shl 7)	/* High Queue DMA OK */
const val IMR0_MGNTDOK = (1 shl 6)	/* Management Queue DMA OK */
const val IMR0_BKDOK = (1 shl 5)	/* AC_BK DMA OK */
const val IMR0_BEDOK = (1 shl 4)	/* AC_BE DMA OK */
const val IMR0_VIDOK = (1 shl 3)	/* AC_VI DMA OK */
const val IMR0_VODOK = (1 shl 2)	/* AC_VO DMA OK */
const val IMR0_RDU = (1 shl 1)	/* Rx Descriptor Unavailable */
const val IMR0_ROK = (1 shl 0)	/* Receive DMA OK */
const val REG_HISR0 = 0x00b4
const val REG_HIMR1 = 0x00b8
const val IMR1_BCNDMAINT7 = (1 shl 27)	/* Beacon DMA Interrupt 7 */
const val IMR1_BCNDMAINT6 = (1 shl 26)	/* Beacon DMA Interrupt 6 */
const val IMR1_BCNDMAINT5 = (1 shl 25)	/* Beacon DMA Interrupt 5 */
const val IMR1_BCNDMAINT4 = (1 shl 24)	/* Beacon DMA Interrupt 4 */
const val IMR1_BCNDMAINT3 = (1 shl 23)	/* Beacon DMA Interrupt 3 */
const val IMR1_BCNDMAINT2 = (1 shl 22)	/* Beacon DMA Interrupt 2 */
const val IMR1_BCNDMAINT1 = (1 shl 21)	/* Beacon DMA Interrupt 1 */
const val IMR1_BCNDERR7 = (1 shl 20)	/* Beacon Queue DMA Err Int 7 */
const val IMR1_BCNDERR6 = (1 shl 19)	/* Beacon Queue DMA Err Int 6 */
const val IMR1_BCNDERR5 = (1 shl 18)	/* Beacon Queue DMA Err Int 5 */
const val IMR1_BCNDERR4 = (1 shl 17)	/* Beacon Queue DMA Err Int 4 */
const val IMR1_BCNDERR3 = (1 shl 16)	/* Beacon Queue DMA Err Int 3 */
const val IMR1_BCNDERR2 = (1 shl 15)	/* Beacon Queue DMA Err Int 2 */
const val IMR1_BCNDERR1 = (1 shl 14)	/* Beacon Queue DMA Err Int 1 */
const val IMR1_ATIMEND_E = (1 shl 13)	/* ATIM Window End Extension
						   for Win7 */
const val IMR1_TXERR = (1 shl 11)	/* Tx Error Flag Int Status,
						   write 1 to clear */
const val IMR1_RXERR = (1 shl 10)	/* Rx Error Flag Int Status,
						   write 1 to clear */
const val IMR1_TXFOVW = (1 shl 9)	/* Transmit FIFO Overflow */
const val IMR1_RXFOVW = (1 shl 8)	/* Receive FIFO Overflow */
const val REG_HISR1 = 0x00bc

/*  Host suspend counter on FPGA platform */
const val REG_HOST_SUSP_CNT = 0x00bc
/*  Efuse access protection for RTL8723 */
const val REG_EFUSE_ACCESS = 0x00cf
const val REG_BIST_SCAN = 0x00d0
const val REG_BIST_RPT = 0x00d4
const val REG_BIST_ROM_RPT = 0x00d8
const val REG_RSVD_4 = 0x00dc
const val REG_USB_SIE_INTF = 0x00e0
const val REG_PCIE_MIO_INTF = 0x00e4
const val REG_PCIE_MIO_INTD = 0x00e8
const val REG_HPON_FSM = 0x00ec
const val  HPON_FSM_BONDING_MASK = ((1 shl 22) or (1 shl 23))
const val  HPON_FSM_BONDING_1T2R = (1 shl 22)
const val REG_SYS_CFG = 0x00f0
const val  SYS_CFG_XCLK_VLD = (1 shl 0)
const val  SYS_CFG_ACLK_VLD = (1 shl 1)
const val  SYS_CFG_UCLK_VLD = (1 shl 2)
const val  SYS_CFG_PCLK_VLD = (1 shl 3)
const val  SYS_CFG_PCIRSTB = (1 shl 4)
const val  SYS_CFG_V15_VLD = (1 shl 5)
const val  SYS_CFG_TRP_B15V_EN = (1 shl 7)
const val  SYS_CFG_SW_OFFLOAD_EN = (1 shl 7)	/* For chips with IOL support */
const val  SYS_CFG_SIC_IDLE = (1 shl 8)
const val  SYS_CFG_BD_MAC2 = (1 shl 9)
const val  SYS_CFG_BD_MAC1 = (1 shl 10)
const val  SYS_CFG_IC_MACPHY_MODE = (1 shl 11)
const val  SYS_CFG_CHIP_VER = ((1 shl 12) or (1 shl 13) or (1 shl 14) or (1 shl 15))
const val  SYS_CFG_BT_FUNC = (1 shl 16)
const val  SYS_CFG_VENDOR_ID = (1 shl 19)
const val  SYS_CFG_VENDOR_EXT_MASK = ((1 shl 18) or (1 shl 19))
const val   SYS_CFG_VENDOR_ID_TSMC = 0
const val   SYS_CFG_VENDOR_ID_SMIC = (1 shl 18)
const val   SYS_CFG_VENDOR_ID_UMC = (1 shl 19)
const val  SYS_CFG_PAD_HWPD_IDN = (1 shl 22)
const val  SYS_CFG_TRP_VAUX_EN = (1 shl 23)
const val  SYS_CFG_TRP_BT_EN = (1 shl 24)
const val  SYS_CFG_SPS_LDO_SEL = (1 shl 24)	/* 8192eu */
const val  SYS_CFG_BD_PKG_SEL = (1 shl 25)
const val  SYS_CFG_BD_HCI_SEL = (1 shl 26)
const val  SYS_CFG_TYPE_ID = (1 shl 27)
const val  SYS_CFG_RTL_ID = (1 shl 23) /*  TestChip ID,
						    1:Test(RLE); 0:MP(RL) */
const val  SYS_CFG_SPS_SEL = (1 shl 24) /*  1:LDO regulator mode;
						    0:Switching regulator mode*/
const val  SYS_CFG_CHIP_VERSION_MASK = 0xf000	/* Bit 12 - 15 */

const val REG_GPIO_OUTSTS = 0x00f4	/*  For RTL8723 only. */
const val  GPIO_EFS_HCI_SEL = ((1 shl 0) or (1 shl 1))
const val  GPIO_PAD_HCI_SEL = ((1 shl 2) or (1 shl 3))
const val  GPIO_HCI_SEL = ((1 shl 4) or (1 shl 5))
const val  GPIO_PKG_SEL_HCI = (1 shl 6)
const val  GPIO_FEN_GPS = (1 shl 7)
const val  GPIO_FEN_BT = (1 shl 8)
const val  GPIO_FEN_WL = (1 shl 9)
const val  GPIO_FEN_PCI = (1 shl 10)
const val  GPIO_FEN_USB = (1 shl 11)
const val  GPIO_BTRF_HWPDN_N = (1 shl 12)
const val  GPIO_WLRF_HWPDN_N = (1 shl 13)
const val  GPIO_PDN_BT_N = (1 shl 14)
const val  GPIO_PDN_GPS_N = (1 shl 15)
const val  GPIO_BT_CTL_HWPDN = (1 shl 16)
const val  GPIO_GPS_CTL_HWPDN = (1 shl 17)
const val  GPIO_PPHY_SUSB = (1 shl 20)
const val  GPIO_UPHY_SUSB = (1 shl 21)
const val  GPIO_PCI_SUSEN = (1 shl 22)
const val  GPIO_USB_SUSEN = (1 shl 23)
const val  GPIO_RF_RL_ID = ((1 shl 31) or (1 shl 30) or (1 shl 29) or (1 shl 28))

const val REG_SYS_CFG2 = 0x00fc	/* 8192eu */

/* 0x0100 ~ 0x01FF = MACTOP General Configuration */
const val REG_CR = 0x0100
const val  CR_HCI_TXDMA_ENABLE = (1 shl 0)
const val  CR_HCI_RXDMA_ENABLE = (1 shl 1)
const val  CR_TXDMA_ENABLE = (1 shl 2)
const val  CR_RXDMA_ENABLE = (1 shl 3)
const val  CR_PROTOCOL_ENABLE = (1 shl 4)
const val  CR_SCHEDULE_ENABLE = (1 shl 5)
const val  CR_MAC_TX_ENABLE = (1 shl 6)
const val  CR_MAC_RX_ENABLE = (1 shl 7)
const val  CR_SW_BEACON_ENABLE = (1 shl 8)
const val  CR_SECURITY_ENABLE = (1 shl 9)
const val  CR_CALTIMER_ENABLE = (1 shl 10)

/* Media Status Register */
const val REG_MSR = 0x0102
const val  MSR_LINKTYPE_MASK = 0x3
const val  MSR_LINKTYPE_NONE = 0x0
const val  MSR_LINKTYPE_ADHOC = 0x1
const val  MSR_LINKTYPE_STATION = 0x2
const val  MSR_LINKTYPE_AP = 0x3

const val REG_PBP = 0x0104
const val  PBP_PAGE_SIZE_RX_SHIFT = 0
const val  PBP_PAGE_SIZE_TX_SHIFT = 4
const val  PBP_PAGE_SIZE_64 = 0x0
const val  PBP_PAGE_SIZE_128 = 0x1
const val  PBP_PAGE_SIZE_256 = 0x2
const val  PBP_PAGE_SIZE_512 = 0x3
const val  PBP_PAGE_SIZE_1024 = 0x4

/* 8188eu IOL magic */
const val REG_PKT_BUF_ACCESS_CTRL = 0x0106
const val  PKT_BUF_ACCESS_CTRL_TX = 0x69
const val  PKT_BUF_ACCESS_CTRL_RX = 0xa5

const val REG_TRXDMA_CTRL = 0x010c
const val  TRXDMA_CTRL_RXDMA_AGG_EN = (1 shl 2)
const val  TRXDMA_CTRL_VOQ_SHIFT = 4
const val  TRXDMA_CTRL_VIQ_SHIFT = 6
const val  TRXDMA_CTRL_BEQ_SHIFT = 8
const val  TRXDMA_CTRL_BKQ_SHIFT = 10
const val  TRXDMA_CTRL_MGQ_SHIFT = 12
const val  TRXDMA_CTRL_HIQ_SHIFT = 14
const val  TRXDMA_CTRL_VOQ_SHIFT_8192F = 4
const val  TRXDMA_CTRL_VIQ_SHIFT_8192F = 7
const val  TRXDMA_CTRL_BEQ_SHIFT_8192F = 10
const val  TRXDMA_CTRL_BKQ_SHIFT_8192F = 13
const val  TRXDMA_CTRL_MGQ_SHIFT_8192F = 16
const val  TRXDMA_CTRL_HIQ_SHIFT_8192F = 19
const val  TRXDMA_QUEUE_LOW = 1
const val  TRXDMA_QUEUE_NORMAL = 2
const val  TRXDMA_QUEUE_HIGH = 3

const val REG_TRXFF_BNDY = 0x0114
const val REG_TRXFF_STATUS = 0x0118
const val REG_RXFF_PTR = 0x011c
const val REG_HIMR = 0x0120
const val REG_HISR = 0x0124
const val REG_HIMRE = 0x0128
const val REG_HISRE = 0x012c
const val REG_CPWM = 0x012f
const val REG_FWIMR = 0x0130
const val REG_FWISR = 0x0134
const val REG_FTIMR = 0x0138
const val REG_PKTBUF_DBG_CTRL = 0x0140
const val REG_PKTBUF_DBG_DATA_L = 0x0144
const val REG_PKTBUF_DBG_DATA_H = 0x0148

const val REG_TC0_CTRL = 0x0150
const val REG_TC1_CTRL = 0x0154
const val REG_TC2_CTRL = 0x0158
const val REG_TC3_CTRL = 0x015c
const val REG_TC4_CTRL = 0x0160
const val REG_TCUNIT_BASE = 0x0164
const val REG_MBIST_START = 0x0174
const val REG_MBIST_DONE = 0x0178
const val REG_MBIST_FAIL = 0x017c
/* 8188EU */
const val REG_32K_CTRL = 0x0194
const val REG_C2HEVT_MSG_NORMAL = 0x01a0
const val C2H_HW_FEATURE_REPORT = 0x19
const val C2H_HW_FEATURE_DUMP = 0xfd
/* 8192EU/8723BU/8812 */
const val REG_C2HEVT_CMD_ID_8723B = 0x01ae
const val REG_C2HEVT_CLEAR = 0x01af
const val REG_C2HEVT_MSG_TEST = 0x01b8
const val REG_MCUTST_1 = 0x01c0
const val REG_FMTHR = 0x01c8
const val REG_HMTFR = 0x01cc
const val REG_HMBOX_0 = 0x01d0
const val REG_HMBOX_1 = 0x01d4
const val REG_HMBOX_2 = 0x01d8
const val REG_HMBOX_3 = 0x01dc

const val REG_LLT_INIT = 0x01e0
const val  LLT_OP_INACTIVE = 0x0
const val  LLT_OP_WRITE = (0x1 shl 30)
const val  LLT_OP_READ = (0x2 shl 30)
const val  LLT_OP_MASK = (0x3 shl 30)

const val REG_BB_ACCESS_CTRL = 0x01e8
const val REG_BB_ACCESS_DATA = 0x01ec

const val REG_HMBOX_EXT0_8723B = 0x01f0
const val REG_HMBOX_EXT1_8723B = 0x01f4
const val REG_HMBOX_EXT2_8723B = 0x01f8
const val REG_HMBOX_EXT3_8723B = 0x01fc

/* 0x0200 ~ 0x027F = TXDMA Configuration */
const val REG_RQPN = 0x0200
const val  RQPN_HI_PQ_SHIFT = 0
const val  RQPN_LO_PQ_SHIFT = 8
const val  RQPN_PUB_PQ_SHIFT = 16
const val  RQPN_LOAD = (1 shl 31)

const val REG_FIFOPAGE = 0x0204
const val REG_TDECTRL = 0x0208
const val  BIT_BCN_VALID = (1 shl 16)

const val REG_DWBCN0_CTRL_8188F = REG_TDECTRL

const val REG_TXDMA_OFFSET_CHK = 0x020c
const val  TXDMA_OFFSET_DROP_DATA_EN = (1 shl 9)
const val REG_TXDMA_STATUS = 0x0210
const val REG_RQPN_NPQ = 0x0214
const val  RQPN_NPQ_SHIFT = 0
const val  RQPN_EPQ_SHIFT = 16

const val REG_AUTO_LLT = 0x0224
const val  AUTO_LLT_INIT_LLT = (1 shl 16)

const val REG_DWBCN1_CTRL_8723B = 0x0228
const val  BIT_SW_BCN_SEL = (1 shl 20)

/* 0x0280 ~ 0x02FF = RXDMA Configuration */
const val REG_RXDMA_AGG_PG_TH = 0x0280	/* 0-7 : USB DMA size bits
						   8-14: USB DMA timeout
						   15  : Aggregation enable
						         Only seems to be used
							 on 8723bu/8192eu */
const val  RXDMA_USB_AGG_ENABLE = (1 shl 31)
const val REG_RXPKT_NUM = 0x0284
const val  RXPKT_NUM_RXDMA_IDLE = (1 shl 17)
const val  RXPKT_NUM_RW_RELEASE_EN = (1 shl 18)
const val REG_RXDMA_STATUS = 0x0288

/* Presumably only found on newer chips such as 8723bu */
const val REG_RX_DMA_CTRL_8723B = 0x0286
const val REG_RXDMA_PRO_8723B = 0x0290
const val  RXDMA_PRO_DMA_MODE = (1 shl 1)		/* Set to 0x1. */
// const val  RXDMA_PRO_DMA_BURST_CNT = GENMASK(3, 2)	/* Set to 0x3. */
// const val  RXDMA_PRO_DMA_BURST_SIZE = GENMASK(5, 4)	/* Set to 0x1. */

const val REG_EARLY_MODE_CONTROL_8710B = 0x02bc

const val REG_RF_BB_CMD_ADDR = 0x02c0
const val REG_RF_BB_CMD_DATA = 0x02c4

/*  spec version 11 */
/* 0x0400 ~ 0x047F = Protocol Configuration */
/* 8192c, 8192d */
const val REG_VOQ_INFO = 0x0400
const val REG_VIQ_INFO = 0x0404
const val REG_BEQ_INFO = 0x0408
const val REG_BKQ_INFO = 0x040c
/* 8188e, 8723a, 8812a, 8821a, 8192e, 8723b */
const val REG_Q0_INFO = 0x400
const val REG_Q1_INFO = 0x404
const val REG_Q2_INFO = 0x408
const val REG_Q3_INFO = 0x40c

const val REG_MGQ_INFO = 0x0410
const val REG_HGQ_INFO = 0x0414
const val REG_BCNQ_INFO = 0x0418

const val REG_CPU_MGQ_INFORMATION = 0x041c
const val REG_FWHW_TXQ_CTRL = 0x0420
const val  FWHW_TXQ_CTRL_AMPDU_RETRY = (1 shl 7)
const val  FWHW_TXQ_CTRL_XMIT_MGMT_ACK = (1 shl 12)
const val  EN_BCNQ_DL = (1 shl 22)

const val REG_HWSEQ_CTRL = 0x0423
const val REG_TXPKTBUF_BCNQ_BDNY = 0x0424
const val REG_TXPKTBUF_MGQ_BDNY = 0x0425
const val REG_LIFETIME_EN = 0x0426
const val REG_MULTI_BCNQ_OFFSET = 0x0427

const val REG_SPEC_SIFS = 0x0428
const val  SPEC_SIFS_CCK_MASK = 0x00ff
const val  SPEC_SIFS_CCK_SHIFT = 0
const val  SPEC_SIFS_OFDM_MASK = 0xff00
const val  SPEC_SIFS_OFDM_SHIFT = 8

const val REG_RETRY_LIMIT = 0x042a
const val  RETRY_LIMIT_LONG_SHIFT = 0
const val  RETRY_LIMIT_LONG_MASK = 0x003f
const val  RETRY_LIMIT_SHORT_SHIFT = 8
const val  RETRY_LIMIT_SHORT_MASK = 0x3f00

const val REG_DARFRC = 0x0430
const val REG_RARFRC = 0x0438
const val REG_RESPONSE_RATE_SET = 0x0440
const val  RESPONSE_RATE_BITMAP_ALL = 0xfffff
const val  RESPONSE_RATE_RRSR_CCK_ONLY_1M = 0xffff1
const val  RESPONSE_RATE_RRSR_INIT_2G = 0x15f
const val  RESPONSE_RATE_RRSR_INIT_5G = 0x150
const val  RSR_1M = (1 shl 0)
const val  RSR_2M = (1 shl 1)
const val  RSR_5_5M = (1 shl 2)
const val  RSR_11M = (1 shl 3)
const val  RSR_6M = (1 shl 4)
const val  RSR_9M = (1 shl 5)
const val  RSR_12M = (1 shl 6)
const val  RSR_18M = (1 shl 7)
const val  RSR_24M = (1 shl 8)
const val  RSR_36M = (1 shl 9)
const val  RSR_48M = (1 shl 10)
const val  RSR_54M = (1 shl 11)
const val  RSR_MCS0 = (1 shl 12)
const val  RSR_MCS1 = (1 shl 13)
const val  RSR_MCS2 = (1 shl 14)
const val  RSR_MCS3 = (1 shl 15)
const val  RSR_MCS4 = (1 shl 16)
const val  RSR_MCS5 = (1 shl 17)
const val  RSR_MCS6 = (1 shl 18)
const val  RSR_MCS7 = (1 shl 19)
const val  RSR_RSC_LOWER_SUB_CHANNEL = (1 shl 21)	/* 0x200000 */
const val  RSR_RSC_UPPER_SUB_CHANNEL = (1 shl 22)	/* 0x400000 */
const val  RSR_RSC_BANDWIDTH_40M = (RSR_RSC_UPPER_SUB_CHANNEL or RSR_RSC_LOWER_SUB_CHANNEL)
const val  RSR_ACK_SHORT_PREAMBLE = (1 shl 23)

const val REG_ARFR0 = 0x0444
const val REG_ARFR1 = 0x0448
const val REG_ARFR2 = 0x044c
const val REG_ARFR3 = 0x0450
const val REG_CCK_CHECK = 0x0454
const val BIT_BCN_PORT_SEL = (1 shl 5)
const val REG_AMPDU_MAX_TIME_8723B = 0x0456
const val REG_AGGLEN_LMT = 0x0458
const val REG_AMPDU_MIN_SPACE = 0x045c
const val REG_TXPKTBUF_WMAC_LBK_BF_HD = 0x045d
const val REG_FAST_EDCA_CTRL = 0x0460
const val REG_RD_RESP_PKT_TH = 0x0463
const val REG_INIRTS_RATE_SEL = 0x0480
/* 8723bu */
const val REG_DATA_SUBCHANNEL = 0x0483
/* 8723au */
const val REG_INIDATA_RATE_SEL = 0x0484
/* MACID_SLEEP_1/3 for 8723b, 8192e, 8812a, 8821a */
const val REG_MACID_SLEEP_3_8732B = 0x0484
const val REG_MACID_SLEEP_1_8732B = 0x0488

const val REG_POWER_STATUS = 0x04a4
const val REG_POWER_STAGE1 = 0x04b4
const val REG_POWER_STAGE2 = 0x04b8
const val REG_AMPDU_BURST_MODE_8723B = 0x04bc
const val REG_PKT_VO_VI_LIFE_TIME = 0x04c0
const val REG_PKT_BE_BK_LIFE_TIME = 0x04c2
const val REG_STBC_SETTING = 0x04c4
const val REG_QUEUE_CTRL = 0x04c6
const val REG_HT_SINGLE_AMPDU_8723B = 0x04c7
const val  HT_SINGLE_AMPDU_ENABLE = (1 shl 7)
const val REG_PROT_MODE_CTRL = 0x04c8
const val REG_MAX_AGGR_NUM = 0x04ca
const val REG_RTS_MAX_AGGR_NUM = 0x04cb
const val REG_BAR_MODE_CTRL = 0x04cc
const val REG_RA_TRY_RATE_AGG_LMT = 0x04cf
/* MACID_DROP for 8723a */
const val REG_MACID_DROP_8732A = 0x04d0
/* EARLY_MODE_CONTROL 8188e */
const val REG_EARLY_MODE_CONTROL_8188E = 0x04d0
/* MACID_SLEEP_2 for 8723b, 8192e, 8812a, 8821a */
const val REG_MACID_SLEEP_2_8732B = 0x04d0
const val REG_MACID_SLEEP = 0x04d4
const val REG_NQOS_SEQ = 0x04dc
const val REG_QOS_SEQ = 0x04de
const val REG_NEED_CPU_HANDLE = 0x04e0
const val REG_PKT_LOSE_RPT = 0x04e1
const val REG_PTCL_ERR_STATUS = 0x04e2
const val REG_TX_REPORT_CTRL = 0x04ec
const val  TX_REPORT_CTRL_TIMER_ENABLE = (1 shl 1)

const val REG_TX_REPORT_TIME = 0x04f0
const val REG_DUMMY = 0x04fc

/* 0x0500 ~ 0x05FF = EDCA Configuration */
const val REG_EDCA_VO_PARAM = 0x0500
const val REG_EDCA_VI_PARAM = 0x0504
const val REG_EDCA_BE_PARAM = 0x0508
const val REG_EDCA_BK_PARAM = 0x050c
const val  EDCA_PARAM_ECW_MIN_SHIFT = 8
const val  EDCA_PARAM_ECW_MAX_SHIFT = 12
const val  EDCA_PARAM_TXOP_SHIFT = 16
const val REG_BEACON_TCFG = 0x0510
const val REG_PIFS = 0x0512
const val REG_RDG_PIFS = 0x0513
const val REG_SIFS_CCK = 0x0514
const val REG_SIFS_OFDM = 0x0516
const val REG_TSFTR_SYN_OFFSET = 0x0518
const val REG_AGGR_BREAK_TIME = 0x051a
const val REG_SLOT = 0x051b
const val REG_TX_PTCL_CTRL = 0x0520
const val REG_TXPAUSE = 0x0522
const val REG_DIS_TXREQ_CLR = 0x0523
const val REG_RD_CTRL = 0x0524
const val REG_TBTT_PROHIBIT = 0x0540
const val REG_RD_NAV_NXT = 0x0544
const val REG_NAV_PROT_LEN = 0x0546

const val REG_BEACON_CTRL = 0x0550
const val REG_BEACON_CTRL_1 = 0x0551
const val  BEACON_ATIM = (1 shl 0)
const val  BEACON_CTRL_MBSSID = (1 shl 1)
const val  BEACON_CTRL_TX_BEACON_RPT = (1 shl 2)
const val  BEACON_FUNCTION_ENABLE = (1 shl 3)
const val  BEACON_DISABLE_TSF_UPDATE = (1 shl 4)

const val REG_MBID_NUM = 0x0552
const val REG_DUAL_TSF_RST = 0x0553
const val  DUAL_TSF_RESET_TSF0 = (1 shl 0)
const val  DUAL_TSF_RESET_TSF1 = (1 shl 1)
const val  DUAL_TSF_RESET_P2P = (1 shl 4)
const val  DUAL_TSF_TX_OK = (1 shl 5)

/*  The same as REG_MBSSID_BCN_SPACE */
const val REG_BCN_INTERVAL = 0x0554
const val REG_MBSSID_BCN_SPACE = 0x0554

const val REG_DRIVER_EARLY_INT = 0x0558
const val  DRIVER_EARLY_INT_TIME = 5

const val REG_BEACON_DMA_TIME = 0x0559
const val  BEACON_DMA_ATIME_INT_TIME = 2

const val REG_ATIMWND = 0x055a
const val REG_USTIME_TSF_8723B = 0x055c
const val REG_BCN_MAX_ERR = 0x055d
const val REG_RXTSF_OFFSET_CCK = 0x055e
const val REG_RXTSF_OFFSET_OFDM = 0x055f
const val REG_TSFTR = 0x0560
const val REG_TSFTR1 = 0x0568
const val REG_INIT_TSFTR = 0x0564
const val REG_ATIMWND_1 = 0x0570
const val REG_PSTIMER = 0x0580
const val REG_TIMER0 = 0x0584
const val REG_TIMER1 = 0x0588
const val REG_ACM_HW_CTRL = 0x05c0
const val  ACM_HW_CTRL_BK = (1 shl 0)
const val  ACM_HW_CTRL_BE = (1 shl 1)
const val  ACM_HW_CTRL_VI = (1 shl 2)
const val  ACM_HW_CTRL_VO = (1 shl 3)
const val REG_ACM_RST_CTRL = 0x05c1
const val REG_ACMAVG = 0x05c2
const val REG_VO_ADMTIME = 0x05c4
const val REG_VI_ADMTIME = 0x05c6
const val REG_BE_ADMTIME = 0x05c8
const val REG_EDCA_RANDOM_GEN = 0x05cc
const val REG_SCH_TXCMD = 0x05d0

/* define REG_FW_TSF_SYNC_CNT = 0x04a0 */
const val REG_SCH_TX_CMD = 0x05f8
const val REG_FW_RESET_TSF_CNT_1 = 0x05fc
const val REG_FW_RESET_TSF_CNT_0 = 0x05fd
const val REG_FW_BCN_DIS_CNT = 0x05fe

/* 0x0600 ~ 0x07FF  WMAC Configuration */
const val REG_APSD_CTRL = 0x0600
const val  APSD_CTRL_OFF = (1 shl 6)
const val  APSD_CTRL_OFF_STATUS = (1 shl 7)
const val REG_BW_OPMODE = 0x0603
const val  BW_OPMODE_20MHZ = (1 shl 2)
const val  BW_OPMODE_5G = (1 shl 1)
const val  BW_OPMODE_11J = (1 shl 0)

const val REG_TCR = 0x0604

/* Receive Configuration Register */
const val REG_RCR = 0x0608
const val  RCR_ACCEPT_AP = (1 shl 0)  /* Accept all unicast packet */
const val  RCR_ACCEPT_PHYS_MATCH = (1 shl 1)  /* Accept phys match packet */
const val  RCR_ACCEPT_MCAST = (1 shl 2)
const val  RCR_ACCEPT_BCAST = (1 shl 3)
const val  RCR_ACCEPT_ADDR3 = (1 shl 4)  /* Accept address 3 match
						 packet */
const val  RCR_ACCEPT_PM = (1 shl 5)  /* Accept power management
						 packet */
const val  RCR_CHECK_BSSID_MATCH = (1 shl 6)  /* Accept BSSID match packet */
const val  RCR_CHECK_BSSID_BEACON = (1 shl 7)  /* Accept BSSID match packet
						 (Rx beacon, probe rsp) */
const val  RCR_ACCEPT_CRC32 = (1 shl 8)  /* Accept CRC32 error packet */
const val  RCR_ACCEPT_ICV = (1 shl 9)  /* Accept ICV error packet */
const val  RCR_ACCEPT_DATA_FRAME = (1 shl 11) /* Accept all data pkt or use
						   REG_RXFLTMAP2 */
const val  RCR_ACCEPT_CTRL_FRAME = (1 shl 12) /* Accept all control pkt or use
						   REG_RXFLTMAP1 */
const val  RCR_ACCEPT_MGMT_FRAME = (1 shl 13) /* Accept all mgmt pkt or use
						   REG_RXFLTMAP0 */
const val  RCR_HTC_LOC_CTRL = (1 shl 14) /* MFC<--HTC=1 MFC-->HTC=0 */
const val  RCR_UC_DATA_PKT_INT_ENABLE = (1 shl 16) /* Enable unicast data packet
						   interrupt */
const val  RCR_BM_DATA_PKT_INT_ENABLE = (1 shl 17) /* Enable broadcast data packet
						   interrupt */
const val  RCR_TIM_PARSER_ENABLE = (1 shl 18) /* Enable RX beacon TIM parser*/
const val  RCR_MFBEN = (1 shl 22)
const val  RCR_LSIG_ENABLE = (1 shl 23) /* Enable LSIG TXOP Protection
						   function. Search KEYCAM for
						   each rx packet to check if
						   LSIGEN bit is set. */
const val  RCR_MULTI_BSSID_ENABLE = (1 shl 24) /* Enable Multiple BssId */
const val  RCR_FORCE_ACK = (1 shl 26)
const val  RCR_ACCEPT_BA_SSN = (1 shl 27) /* Accept BA SSN */
const val  RCR_APPEND_PHYSTAT = (1 shl 28)
const val  RCR_APPEND_ICV = (1 shl 29)
const val  RCR_APPEND_MIC = (1 shl 30)
const val  RCR_APPEND_FCS = (1 shl 31) /* WMAC append FCS after */

const val REG_RX_PKT_LIMIT = 0x060c
const val REG_RX_DLK_TIME = 0x060d
const val REG_RX_DRVINFO_SZ = 0x060f

const val REG_MACID = 0x0610
const val REG_BSSID = 0x0618
const val REG_MAR = 0x0620
const val REG_MBIDCAMCFG = 0x0628

const val REG_USTIME_EDCA = 0x0638
const val REG_MAC_SPEC_SIFS = 0x063a

/*  20100719 Joseph: Hardware register definition change. (HW datasheet v54) */
/*  [15:8]SIFS_R2T_OFDM, [7:0]SIFS_R2T_CCK */
const val REG_R2T_SIFS = 0x063c
/*  [15:8]SIFS_T2T_OFDM, [7:0]SIFS_T2T_CCK */
const val REG_T2T_SIFS = 0x063e
const val REG_ACKTO = 0x0640
const val REG_CTS2TO = 0x0641
const val REG_EIFS = 0x0642

/* WMA, BA, CCX */
const val REG_NAV_CTRL = 0x0650
/* In units of 128us */
const val REG_NAV_UPPER = 0x0652
const val  NAV_UPPER_UNIT = 128

const val REG_BACAMCMD = 0x0654
const val REG_BACAMCONTENT = 0x0658
const val REG_LBDLY = 0x0660
const val REG_FWDLY = 0x0661
const val REG_RXERR_RPT = 0x0664
const val REG_WMAC_TRXPTCL_CTL = 0x0668
const val  WMAC_TRXPTCL_CTL_BW_MASK = ((1 shl 7) or (1 shl 8))
const val  WMAC_TRXPTCL_CTL_BW_20 = 0
const val  WMAC_TRXPTCL_CTL_BW_40 = (1 shl 7)
const val  WMAC_TRXPTCL_CTL_BW_80 = (1 shl 8)

/*  Security */
const val REG_CAM_CMD = 0x0670
const val  CAM_CMD_POLLING = (1 shl 31)
const val  CAM_CMD_WRITE = (1 shl 16)
const val  CAM_CMD_KEY_SHIFT = 3
const val REG_CAM_WRITE = 0x0674
const val  CAM_WRITE_VALID = (1 shl 15)
const val REG_CAM_READ = 0x0678
const val REG_CAM_DEBUG = 0x067c
const val REG_SECURITY_CFG = 0x0680
const val  SEC_CFG_TX_USE_DEFKEY = (1 shl 0)
const val  SEC_CFG_RX_USE_DEFKEY = (1 shl 1)
const val  SEC_CFG_TX_SEC_ENABLE = (1 shl 2)
const val  SEC_CFG_RX_SEC_ENABLE = (1 shl 3)
const val  SEC_CFG_SKBYA2 = (1 shl 4)
const val  SEC_CFG_NO_SKMC = (1 shl 5)
const val  SEC_CFG_TXBC_USE_DEFKEY = (1 shl 6)
const val  SEC_CFG_RXBC_USE_DEFKEY = (1 shl 7)

/*  Power */
const val REG_WOW_CTRL = 0x0690
const val REG_PSSTATUS = 0x0691
const val REG_PS_RX_INFO = 0x0692
const val REG_LPNAV_CTRL = 0x0694
const val REG_WKFMCAM_CMD = 0x0698
const val REG_WKFMCAM_RWD = 0x069c

/*
 * RX Filters: each bit corresponds to the numerical value of the subtype.
 * If it is set the subtype frame type is passed. The filter is only used when
 * the RCR_ACCEPT_DATA_FRAME, RCR_ACCEPT_CTRL_FRAME, RCR_ACCEPT_MGMT_FRAME bit
 * in the RCR are low.
 *
 * Example: Beacon subtype is binary 1000 which is decimal 8 so we have to set
 * bit 8 (0x100) in REG_RXFLTMAP0 to enable reception.
 */
const val REG_RXFLTMAP0 = 0x06a0	/* Management frames */
const val REG_RXFLTMAP1 = 0x06a2	/* Control frames */
const val REG_RXFLTMAP2 = 0x06a4	/* Data frames */

const val REG_BCN_PSR_RPT = 0x06a8
const val REG_CALB32K_CTRL = 0x06ac
const val REG_PKT_MON_CTRL = 0x06b4
const val REG_BT_COEX_TABLE1 = 0x06c0
const val REG_BT_COEX_TABLE2 = 0x06c4
const val REG_BT_COEX_TABLE3 = 0x06c8
const val REG_BT_COEX_TABLE4 = 0x06cc
const val REG_WMAC_RESP_TXINFO = 0x06d8

const val REG_MACID1 = 0x0700
const val REG_BSSID1 = 0x0708

/*
 * This seems to be 8723bu specific
 */
const val REG_BT_CONTROL_8723BU = 0x0764
const val  BT_CONTROL_BT_GRANT = (1 shl 12)

const val REG_PORT_CONTROL_8710B = 0x076d
const val REG_WLAN_ACT_CONTROL_8723B = 0x076e

const val REG_FPGA0_RF_MODE = 0x0800
const val  FPGA_RF_MODE = (1 shl 0)
const val  FPGA_RF_MODE_JAPAN = (1 shl 1)
const val  FPGA_RF_MODE_CCK = (1 shl 24)
const val  FPGA_RF_MODE_OFDM = (1 shl 25)

const val REG_FPGA0_TX_INFO = 0x0804
const val  FPGA0_TX_INFO_OFDM_PATH_A = (1 shl 0)
const val  FPGA0_TX_INFO_OFDM_PATH_B = (1 shl 1)
const val  FPGA0_TX_INFO_OFDM_PATH_C = (1 shl 2)
const val  FPGA0_TX_INFO_OFDM_PATH_D = (1 shl 3)
const val REG_FPGA0_PSD_FUNC = 0x0808
const val REG_FPGA0_TX_GAIN = 0x080c
const val REG_FPGA0_RF_TIMING1 = 0x0810
const val REG_FPGA0_RF_TIMING2 = 0x0814
const val REG_FPGA0_POWER_SAVE = 0x0818
const val  FPGA0_PS_LOWER_CHANNEL = (1 shl 26)
const val  FPGA0_PS_UPPER_CHANNEL = (1 shl 27)

const val REG_FPGA0_XA_HSSI_PARM1 = 0x0820	/* RF 3 wire register */
const val  FPGA0_HSSI_PARM1_PI = (1 shl 8)
const val REG_FPGA0_XA_HSSI_PARM2 = 0x0824
const val REG_FPGA0_XB_HSSI_PARM1 = 0x0828
const val REG_FPGA0_XB_HSSI_PARM2 = 0x082c
const val  FPGA0_HSSI_3WIRE_DATA_LEN = 0x800
const val  FPGA0_HSSI_3WIRE_ADDR_LEN = 0x400
const val  FPGA0_HSSI_PARM2_ADDR_SHIFT = 23
const val  FPGA0_HSSI_PARM2_ADDR_MASK = 0x7f800000	/* 0xff shl 23 */
const val  FPGA0_HSSI_PARM2_CCK_HIGH_PWR = (1 shl 9)
const val  FPGA0_HSSI_PARM2_EDGE_READ = (1 shl 31)

const val REG_TX_AGC_B_RATE18_06 = 0x0830
const val REG_TX_AGC_B_RATE54_24 = 0x0834
const val REG_TX_AGC_B_CCK1_55_MCS32 = 0x0838
const val REG_TX_AGC_B_MCS03_MCS00 = 0x083c

const val REG_FPGA0_XA_LSSI_PARM = 0x0840
const val REG_FPGA0_XB_LSSI_PARM = 0x0844
const val  FPGA0_LSSI_PARM_ADDR_SHIFT = 20
const val  FPGA0_LSSI_PARM_ADDR_MASK = 0x0ff00000
const val  FPGA0_LSSI_PARM_DATA_MASK = 0x000fffff

const val REG_TX_AGC_B_MCS07_MCS04 = 0x0848
const val REG_TX_AGC_B_MCS11_MCS08 = 0x084c

const val REG_FPGA0_XCD_SWITCH_CTRL = 0x085c

const val REG_FPGA0_XA_RF_INT_OE = 0x0860	/* RF Channel switch */
const val REG_FPGA0_XB_RF_INT_OE = 0x0864
const val  FPGA0_INT_OE_ANTENNA_AB_OPEN = 0x000
const val  FPGA0_INT_OE_ANTENNA_A = (1 shl 8)
const val  FPGA0_INT_OE_ANTENNA_B = (1 shl 9)
const val  FPGA0_INT_OE_ANTENNA_MASK = (FPGA0_INT_OE_ANTENNA_A or FPGA0_INT_OE_ANTENNA_B)

const val REG_TX_AGC_B_MCS15_MCS12 = 0x0868
const val REG_TX_AGC_B_CCK11_A_CCK2_11 = 0x086c

const val REG_FPGA0_XAB_RF_SW_CTRL = 0x0870
const val REG_FPGA0_XA_RF_SW_CTRL = 0x0870	/* 16 bit */
const val REG_FPGA0_XB_RF_SW_CTRL = 0x0872	/* 16 bit */
const val REG_FPGA0_XCD_RF_SW_CTRL = 0x0874
const val REG_FPGA0_XC_RF_SW_CTRL = 0x0874	/* 16 bit */
const val REG_FPGA0_XD_RF_SW_CTRL = 0x0876	/* 16 bit */
const val  FPGA0_RF_3WIRE_DATA = (1 shl 0)
const val  FPGA0_RF_3WIRE_CLOC = (1 shl 1)
const val  FPGA0_RF_3WIRE_LOAD = (1 shl 2)
const val  FPGA0_RF_3WIRE_RW = (1 shl 3)
const val  FPGA0_RF_3WIRE_MASK = 0xf
const val  FPGA0_RF_RFENV = (1 shl 4)
const val  FPGA0_RF_TRSW = (1 shl 5)	/* Useless now */
const val  FPGA0_RF_TRSWB = (1 shl 6)
const val  FPGA0_RF_ANTSW = (1 shl 8)
const val  FPGA0_RF_ANTSWB = (1 shl 9)
const val  FPGA0_RF_PAPE = (1 shl 10)
const val  FPGA0_RF_PAPE5G = (1 shl 11)
const val  FPGA0_RF_BD_CTRL_SHIFT = 16

const val REG_FPGA0_XAB_RF_PARM = 0x0878	/* Antenna select path in ODM */
const val REG_FPGA0_XA_RF_PARM = 0x0878	/* 16 bit */
const val REG_FPGA0_XB_RF_PARM = 0x087a	/* 16 bit */
const val REG_FPGA0_XCD_RF_PARM = 0x087c
const val REG_FPGA0_XC_RF_PARM = 0x087c	/* 16 bit */
const val REG_FPGA0_XD_RF_PARM = 0x087e	/* 16 bit */
const val  FPGA0_RF_PARM_RFA_ENABLE = (1 shl 1)
const val  FPGA0_RF_PARM_RFB_ENABLE = (1 shl 17)
const val  FPGA0_RF_PARM_CLK_GATE = (1 shl 31)

const val REG_FPGA0_ANALOG1 = 0x0880
const val REG_FPGA0_ANALOG2 = 0x0884
const val  FPGA0_ANALOG2_20MHZ = (1 shl 10)
const val REG_FPGA0_ANALOG3 = 0x0888
const val REG_FPGA0_ANALOG4 = 0x088c

const val REG_NHM_TH9_TH10_8723B = 0x0890
const val REG_NHM_TIMER_8723B = 0x0894
const val REG_NHM_TH3_TO_TH0_8723B = 0x0898
const val REG_NHM_TH7_TO_TH4_8723B = 0x089c

const val REG_FPGA0_XA_LSSI_READBACK = 0x08a0	/* Tranceiver LSSI Readback */
const val REG_FPGA0_XB_LSSI_READBACK = 0x08a4
const val REG_FPGA0_PSD_REPORT = 0x08b4
const val REG_HSPI_XA_READBACK = 0x08b8	/* Transceiver A HSPI read */
const val REG_HSPI_XB_READBACK = 0x08bc	/* Transceiver B HSPI read */

const val REG_FPGA1_RF_MODE = 0x0900

const val REG_FPGA1_TX_INFO = 0x090c
const val  FPGA1_TX_ANT_MASK = 0x0000000f
const val  FPGA1_TX_ANT_L_MASK = 0x000000f0
const val  FPGA1_TX_ANT_NON_HT_MASK = 0x00000f00
const val  FPGA1_TX_ANT_HT1_MASK = 0x0000f000
const val  FPGA1_TX_ANT_HT2_MASK = 0x000f0000
const val  FPGA1_TX_ANT_HT_S1_MASK = 0x00f00000
const val  FPGA1_TX_ANT_NON_HT_S1_MASK = 0x0f000000
const val  FPGA1_TX_OFDM_TXSC_MASK = 0x30000000

const val REG_ANT_MAPPING1 = 0x0914
const val REG_RFE_OPT = 0x0920
const val REG_DPDT_CTRL = 0x092c	/* 8723BU */
const val REG_RFE_CTRL_ANTA_SRC = 0x0930	/* 8723BU */
const val REG_RFE_CTRL_ANT_SRC1 = 0x0934
const val REG_RFE_CTRL_ANT_SRC2 = 0x0938
const val REG_RFE_CTRL_ANT_SRC3 = 0x093c
const val REG_RFE_PATH_SELECT = 0x0940	/* 8723BU */
const val REG_RFE_BUFFER = 0x0944	/* 8723BU */
const val REG_S0S1_PATH_SWITCH = 0x0948	/* 8723BU */
const val REG_RX_DFIR_MOD_97F = 0x0948
const val REG_OFDM_RX_DFIR = 0x954
const val REG_RFE_OPT62 = 0x0968

const val REG_CCK0_SYSTEM = 0x0a00
const val  CCK0_SIDEBAND = (1 shl 4)

const val REG_CCK0_AFE_SETTING = 0x0a04
const val  CCK0_AFE_RX_MASK = 0x0f000000
const val  CCK0_AFE_TX_MASK = 0xf0000000
const val  CCK0_AFE_RX_ANT_A = 0
const val  CCK0_AFE_RX_ANT_B = (1 shl 26)
const val  CCK0_AFE_RX_ANT_C = (1 shl 27)
const val  CCK0_AFE_RX_ANT_D = ((1 shl 26) or (1 shl 27))
const val  CCK0_AFE_RX_ANT_OPTION_A = 0
const val  CCK0_AFE_RX_ANT_OPTION_B = (1 shl 24)
const val  CCK0_AFE_RX_ANT_OPTION_C = (1 shl 25)
const val  CCK0_AFE_RX_ANT_OPTION_D = ((1 shl 24) or (1 shl 25))
const val  CCK0_AFE_TX_ANT_A = (1 shl 31)
const val  CCK0_AFE_TX_ANT_B = (1 shl 30)

const val REG_CCK_ANTDIV_PARA2 = 0x0a04
const val REG_BB_POWER_SAVE4 = 0x0a74

/* 8188eu */
const val REG_LNA_SWITCH = 0x0b2c
const val  LNA_SWITCH_DISABLE_CSCG = (1 shl 22)
const val  LNA_SWITCH_OUTPUT_CG = (1 shl 31)

const val REG_CCK_PD_THRESH = 0x0a0a
const val  CCK_PD_TYPE1_LV0_TH = 0x40
const val  CCK_PD_TYPE1_LV1_TH = 0x83
const val  CCK_PD_TYPE1_LV2_TH = 0xcd
const val  CCK_PD_TYPE1_LV3_TH = 0xdd
const val  CCK_PD_TYPE1_LV4_TH = 0xed

const val REG_CCK0_TX_FILTER1 = 0x0a20
const val REG_CCK0_TX_FILTER2 = 0x0a24
const val REG_CCK0_DEBUG_PORT = 0x0a28	/* debug port and Tx filter3 */
const val REG_AGC_RPT = 0xa80
const val  AGC_RPT_CCK = (1 shl 7)
const val REG_CCK0_TX_FILTER3 = 0x0aac

const val REG_CONFIG_ANT_A = 0x0b68
const val REG_CONFIG_ANT_B = 0x0b6c

const val REG_OFDM0_TRX_PATH_ENABLE = 0x0c04
const val OFDM_RF_PATH_RX_MASK = 0x0f
const val OFDM_RF_PATH_RX_A = (1 shl 0)
const val OFDM_RF_PATH_RX_B = (1 shl 1)
const val OFDM_RF_PATH_RX_C = (1 shl 2)
const val OFDM_RF_PATH_RX_D = (1 shl 3)
const val OFDM_RF_PATH_TX_MASK = 0xf0
const val OFDM_RF_PATH_TX_A = (1 shl 4)
const val OFDM_RF_PATH_TX_B = (1 shl 5)
const val OFDM_RF_PATH_TX_C = (1 shl 6)
const val OFDM_RF_PATH_TX_D = (1 shl 7)

const val REG_OFDM0_TR_MUX_PAR = 0x0c08

const val REG_OFDM0_FA_RSTC = 0x0c0c

const val REG_DOWNSAM_FACTOR = 0x0c10

const val REG_OFDM0_XA_RX_AFE = 0x0c10
const val REG_OFDM0_XA_RX_IQ_IMBALANCE = 0x0c14
const val REG_OFDM0_XB_RX_IQ_IMBALANCE = 0x0c1c

const val REG_OFDM0_ENERGY_CCA_THRES = 0x0c4c

const val REG_OFDM0_RX_D_SYNC_PATH = 0x0c40
const val  OFDM0_SYNC_PATH_NOTCH_FILTER = (1 shl 1)

const val REG_OFDM0_XA_AGC_CORE1 = 0x0c50
const val REG_OFDM0_XA_AGC_CORE2 = 0x0c54
const val REG_OFDM0_XB_AGC_CORE1 = 0x0c58
const val REG_OFDM0_XB_AGC_CORE2 = 0x0c5c
const val REG_OFDM0_XC_AGC_CORE1 = 0x0c60
const val REG_OFDM0_XC_AGC_CORE2 = 0x0c64
const val REG_OFDM0_XD_AGC_CORE1 = 0x0c68
const val REG_OFDM0_XD_AGC_CORE2 = 0x0c6c
const val  OFDM0_X_AGC_CORE1_IGI_MASK = 0x0000007F

const val REG_OFDM0_AGC_PARM1 = 0x0c70

const val REG_OFDM0_AGC_RSSI_TABLE = 0x0c78

const val REG_OFDM0_XA_TX_IQ_IMBALANCE = 0x0c80
const val REG_OFDM0_XB_TX_IQ_IMBALANCE = 0x0c88
const val REG_OFDM0_XC_TX_IQ_IMBALANCE = 0x0c90
const val REG_OFDM0_XD_TX_IQ_IMBALANCE = 0x0c98

const val REG_OFDM0_XC_TX_AFE = 0x0c94
const val REG_OFDM0_XD_TX_AFE = 0x0c9c

const val REG_OFDM0_RX_IQ_EXT_ANTA = 0x0ca0

/* 8188eu */
const val REG_ANTDIV_PARA1 = 0x0ca4

const val REG_RXIQB_EXT = 0x0ca8

/* 8723bu */
const val REG_OFDM0_TX_PSDO_NOISE_WEIGHT = 0x0ce4

const val REG_OFDM1_LSTF = 0x0d00
const val  OFDM_LSTF_PRIME_CH_LOW = (1 shl 10)
const val  OFDM_LSTF_PRIME_CH_HIGH = (1 shl 11)
const val  OFDM_LSTF_PRIME_CH_MASK = (OFDM_LSTF_PRIME_CH_LOW or OFDM_LSTF_PRIME_CH_HIGH)
const val  OFDM_LSTF_CONTINUE_TX = (1 shl 28)
const val  OFDM_LSTF_SINGLE_CARRIER = (1 shl 29)
const val  OFDM_LSTF_SINGLE_TONE = (1 shl 30)
const val  OFDM_LSTF_MASK = 0x70000000

const val REG_OFDM1_TRX_PATH_ENABLE = 0x0d04
const val REG_OFDM1_CFO_TRACKING = 0x0d2c
const val  CFO_TRACKING_ATC_STATUS = (1 shl 11)
const val REG_OFDM1_CSI_FIX_MASK1 = 0x0d40
const val REG_OFDM1_CSI_FIX_MASK2 = 0x0d44

const val REG_ANAPWR1 = 0x0d94

const val REG_TX_AGC_A_RATE18_06 = 0x0e00
const val REG_TX_AGC_A_RATE54_24 = 0x0e04
const val REG_TX_AGC_A_CCK1_MCS32 = 0x0e08
const val REG_TX_AGC_A_MCS03_MCS00 = 0x0e10
const val REG_TX_AGC_A_MCS07_MCS04 = 0x0e14
const val REG_TX_AGC_A_MCS11_MCS08 = 0x0e18
const val REG_TX_AGC_A_MCS15_MCS12 = 0x0e1c

const val REG_NP_ANTA = 0x0e20

const val REG_TAP_UPD_97F = 0x0e24

const val REG_FPGA0_IQK = 0x0e28

const val REG_TX_IQK_TONE_A = 0x0e30
const val REG_RX_IQK_TONE_A = 0x0e34
const val REG_TX_IQK_PI_A = 0x0e38
const val REG_RX_IQK_PI_A = 0x0e3c

const val REG_TX_IQK = 0x0e40
const val REG_RX_IQK = 0x0e44
const val REG_IQK_AGC_PTS = 0x0e48
const val REG_IQK_AGC_RSP = 0x0e4c
const val REG_TX_IQK_TONE_B = 0x0e50
const val REG_RX_IQK_TONE_B = 0x0e54
const val REG_TX_IQK_PI_B = 0x0e58
const val REG_RX_IQK_PI_B = 0x0e5c
const val REG_IQK_AGC_CONT = 0x0e60

const val REG_BLUETOOTH = 0x0e6c
const val REG_RX_WAIT_CCA = 0x0e70
const val REG_TX_CCK_RFON = 0x0e74
const val REG_TX_CCK_BBON = 0x0e78
const val REG_TX_OFDM_RFON = 0x0e7c
const val REG_TX_OFDM_BBON = 0x0e80
const val REG_TX_TO_RX = 0x0e84
const val REG_TX_TO_TX = 0x0e88
const val REG_RX_CCK = 0x0e8c

const val REG_TX_POWER_BEFORE_IQK_A = 0x0e94
const val REG_IQK_RPT_TXA = 0x0e98
const val REG_TX_POWER_AFTER_IQK_A = 0x0e9c

const val REG_RX_POWER_BEFORE_IQK_A = 0x0ea0
const val REG_RX_POWER_BEFORE_IQK_A_2 = 0x0ea4
const val REG_RX_POWER_AFTER_IQK_A = 0x0ea8
const val REG_IQK_RPT_RXA = 0x0ea8
const val REG_RX_POWER_AFTER_IQK_A_2 = 0x0eac

const val REG_TX_POWER_BEFORE_IQK_B = 0x0eb4
const val REG_IQK_RPT_TXB = 0x0eb8
const val REG_TX_POWER_AFTER_IQK_B = 0x0ebc

const val REG_RX_POWER_BEFORE_IQK_B = 0x0ec0
const val REG_RX_POWER_BEFORE_IQK_B_2 = 0x0ec4
const val REG_RX_POWER_AFTER_IQK_B = 0x0ec8
const val REG_IQK_RPT_RXB = 0x0ec8
const val REG_RX_POWER_AFTER_IQK_B_2 = 0x0ecc

const val REG_RX_OFDM = 0x0ed0
const val REG_RX_WAIT_RIFS = 0x0ed4
const val REG_RX_TO_RX = 0x0ed8
const val REG_STANDBY = 0x0edc
const val REG_SLEEP = 0x0ee0
const val REG_PMPD_ANAEN = 0x0eec

const val REG_FW_START_ADDRESS = 0x1000
const val REG_FW_START_ADDRESS_8192F = 0x4000

const val REG_SW_GPIO_SHARE_CTRL_0 = 0x1038
const val REG_SW_GPIO_SHARE_CTRL_1 = 0x103c
const val REG_GPIO_A0 = 0x1050
const val REG_GPIO_B0 = 0x105b

const val REG_USB_INFO = 0xfe17
const val REG_USB_HIMR = 0xfe38
const val  USB_HIMR_TIMEOUT2 = (1 shl 31)
const val  USB_HIMR_TIMEOUT1 = (1 shl 30)
const val  USB_HIMR_PSTIMEOUT = (1 shl 29)
const val  USB_HIMR_GTINT4 = (1 shl 28)
const val  USB_HIMR_GTINT3 = (1 shl 27)
const val  USB_HIMR_TXBCNERR = (1 shl 26)
const val  USB_HIMR_TXBCNOK = (1 shl 25)
const val  USB_HIMR_TSF_BIT32_TOGGLE = (1 shl 24)
const val  USB_HIMR_BCNDMAINT3 = (1 shl 23)
const val  USB_HIMR_BCNDMAINT2 = (1 shl 22)
const val  USB_HIMR_BCNDMAINT1 = (1 shl 21)
const val  USB_HIMR_BCNDMAINT0 = (1 shl 20)
const val  USB_HIMR_BCNDOK3 = (1 shl 19)
const val  USB_HIMR_BCNDOK2 = (1 shl 18)
const val  USB_HIMR_BCNDOK1 = (1 shl 17)
const val  USB_HIMR_BCNDOK0 = (1 shl 16)
const val  USB_HIMR_HSISR_IND = (1 shl 15)
const val  USB_HIMR_BCNDMAINT_E = (1 shl 14)
/* RSVD = (1 shl 13) */
const val  USB_HIMR_CTW_END = (1 shl 12)
/* RSVD = (1 shl 11) */
const val  USB_HIMR_C2HCMD = (1 shl 10)
const val  USB_HIMR_CPWM2 = (1 shl 9)
const val  USB_HIMR_CPWM = (1 shl 8)
const val  USB_HIMR_HIGHDOK = (1 shl 7)	/*  High Queue DMA OK
						    Interrupt */
const val  USB_HIMR_MGNTDOK = (1 shl 6)	/*  Management Queue DMA OK
						    Interrupt */
const val  USB_HIMR_BKDOK = (1 shl 5)	/*  AC_BK DMA OK Interrupt */
const val  USB_HIMR_BEDOK = (1 shl 4)	/*  AC_BE DMA OK Interrupt */
const val  USB_HIMR_VIDOK = (1 shl 3)	/*  AC_VI DMA OK Interrupt */
const val  USB_HIMR_VODOK = (1 shl 2)	/*  AC_VO DMA Interrupt */
const val  USB_HIMR_RDU = (1 shl 1)	/*  Receive Descriptor
						    Unavailable */
const val  USB_HIMR_ROK = (1 shl 0)	/*  Receive DMA OK Interrupt */

const val REG_USB_ACCESS_TIMEOUT = 0xfe4c

const val REG_USB_SPECIAL_OPTION = 0xfe55
const val  USB_SPEC_USB_AGG_ENABLE = (1 shl 3)	/* Enable USB aggregation */
const val  USB_SPEC_INT_BULK_SELECT = (1 shl 4)	/* Use interrupt endpoint to
						   deliver interrupt packet.
						   0: Use int, 1: use bulk */
const val REG_USB_HRPWM = 0xfe58
const val REG_USB_DMA_AGG_TO = 0xfe5b
const val REG_USB_AGG_TIMEOUT = 0xfe5c
const val REG_USB_AGG_THRESH = 0xfe5d

const val REG_NORMAL_SIE_VID = 0xfe60	/* 0xfe60 - 0xfe61 */
const val REG_NORMAL_SIE_PID = 0xfe62	/* 0xfe62 - 0xfe63 */
const val REG_NORMAL_SIE_OPTIONAL = 0xfe64
const val REG_NORMAL_SIE_EP = 0xfe65	/* 0xfe65 - 0xfe67 */
const val REG_NORMAL_SIE_EP_TX = 0xfe66
const val  NORMAL_SIE_EP_TX_HIGH_MASK = 0x000f
const val  NORMAL_SIE_EP_TX_NORMAL_MASK = 0x00f0
const val  NORMAL_SIE_EP_TX_LOW_MASK = 0x0f00

const val REG_NORMAL_SIE_PHY = 0xfe68	/* 0xfe68 - 0xfe6b */
const val REG_NORMAL_SIE_OPTIONAL2 = 0xfe6c
const val REG_NORMAL_SIE_GPS_EP = 0xfe6d	/* RTL8723 only */
const val REG_NORMAL_SIE_MAC_ADDR = 0xfe70	/* 0xfe70 - 0xfe75 */
const val REG_NORMAL_SIE_STRING = 0xfe80	/* 0xfe80 - 0xfedf */

/*
 * 8710B register addresses between 0x00 and 0xff must have 0x8000
 * added to them. We take care of that in the rtl8xxxu_read{8,16,32}
 * and rtl8xxxu_write{8,16,32} functions.
 */
const val REG_SYS_FUNC_8710B = 0x0004
const val REG_AFE_CTRL_8710B = 0x0050
const val REG_WL_RF_PSS_8710B = 0x005c
const val REG_EFUSE_INDIRECT_CTRL_8710B = 0x006c
const val  NORMAL_REG_READ_OFFSET = 0x83000000
const val  NORMAL_REG_WRITE_OFFSET = 0x84000000
const val  EFUSE_READ_OFFSET = 0x85000000
const val  EFUSE_WRITE_OFFSET = 0x86000000
const val REG_HIMR0_8710B = 0x0080
const val REG_HISR0_8710B = 0x0084
/*
 * 8710B uses this instead of REG_MCU_FW_DL, but at least bits
 * 0-7 have the same meaning.
 */
const val REG_8051FW_CTRL_V1_8710B = 0x0090
const val REG_USB_HOST_INDIRECT_DATA_8710B = 0x009c
const val REG_WL_STATUS_8710B = 0x00f0
const val REG_USB_HOST_INDIRECT_ADDR_8710B = 0x00f8

/*
 * 8710B registers which must be accessed through rtl8710b_read_syson_reg
 * and rtl8710b_write_syson_reg.
 */
const val SYSON_REG_BASE_ADDR_8710B = 0x40000000
const val REG_SYS_XTAL_CTRL0_8710B = 0x060
const val REG_SYS_EEPROM_CTRL0_8710B = 0x0e0
const val REG_SYS_SYSTEM_CFG0_8710B = 0x1f0
const val REG_SYS_SYSTEM_CFG1_8710B = 0x1f4
const val REG_SYS_SYSTEM_CFG2_8710B = 0x1f8

/* RF6052 registers */
const val RF6052_REG_AC = 0x00
const val RF6052_REG_IQADJ_G1 = 0x01
const val RF6052_REG_IQADJ_G2 = 0x02
const val RF6052_REG_BS_PA_APSET_G1_G4 = 0x03
const val RF6052_REG_BS_PA_APSET_G5_G8 = 0x04
const val RF6052_REG_POW_TRSW = 0x05
const val RF6052_REG_GAIN_RX = 0x06
const val RF6052_REG_GAIN_TX = 0x07
const val RF6052_REG_TXM_IDAC = 0x08
const val RF6052_REG_IPA_G = 0x09
const val RF6052_REG_TXBIAS_G = 0x0a
const val RF6052_REG_TXPA_AG = 0x0b
const val RF6052_REG_IPA_A = 0x0c
const val RF6052_REG_TXBIAS_A = 0x0d
const val RF6052_REG_BS_PA_APSET_G9_G11 = 0x0e
const val RF6052_REG_BS_IQGEN = 0x0f
const val RF6052_REG_MODE1 = 0x10
const val RF6052_REG_MODE2 = 0x11
const val RF6052_REG_RX_AGC_HP = 0x12
const val RF6052_REG_TX_AGC = 0x13
const val RF6052_REG_BIAS = 0x14
const val RF6052_REG_IPA = 0x15
const val RF6052_REG_TXBIAS = 0x16
const val RF6052_REG_POW_ABILITY = 0x17
const val RF6052_REG_MODE_AG = 0x18	/* RF channel and BW switch */
const val  MODE_AG_CHANNEL_MASK = 0x3ff
const val  MODE_AG_CHANNEL_20MHZ = (1 shl 10)
const val  MODE_AG_BW_MASK = ((1 shl 10) or (1 shl 11))
const val  MODE_AG_BW_20MHZ_8723B = ((1 shl 10) or (1 shl 11))
const val  MODE_AG_BW_40MHZ_8723B = (1 shl 10)
const val  MODE_AG_BW_80MHZ_8723B = 0

const val RF6052_REG_TOP = 0x19
const val RF6052_REG_RX_G1 = 0x1a
const val RF6052_REG_RX_G2 = 0x1b
const val RF6052_REG_RX_BB2 = 0x1c
const val RF6052_REG_RX_BB1 = 0x1d
const val RF6052_REG_RCK1 = 0x1e
const val RF6052_REG_RCK2 = 0x1f
const val RF6052_REG_TX_G1 = 0x20
const val RF6052_REG_TX_G2 = 0x21
const val RF6052_REG_TX_G3 = 0x22
const val RF6052_REG_TX_BB1 = 0x23
const val RF6052_REG_T_METER = 0x24
const val RF6052_REG_SYN_G1 = 0x25	/* RF TX Power control */
const val RF6052_REG_SYN_G2 = 0x26	/* RF TX Power control */
const val RF6052_REG_SYN_G3 = 0x27	/* RF TX Power control */
const val RF6052_REG_SYN_G4 = 0x28	/* RF TX Power control */
const val RF6052_REG_SYN_G5 = 0x29	/* RF TX Power control */
const val RF6052_REG_SYN_G6 = 0x2a	/* RF TX Power control */
const val RF6052_REG_SYN_G7 = 0x2b	/* RF TX Power control */
const val RF6052_REG_SYN_G8 = 0x2c	/* RF TX Power control */

const val RF6052_REG_RCK_OS = 0x30	/* RF TX PA control */

const val RF6052_REG_TXPA_G1 = 0x31	/* RF TX PA control */
const val RF6052_REG_TXPA_G2 = 0x32	/* RF TX PA control */
const val RF6052_REG_TXPA_G3 = 0x33	/* RF TX PA control */

/*
 * NextGen regs: 8723BU
 */
const val RF6052_REG_GAIN_P1 = 0x35
const val RF6052_REG_T_METER_8723B = 0x42
const val RF6052_REG_UNKNOWN_43 = 0x43
const val RF6052_REG_UNKNOWN_55 = 0x55
const val RF6052_REG_PAD_TXG = 0x56
const val RF6052_REG_TXMOD = 0x58
const val RF6052_REG_RXG_MIX_SWBW = 0x87
const val RF6052_REG_S0S1 = 0xb0
const val RF6052_REG_GAIN_CCA = 0xdf
const val RF6052_REG_UNKNOWN_ED = 0xed
const val RF6052_REG_WE_LUT = 0xef
const val RF6052_REG_GAIN_CTRL = 0xf5