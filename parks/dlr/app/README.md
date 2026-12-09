# Export of the Disneyland Resort app 8.26.1

This tree follows the `app/src/main/` layout of the DLP reference repository. The base APK `com.disney.wdpro.dlr` (SHA-256 `43c54dfec506a9c3be564a67524df431709f50b70bb249e4223eb20f223a6a2b`) comes from the local XAPK `Disneyland®_8.26.1_APKPure.xapk`.

- `src/main/java/`: decompilation of **all 35 DEX files** with JADX 1.5.6, DEX by DEX because of available memory. `--show-bad-code` keeps the partial results when JADX hits an error.
- `src/main/dex/`: the 35 original DEX files of the base APK, to reproduce and audit the classes JADX does not render correctly.
- `src/main/resources/raw_apk/`: 6,538 non-DEX files from **all three APKs** of the XAPK, separated by split, plus the XAPK's external metadata. This includes assets, Android resources, `META-INF` signatures, manifests and native libraries. Extraction uses [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/`: one log per DEX and `status.tsv` with the return codes. Decompilation errors do not mean a DEX was skipped; check the logs and the file count.

The compiled Android XML in `raw_apk` is kept in its original form and may need a decoder. The Java files are reconstructions, not the original source code nor a compilable Android project.
