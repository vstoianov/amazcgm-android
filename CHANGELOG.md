# Changelog

All notable changes to the AmazCGM phone app (called Libre2 Key up to 1.9) are listed here. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/). Versions match `versionName` in `app/build.gradle.kts` and the `v<version>` git tags.

## [Unreleased]

## [1.12] - 2026-12-13

Verified with AmazCGM 1.9.4 on the watch, with a Libre 2+ (EU) and a Dexcom ONE+ sensor, including on the Amazfit Active 3 Premium.

### Added
- Logcat line `carousel cycle ok=N fail=M` (tag `ScanBlePeripheral`) after each round of the advert carousel, to check that Android accepted every piece.

### Fixed
- A new scan replaces the previous one in the Bluetooth advert instead of restarting it. A restart could leave the previous scan on air next to the new one, and the watch then reported **Up to date** and kept the old unlock data. Any leftover advert is now switched off as soon as it appears.

### Changed
- **Sync from phone** no longer needs the watch to connect to the phone. The phone's Bluetooth advert now cycles the scan in small pieces (a Dexcom code takes about 1 second, a Libre scan about 5), and the watch reads them while it searches. This needs AmazCGM 1.9.4 or later on the watch. On the Amazfit Active 3 Premium the watch connected to the phone but the transfer never started, so Sync always failed. Watches that report the phone's advert only once per search and miss pieces connect to the phone after 3 seconds and use the connection-based transfer, which also stays for older watch versions.
- The scan response carries carousel frames (`AZ`, version `0x02`, CRC32, `[seq][total][payload]`) instead of the `AMZCGM` marker. The CRC is still in the service data.

## [1.11] - 2026-12-08

### Added
- Dexcom: **Watch connection** choice, Coexistence (default) or Primary, sent as `mode` in the JSON. Coexistence lets the watch pair next to the Dexcom app; Primary replaces it. Changing it updates the saved JSON at once; then Sync the watch.

### Changed
- Dexcom ONE+ is marked supported. The watch pairs from the 4-digit code. `serial` stays optional and is how the watch tells sensors apart when several are advertising.
- Dexcom ONE+ and G7 are one entry, **Dexcom G7 / ONE+**, sent as `sensorType` `769`. They share the hardware platform, pairing code and Bluetooth protocol. A saved G7 selection or payload (`770`) is read as the merged entry. Verified with ONE+.
- **Send to watch** uses direct Bluetooth only: tap **Make visible to watch**, then **Sync from phone** on the watch.

### Removed
- **Share JSON** and **Copy JSON** buttons, and the Zepp **Paste JSON** steps.

## [1.10] - 2026-11-10

### Added
- Sensor type picker. Libre 2 / 2+ (EU) is the default and the only type AmazCGM uses today.
- Libre 2 / 2+ (US) and Libre 3 / 3+ can be selected for NFC scans.
- Sibionics SG1 / SG3 and Dexcom ONE+ / G7 can be set up by typing their code, without NFC.
- `schema` and `sensorType` fields in the JSON. See `docs/sensor-types.md` for the type codes.
- Release APKs on GitHub, signed with a dedicated release key.

### Changed
- Renamed from Libre2 Key to AmazCGM. The application ID is now `com.vstoianov.amazcgm`.
- A scan is refused, before anything is written to the sensor, when the sensor does not match the selected type.

### Upgrade note
- AmazCGM installs as a new app next to Libre2 Key. Uninstall Libre2 Key and scan the sensor again with AmazCGM. Stored unlock codes are not carried over.

## [1.9] - 2026-11-06

### Added
- Direct Bluetooth transfer to AmazCGM: the watch pulls the scan with **Sync from phone**, without Zepp.

## [1.4] - 2026-11-05

### Added
- First public version: NFC scan of FreeStyle Libre 2 / 2+ (EU), BLE streaming enable, unlock data and factory calibration exported as JSON for AmazCGM.

[Unreleased]: https://github.com/vstoianov/amazcgm-android/compare/v1.12...HEAD
[1.12]: https://github.com/vstoianov/amazcgm-android/releases/tag/v1.12
[1.11]: https://github.com/vstoianov/amazcgm-android/releases/tag/v1.11
[1.10]: https://github.com/vstoianov/amazcgm-android/releases/tag/v1.10
[1.9]: https://github.com/vstoianov/amazcgm-android/commit/79baf7f
[1.4]: https://github.com/vstoianov/amazcgm-android/commit/c3bb3d7
