# Privacy QR and Barcode Scanner

![License: GPL-3.0](https://img.shields.io/badge/License-GPL%203.0-blue.svg)


![Version](https://img.shields.io/badge/Version-2.5-teal.svg)

![Android](https://img.shields.io/badge/Android-5.0%2B-green.svg)

A fast, lightweight, and fully offline QR code and barcode scanner for Android. No internet permission. No tracking. No ads.

---
## Latest Version: 2.5

### Changelog

**Version 2.5**
- Micro QR codes can now be scanned with the camera, from the gallery or Share, and in batch scan
- Micro QR is read by the open-source zxing-cpp library, only when no other code is found. Still fully offline
- Thanks to [joakimjanstad](https://github.com/joakimjanstad) for this contribution

**Version 2.4**
- Batch scan: tap the list button at the top of the scan screen and every code you point at is added to a list. Identical codes are counted once per sighting instead of once per camera frame
- View the list, long-press a row to remove it, copy it for pasting into a spreadsheet, or save/share it as an Excel file (.xlsx) or CSV
- The Excel file keeps long barcode numbers and leading zeros intact; CSV and pasted text are protected against spreadsheet formula injection
- Pictures from the gallery or Share are added to the list too while batch scan is on
- Ukrainian is now also listed in Android's per-app language settings (Android 13+)

**Version 2.3**
Added Ukrainian Language Thanks to [ShulhaCorporation](https://github.com/ShulhaCorporation)

**Version 2.2**
- Scan from Share: pick "Privacy QR" in the Share sheet of the gallery or any app to scan a shared picture without opening the picker. Only content:// pictures are accepted
- The camera now starts right after you grant the permission for the first time (it used to stay blank until you switched tabs)
- Albanian (Shqip) translation and a new Settings tab with an in-app language choice (system default, English or Albanian)
- Smart actions by result type: Wi-Fi codes copy the password (marked sensitive) and open Wi-Fi settings; contact (vCard/MECARD) and calendar event codes now pre-fill the new contact/event; SMS and email codes (including SMSTO and MATMSG) pre-fill the message
- Offline link safety warnings: shortened links, raw IP addresses, look-alike/punycode domains, "@" tricks and plain http:// are flagged before opening
- Generator: besides QR, create Code 128, Code 39, EAN-13, EAN-8, UPC-A, UPC-E, ITF, Codabar, PDF417, Aztec and Data Matrix, with per-format input checks
- Save generated codes as lossless PNG (system file picker, no storage permission) and share them as PNG without adding anything to the gallery
- Wi-Fi QR codes now use the standard "nopass" type and escape special characters in the name/password
- Fixed plain text containing a dot or an "@" being mistaken for a link or email
- Actions no longer crash when no app can handle them

**Version 2.1**
- Fixed the app icon not showing on Android versions older than 8.0 (a default placeholder icon was used there instead of the real one)
- Release builds are now fully reproducible: disabled incremental Java compilation and added a releaseApk Gradle task that always does a clean build

**Version 2.0**
- Fixed dense/high-version QR codes failing to scan (higher camera analysis resolution + a row-stride bug that could skew the image on some devices)
- Gallery scanning now decodes images at full resolution instead of relying on the old, inconsistent system decoder
- Fixed Copy/Share/Open/Scan Again buttons wrapping onto multiple lines
- Scan history entries now have a unique ID, so two scans of the same code in the same minute are no longer indistinguishable
- Thanks to [fucaijin](https://github.com/fucaijin) for finding these issues

**Version 1.9**
- Fixed typed text not appearing in text fields until the keyboard was closed
- Fixed flashlight/gallery buttons, "Scan History" title and "Clear" button being hidden behind the status bar
- Fixed Copy/Share/Scan Again buttons being partly hidden behind the bottom navigation bar
- General edge-to-edge display fixes

**Version 1.8**
- Privacy: disabled dependency metadata in the release build

**Version 1.7**
- Added flashlight support
- Added tap to focus
- Added pinch to zoom

**Version 1.6**
- Added scan from gallery feature

**Version 1.5**
Major update - Full Offline QR Toolkit!

New features:

QR Code Generator (Text, URL, WiFi, Phone, Email, SMS)
Scan History with Copy, Share and Open options
Bottom navigation for easy access to all features
Renamed to Privacy QR and Barcode Scanner
Improved barcode scanning with multi-format support
All features work 100% offline - no internet permission

**Version 1.3**
-Security Update
- New signing key (previous key was exposed in build config)
- Signing credentials moved to local keystore.properties (not tracked by git)
- Quick Settings Tile improvements
- 
**Version 1.2**
- Added Quick Settings Tile for instant access from notification shade
- Bug fixes and improvements
- 
**Version 1.1**
- Animated scan line
- Smart QR detection (URL, Email, SMS, Phone, WiFi, Location)
- Replaced ML Kit with ZXing (fully open source, no tracking)
- Bug fixes and improvements
- 
## Features

- Scan QR codes, Micro QR codes and barcodes instantly using your camera
- Scan from the gallery or the Share sheet
- Batch scan with export to Excel (.xlsx) or CSV
- Generate QR codes and barcodes, save or share them as PNG
- Scan history and offline link safety warnings
- English, Albanian and Ukrainian
- Fully offline — no internet connection required
- No tracking, no analytics, no ads
- Copy, share, or open scanned results directly
- Open URLs in browser or compatible apps
- Vibration feedback on successful scan
- Clean Material Design UI with dark background
- Supports all major barcode formats (QR, EAN, UPC, Code 128, and more)

---

## Privacy

This app requests only these permissions:

- `CAMERA` — required to scan QR codes
- `VIBRATE` — vibration feedback on a successful scan

No network permission is requested. No data leaves your device. No third-party SDKs with telemetry are active.

---

## Download

- [GitHub Releases](https://github.com/Laert-Android/Privacy-QR-Scanner/releases)
- [SourceForge](https://sourceforge.net/projects/privacy-qr-scanner)
-  [XdaForums](https://xdaforums.com/t/privacy-qr-scanner-free-open-source-fast-lightweight-and-fully-offline-qr-code-barcode-scanner-for-android-no-tracking-no-ads.4792635)
  - [Appteka](https://appteka.store/app/b2er343568)
  - [F-droid](https://f-droid.org/sq/packages/com.laert.qrscanner)
  - [OpenApk](https://www.openapk.net/privacy-qr-and-barcode-scanner/com.laert.qrscanner/)

---

## Build

This app is built with Android Studio using Java and Gradle.

**Requirements:**
- Android Studio Hedgehog or newer
- JDK 17 (the version used for release and F-Droid builds)
- Android SDK 21+

**Clone and build:**

```bash
git clone https://github.com/Laert-Android/Privacy-QR-And-Barcode-Scanner.git
cd Privacy-QR-And-Barcode-Scanner
./gradlew assembleRelease
```

---

## Tech Stack

| Component | Library |
|---|---|
| Camera | CameraX 1.3.4 |
| Barcode scanning | ZXing (zxing-android-embedded 4.3.0 / core 3.5.3) |
| Micro QR scanning | zxing-cpp 3.0.2 |
| UI | Material Components |
| Language | Java |
| Min SDK | Android 5.0 (API 21) |
| Target SDK | Android 15 (API 35) |

---

## License

This project is licensed under the GNU General Public License v3.0 — see the [LICENSE](LICENSE) file for details.

---

## Author

Made by [Laert](https://github.com/Laert-Android)