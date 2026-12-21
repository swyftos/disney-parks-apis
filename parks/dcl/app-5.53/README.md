# Export of the Disney Cruise Line Navigator app 5.53.0

This tree follows the `app/src/main/` layout of the other parks. The base APK `com.disney.cruise.sept_goo` 5.53.0 (`versionCode 143000`, `minSdkVersion 34` / Android 14, `targetSdkVersion 36`, SHA-256 `e66d114513a6d4cb6f6dc3c91cca5c0f87baa75e5940d5580edd231ecb9830cf`) comes from the local XAPK `Disney+Cruise+Line+Navigator_5.53.0.xapk` (APKPure).

- `src/main/java/`: decompilation of the **7 DEX files** (28,643 `.java`) with JADX 1.5.6 on JDK 21, DEX by DEX (`-Xmx1400m`, `--no-res --threads-count 1 --show-bad-code`). Multi-runtime app: native Kotlin shell (`com.disney.cruise`, `com.go.disney`, `com.disney.wdpro`), Flutter (`dcl_commons`) and Unity ("Quest Engine").
- `src/main/resources/raw_apk/`: 4,912 non-DEX files from the 4 APKs of the XAPK (`base` + `config.arm64_v8a` + `config.en` + `config.xxhdpi`), separated by split, plus `manifest.json`. Extraction: [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/`: one log per DEX and `status.tsv`. The 7 DEX files exit with code `3` (partial errors, decompiled code kept).

**Not published**: the DEX files (regenerable from the XAPK in Releases), the `resources.arsc` files (third-party keys) and the native `.so` libraries under `config.arm64_v8a/lib/` (platform binaries, up to ~200 MB — e.g. Unity `libil2cpp.so`), excluded as in the other parks.

**What changed vs 5.51.0** — see [`../diffs/5.51.0_to_5.53.0.md`](../diffs/5.51.0_to_5.53.0.md) (the intervening 5.52.0 was an Android-14-only bump, no routes/hosts changed): **PhotoPass downloads** added (`PhotoPassDownloadsHostActivity`, host `photos.disneycruise.com`), a new onboard **ship DPI** host (`ship.dpi.dcl.wdpr.disney.com`), OneID login hosts now cited directly, and OneTrust consent data bundled (`ot_*.json`).

The Java files are reconstructions, not the original source code nor a compilable Android project. No DCL endpoint was called — the analysis remains **static** (see `../DCL_API_SPEC.md`).
