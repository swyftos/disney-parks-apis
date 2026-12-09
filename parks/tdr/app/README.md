# Export of the Tokyo Disney Resort app 3.12.3

This tree follows the `app/src/main/` layout of the DLP reference repository. The base APK `jp.tokyodisneyresort.portalapp` (SHA-256 `9388a3d779f1f76419c767a24248028b31bdb337c7b0e4119d379bf8aaf0914b`) comes from the local XAPK `Tokyo_Disney_Resort_3.12.3.xapk`.

**In git**: `src/main/java/` (13,910 files) and `src/main/resources/raw_apk/` (2,563 files, without the 19 `resources.arsc` files or `app-metadata.properties`), with this README, `run_export.ps1` and `jadx-logs/`. As with the other parks, the DEX files stay local; they can be regenerated from the XAPK. As in the other parks, the `resources.arsc` files are not published: the one in the base APK contains two Google API keys. No other secret pattern was found in the versioned files.

- `src/main/java/`: decompilation of the **3 DEX files** (13,910 `.java` files) with JADX 1.5.6 on JDK 21, DEX by DEX (`-Xmx1500m`, `--no-res --threads-count 1 --show-bad-code`) because of available memory. `--show-bad-code` keeps the partial results when JADX hits an error.
- `src/main/dex/`: the 3 original DEX files of the base APK (`classes.dex`, `classes2.dex`, `classes3.dex`), to reproduce and audit the classes JADX does not render correctly.
- `src/main/resources/raw_apk/`: 2,583 non-DEX files from the **20 APKs** of the XAPK, separated by split, plus the XAPK's external metadata. This includes assets, Android resources, `META-INF` signatures, manifests and native libraries. Extraction uses [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/`: one log per DEX and `status.tsv` with the return codes. The 3 DEX files exit with code `3` (partial errors, code kept): `classes.dex` 361 errors, `classes2.dex` 4, `classes3.dex` 1,776. These errors do not mean a DEX was skipped; check the logs and the file count.

The compiled Android XML in `raw_apk` is kept in its original form and may need a decoder. The Java files are reconstructions, not the original source code nor a compilable Android project.
