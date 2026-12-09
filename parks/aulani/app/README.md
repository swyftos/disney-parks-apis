# Full export of the Aulani APK 2.4.0

`src/main/java/` contains the JADX 1.5.6 decompilation of all the DEX files of the base APK `com.disney.myaulanimobile_goo.apk` (SHA-256 `360788c53933df17dcb3b5dfbc03260c0327618400b0dce84c7f193f533e6689`). The files carry the reconstructed class names and may keep decompilation errors; they do not form a compilable project.

`src/main/resources/raw_apk/` contains the non-DEX files of **all four APKs** of the XAPK, each in its own folder: the base APK, `config.hdpi.apk`, `config.arm64_v8a.apk` and `config.en.apk`. The XAPK's external manifest is under `xapk/`. This includes assets, Android resources, binary manifests and native libraries. The reproducible extraction uses [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py). The resources are kept in their original form; compiled Android XML may need a decoder.

`src/main/dex/` also keeps the eight original DEX files of the base APK. They allow checking the cases where JADX emits an error or reconstructs a class imperfectly.

The Flutter business code is compiled into `config.arm64_v8a/lib/arm64-v8a/libapp.so` under `raw_apk/`. It is present as the original binary, but JADX cannot recreate its Dart source files. The routes extracted from this binary are indexed in [`decompiled/flutter_aot_routes.txt`](../decompiled/flutter_aot_routes.txt).

The Java export was run DEX by DEX with `--no-res --show-bad-code` because of available memory (8 GB). The standard pass on `classes.dex` slowed heavily at 99%; its log is kept under `classes.normal-attempt.jadx.log` and that DEX is retried with `-m simple`. The `classes*.jadx.log` logs record any limitations. [`run_export.ps1`](run_export.ps1) retries only the DEX files whose log does not indicate a complete finish, from the repository copies.
