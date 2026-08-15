# wifimon

**Goal**: Sniffing WiFi packets using DWA-131E1 in Monitor Mode (2.4GHz band) on Android (non-rooted) device

## Research

[USB Host Overview](https://developer.android.com/develop/connectivity/usb/host)

![Diagram showing the difference between host and accessory modes](https://developer.android.com/static/images/usb-host-accessory.png)

[android.hardware.usb Reference](https://developer.android.com/reference/kotlin/android/hardware/usb/package-summary)

```
~$ lsusb

Bus 001 Device 023: ID 2001:3319 D-Link Corp. DWA-131 Wireless N Nano Adapter (Rev. E1) [Realtek RTL8192EU]

~$ sudo lsusb -v -d 2001:3319

Bus 001 Device 024: ID 2001:3319 D-Link Corp. DWA-131 Wireless N Nano Adapter (Rev. E1) [Realtek RTL8192EU]
Device Descriptor:
  bLength                18
  bDescriptorType         1
  bcdUSB               2.10
  bDeviceClass            0 [unknown]
  bDeviceSubClass         0 [unknown]
  bDeviceProtocol         0 
  bMaxPacketSize0        64
  idVendor           0x2001 D-Link Corp.
  idProduct          0x3319 DWA-131 Wireless N Nano Adapter (Rev. E1) [Realtek RTL8192EU]
  bcdDevice            2.00
  iManufacturer           1 Realtek
  iProduct                2 802.11n WLAN Adapter
  iSerial                 3 
  bNumConfigurations      1
  Configuration Descriptor:
    bLength                 9
    bDescriptorType         2
    wTotalLength       0x0035
    bNumInterfaces          1
    bConfigurationValue     1
    iConfiguration          0 
    bmAttributes         0xe0
      Self Powered
      Remote Wakeup
    MaxPower              500mA
    Interface Descriptor:
      bLength                 9
      bDescriptorType         4
      bInterfaceNumber        0
      bAlternateSetting       0
      bNumEndpoints           5
      bInterfaceClass       255 Vendor Specific Class
      bInterfaceSubClass    255 Vendor Specific Subclass
      bInterfaceProtocol    255 Vendor Specific Protocol
      iInterface              2 802.11n WLAN Adapter
      Endpoint Descriptor:
        bLength                 7
        bDescriptorType         5
        bEndpointAddress     0x84  EP 4 IN
        bmAttributes            2
          Transfer Type            Bulk
          Synch Type               None
          Usage Type               Data
        wMaxPacketSize     0x0200  1x 512 bytes
        bInterval               0
      Endpoint Descriptor:
        bLength                 7
        bDescriptorType         5
        bEndpointAddress     0x05  EP 5 OUT
        bmAttributes            2
          Transfer Type            Bulk
          Synch Type               None
          Usage Type               Data
        wMaxPacketSize     0x0200  1x 512 bytes
        bInterval               0
      Endpoint Descriptor:
        bLength                 7
        bDescriptorType         5
        bEndpointAddress     0x06  EP 6 OUT
        bmAttributes            2
          Transfer Type            Bulk
          Synch Type               None
          Usage Type               Data
        wMaxPacketSize     0x0200  1x 512 bytes
        bInterval               0
      Endpoint Descriptor:
        bLength                 7
        bDescriptorType         5
        bEndpointAddress     0x87  EP 7 IN
        bmAttributes            3
          Transfer Type            Interrupt
          Synch Type               None
          Usage Type               Data
        wMaxPacketSize     0x0040  1x 64 bytes
        bInterval               3
      Endpoint Descriptor:
        bLength                 7
        bDescriptorType         5
        bEndpointAddress     0x08  EP 8 OUT
        bmAttributes            2
          Transfer Type            Bulk
          Synch Type               None
          Usage Type               Data
        wMaxPacketSize     0x0200  1x 512 bytes
        bInterval               0
Binary Object Store Descriptor:
  bLength                 5
  bDescriptorType        15
  wTotalLength       0x000c
  bNumDeviceCaps          1
  USB 2.0 Extension Device Capability:
    bLength                 7
    bDescriptorType        16
    bDevCapabilityType      2
    bmAttributes   0x00000002
      HIRD Link Power Management (LPM) Supported
Device Status:     0x0001
  Self Powered
```

[GitHub brycethomas/liber80211](https://github.com/brycethomas/liber80211/tree/master/src/com/brycestrosoft/liber80211)

[Linux Kernel Driver rtl8xxxu](https://github.com/torvalds/linux/tree/a635d6748234582ea287c5ffeae28b9b23f91c7e/drivers/net/wireless/realtek/rtl8xxxu)

mac80211 & cfg80211

```
UsbDevice [
    mName=/dev/bus/usb/002/002,
    mVendorId=8193,
    mProductId=13081,
    mClass=0,
    mSubclass=0,
    mProtocol=0,
    mManufacturerName=Realtek,
    mProductName=Wireless N Nano USB Adapter,
    mVersion=2.00,
    mSerialNumberReader=android.hardware.usb.IUsbSerialReader$Stub$Proxy@33fc981,
    mHasAudioPlayback=false,
    mHasAudioCapture=false,
    mHasMidi=false,
    mHasVideoCapture=false,
    mHasVideoPlayback=false,
    mConfigurations=[
        UsbConfiguration[
            mId=1,
            mName=null,
            mAttributes=224,
            mMaxPower=250,
            mInterfaces=[
                UsbInterface[
                    mId=0,
                    mAlternateSetting=0,
                    mName=Wireless N Nano USB Adapter,
                    mClass=255,
                    mSubclass=255,
                    mProtocol=255,
                    mEndpoints=[
                        UsbEndpoint[
                            mAddress=132,
                            mAttributes=2,
                            mMaxPacketSize=512,
                            mInterval=0
                        ],
                        UsbEndpoint[
                            mAddress=5,
                            mAttributes=2,
                            mMaxPacketSize=512,
                            mInterval=0
                        ],
                        UsbEndpoint[
                            mAddress=6,
                            mAttributes=2,
                            mMaxPacketSize=512,
                            mInterval=0
                        ],
                        UsbEndpoint[
                            mAddress=135,
                            mAttributes=3,
                            mMaxPacketSize=64,
                            mInterval=3
                        ],
                        UsbEndpoint[
                            mAddress=8,
                            mAttributes=2,
                            mMaxPacketSize=512,
                            mInterval=0
                        ]
                    ]
                ]
            ]
        ]
    ]
]
```

- https://git.kernel.org/pub/scm/linux/kernel/git/firmware/linux-firmware.git/tree/rtlwifi/rtl8192eu_wowlan.bin

- https://git.kernel.org/pub/scm/linux/kernel/git/firmware/linux-firmware.git/tree/rtlwifi/rtl8192eu_ap_wowlan.bin

- https://git.kernel.org/pub/scm/linux/kernel/git/firmware/linux-firmware.git/tree/rtlwifi/rtl8192eu_nic.bin


All this really makes me appreciate consistent scheme and using prefix as a way to basically specify a class. Using structs with same prefix as properties along with the function pointers being used for polymorphism. It is very interesting.

Snake case to camel case conversion using regex:

- Find: ([a-z0-9]+)_([a-z0-9])
- Replace: $1\U$2

Passing `this` aka activity instance to static objects causes memory leaks.

I can have a private setter for a variable, hence allowing only reading it.

I can use an list of enums holding different config configuration values and then at every log check the given flag to be one of the ones defined in list with 'in'. Or, I can just use a bitmask, which is what linux driver does. Using the companion object and then giving access to the debug values by removing protected is fine for now. I can move all that to it's own object `Rtl8xxxuConstants`  data object.

u32_get_bits from type##_get_bits in linux/bitfield.h:

```
(val32 and GPIO_RF_RL_ID) shr 28 <- which is the lowest pos of 1 in binary representation
```

fallthrough macro

union of raw array and then structs: gives raw data meaning by treating it like struct

The functions which exist in core.c but not in rtl8xxxu.h are marked private in Rtl8xxxuDriver abstract class.

Efuse() and FirmwareHeader() are two classes supposed to be solutions to problem of mapping an area of memory onto a struct. Better pattern can be there for such a thing where I wouldn't have to use !! whenever I am to reference something from them. A 0xffff mask is and-ed with the values after doing toInt() to get the unsigned value.

```
echo "obase=2; ibase=16; F0000000" | bc
```

I can use multiple return statements or i can have a variable ret and use goto.

`FIELD_PREP(mask, val)` is equivalent to: `(val << shift) & mask`

I need to understand coroutines

I need to understand how rf calibration is working

Using stack trace to understand which higher level function failed as a consequence of lower level function instead of passing errors via return statement as in C.

https://datatracker.ietf.org/doc/id/draft-gharris-opsawg-pcap-00.html <- has the pcap file and packet headers

https://egeeks.github.io/kernal/80211/index.html

```
struct rtl8xxxu_rxdesc24 - little endian -

                         1                   2                   3
     0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
  0 |           pktlen          | | |       |     | |   | | | | | | |
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
  1 |    macid    | |  tid  | | | | | a1fit | | | | | | | | |   | | |
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
  2 |          seq          | frag  | | | |           |       | |   |
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
  3 |    rxmcs    |     | | |   |   |usb_agg_pktnum |         | | | |
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
  4 | | | | |   |                                                   |
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
  5 |                            tsfl                               |
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
    /                                                               /
  6 /                         802.11 Data                           /
    /                                                               /
    +-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+

max pktlen = 16,383 bytes

sizeof(struct rtl8xxxu_rxdesc24) + (rxdesc->drvinfo_sz * 8)
```

so if i have messed up phy iq calibration, then i can receive beacon frames but not data frames? - yes

https://deepwiki.com/Mange/rtl8192eu-linux-driver

## Note

This is a WIP project, not meant to be opensource (yet). I am putting my code files here just for my own backup purposes.
