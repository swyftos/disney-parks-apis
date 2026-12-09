# Full export of the HKDL app 8.26

This tree follows the DLP export layout: `src/main/java/` contains the Java classes reconstructed by JADX 1.5.6. `src/main/dex/` keeps the **18 original DEX files** of the base APK for the classes JADX cannot reconstruct. `src/main/resources/raw_apk/` keeps the non-DEX files of the **three APKs** of the XAPK: assets, Android resources, manifests, native libraries and the XAPK's `manifest.json`.

Source: `com.disney.hongkongdisneyland_goo` 8.26 (`82603`), base APK SHA-256 `d0c958f8f45bc13c3d5999aad49dfe1adff489739bdc1634648ca3d186f86621`. The resource extraction is reproducible with [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py) from the repository root. Compiled Android resources are kept in their original binary form.

The whole APK exceeded available memory when JADX loaded it. [`run_export.ps1`](run_export.ps1) therefore decompiles each DEX separately into `src/main/java/` with `--no-res --show-bad-code`. The `jadx-logs/classes*.log` and `*.exit.txt` files record the errors and allow a resume without reprocessing the completed DEX files. An exit code of `3` means JADX produced sources with decompilation errors; the original DEX files are included to check the affected classes. The reconstructed sources do not form a compilable Android project.

The classes related to the HKDL APIs are also pointed to from the [specification](../HKDL_API_SPEC.md) and the [index of targeted excerpts](../decompiled/README.md).
