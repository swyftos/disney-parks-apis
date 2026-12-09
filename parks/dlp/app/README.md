# Export of the Disneyland Paris app 7.17.2

This tree follows the `app/src/main/` layout of the other parks. The base APK `fr.disneylandparis.android` 7.17.2 (`versionCode 1017172292`, SHA-256 `083d96f1a9e6ece2b816f6573c33a49e5aa479b699fc9317d715510d6481cd78`) comes from the local XAPK `Disneyland®+Paris_7.17.2.xapk`.

- `src/main/java/`: decompilation of the **6 DEX files** (29,783 `.java` files) with JADX 1.5.6 on JDK 21, DEX by DEX (`-Xmx1500m`, `--no-res --threads-count 1 --show-bad-code`). The app is React Native/Expo: the Java holds the Android shell, the native modules (`com.dlp`, OneID, Allegion, Airship, AppDynamics, Contentsquare…) and the React Native libraries.
- `src/main/resources/raw_apk/`: 14,841 non-DEX files from the 20 APKs of the XAPK (without `app-metadata.properties`), separated by split, plus `manifest.json`. Extraction: [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/`: one log per DEX and `status.tsv`. The 6 DEX files exit with code `3` (partial errors, code kept): 22 31 12 7 40 72 errors depending on the DEX.

**Not published**: the DEX files (regenerable from the XAPK in Releases), the `resources.arsc` files (third-party keys) and **`assets/index.android.bundle`**, the Hermes bundle (≈37.5 MB) which contains all of the JavaScript logic but also the embedded API keys. It stays in the local export; [`DLP_APP_INTERNALS.md`](../DLP_APP_INTERNALS.md) documents what was extracted from it.

**Secrets**: the 17 JWTs and 4 test constants of the Allegion SDK (`com/allegion/accesssdk/BuildConfig.java`, `com/allegion/accesshub/BuildConfig.java`) are replaced by `REDACTED_ALLEGION_JWT` and `REDACTED_ALLEGION_VALUE`. A search for the other known patterns found nothing in the versioned files.

The Java files are reconstructions, not the original source code nor a compilable Android project.
