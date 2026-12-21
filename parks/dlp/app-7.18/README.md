# Export of the Disneyland Paris app 7.18

This tree follows the `app/src/main/` layout of the other parks. The base APK `fr.disneylandparis.android` 7.18 (`versionCode 1017180298`, SHA-256 `2291453994cc0ee9c3ee7dd3180cd8bc80395b10fd437a060249fb4bf533f7d2`) comes from the local XAPK `Disneyland®+Paris_7.18.xapk`.

- `src/main/java/`: decompilation of the **7 DEX files** with JADX 1.5.6 on JDK 21, DEX by DEX (`-Xmx1400m`, `--no-res --threads-count 1 --show-bad-code`). The app is React Native/Expo: the Java holds the Android shell, the native modules (`com.dlp`, OneID, Allegion, Airship, Amplitude, Segment, Contentsquare…) and the React Native libraries.
- `src/main/resources/raw_apk/`: non-DEX files from the 4 APKs of the XAPK (base + `config.arm64_v8a` + `config.en` + `config.mdpi`), separated by split, plus `manifest.json`. Extraction: [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py). This XAPK (APKPure) ships only the device-matched splits, not the full 20-split set of the 7.17.2 archive.
- `jadx-logs/`: one log per DEX and `status.tsv`. The 7 DEX files exit with code `3` (partial errors, decompiled code kept).

**Not published**: the DEX files (regenerable from the XAPK in Releases), the `resources.arsc` files (third-party keys) and **`assets/index.android.bundle`**, the Hermes bundle (≈ JS logic + embedded API keys). They stay in the local export; [`../DLP_APP_INTERNALS.md`](../DLP_APP_INTERNALS.md) documents what was extracted from the bundle.

**Secrets**: the Allegion SDK JWTs (`com/allegion/**/BuildConfig.java`) are replaced by `REDACTED_ALLEGION_JWT`, and `DEVICE_SIGNATURE` / `PINSET` by `REDACTED_ALLEGION_VALUE` (same policy as the 7.17.2 export). These are the SDK's baked-in QA/test constants, not guest or Disney credentials.

**What changed vs 7.17.2** — see [`../diffs/7.17.2_to_7.18.md`](../diffs/7.17.2_to_7.18.md): the hotel-room **Mobile Access** path moved from **NFC → BLE** (NFC permissions and the `AlAPDUService` HCE service removed; Allegion BLE `accesssdk`/`accesshub` expanded, new route `POST app/api/AccessRights/{accessRightId}/SaveLinkData`); **Amplitude + Segment** analytics added.

The Java files are reconstructions, not the original source code nor a compilable Android project.
