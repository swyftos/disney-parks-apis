# Full export of the WDW APK 8.26.1

The base APK `com.disney.wdw.android` (SHA-256 `cefdc75dbdd5c1dd4efa27de1b905af510af61f6371dee2bc757e4de848c928b`) was exported with JADX 1.5.6. The machine has about 8 GB of RAM: loading the whole APK failed for lack of memory. The 37 DEX files were therefore decompiled one by one into `src/main/java/`, with `--no-res --show-bad-code`, then merged under the same package tree.

| Folder | Contents |
| --- | --- |
| [`src/main/java/`](src/main/java/) | Java classes reconstructed from the 37 DEX files of the base APK. Obfuscated names and any JADX errors are kept. |
| [`src/main/dex/`](src/main/dex/) | 37 original DEX files (190,827,744 bytes) to recover the bytecode when JADX does not reconstruct a method correctly. |
| [`src/main/resources/raw_apk/`](src/main/resources/raw_apk/) | 6,914 non-DEX files extracted from the three APKs of the XAPK and its external metadata, with a separate directory per split: assets, Android resources, `META-INF` signatures, manifests, native libraries and configuration files. Compiled XML sometimes stays binary. |
| [`jadx-logs/`](jadx-logs/) | A log per DEX; warnings and non-fatal errors are recorded, without claiming that all of the Java is compilable. |

The resource extraction is reproducible with [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py). This export is a reconstruction and an inventory of the APK's files, not the original source project.
