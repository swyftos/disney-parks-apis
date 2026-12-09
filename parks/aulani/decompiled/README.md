# Decompiled sources — Aulani 2.4.0

This folder contains the native Java interfaces extracted from the base APK `com.disney.myaulanimobile_goo.apk` (SHA-256 `360788c53933df17dcb3b5dfbc03260c0327618400b0dce84c7f193f533e6689`) with JADX 1.5.6. Each file keeps its package name and the JADX comment that indicates its source DEX (`classes4.dex`). The three OneID interfaces are reconstructed sources, distinct from the Flutter business code.

| Source | Purpose |
| --- | --- |
| [`GCService.java`](java/com/disney/id/android/services/GCService.java) | OneID JGC v8 routes. |
| [`OrchestrationService.java`](java/com/disney/id/android/network/OrchestrationService.java) | OneID orchestration routes. |
| [`MigrationService.java`](java/com/disney/id/android/network/MigrationService.java) | Legacy-token-to-OneID exchange. |
| [`flutter_aot_routes.txt`](flutter_aot_routes.txt) | 73 `/api/v1/...` strings found in `libapp.so`, with their hexadecimal offset. |

The app's Dart code is AOT-compiled into the ARM64 split `config.arm64_v8a.apk` (SHA-256 `c5b940dbb3630c86a5ddb48b91b0d7e888451461e20d2f5a69aac69f6ab510a5`). REA `inspect-dart-aot` identifies the snapshot (`78da37fed6bf1489361a312568249f3f`, evidence `ev_e9e1de0ac318c88d916f349f80014f5fac371fff952ae5a521f45196f6251459`) but does not reconstruct reliable Dart files. The catalog is therefore presented as **binary strings**, with no HTTP method or request body inferred. The only confirmed network responses are those of the [API specification](../AULANI_API_SPEC.md).

The files are for study and may contain decompilation artifacts, obfuscated names and references to missing classes. They do not form a compilable Android project.
