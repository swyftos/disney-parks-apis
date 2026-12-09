# WDW decompiled sources

Java excerpts from the `com.disney.wdw.android` 8.26.1 base APK, SHA-256 `cefdc75dbdd5c1dd4efa27de1b905af510af61f6371dee2bc757e4de848c928b`. They were produced with JADX 1.5.6 from the APK's DEX files. Obfuscated class names and Kotlin metadata are kept. These files are not the original source code and do not form a compilable Android project.

| File | DEX | Use in the spec |
| --- | --- | --- |
| [`en/a.java`](en/a.java) | `classes35.dex` | `decryptAssetFile`, AES/GCM, key and nonce derivation. |
| [`com/disney/wdpro/android/mdx/application/settings/e.java`](com/disney/wdpro/android/mdx/application/settings/e.java) | `classes32.dex` | Environment model, including `orionTipBoardVasBaseUrl`. |
| [`com/disney/wdpro/ma/orion/services/tipboard/environment/OrionTipBoardEnvironmentKt.java`](com/disney/wdpro/ma/orion/services/tipboard/environment/OrionTipBoardEnvironmentKt.java) | `classes12.dex` | Passes the Tip Board base URL to the client. |
| [`com/disney/wdpro/ma/orion/services/tipboard/client/availability/`](com/disney/wdpro/ma/orion/services/tipboard/client/availability/) | `classes12.dex` | GET controllers for parks, experiences and dining. |

Selection focused on the evidence in [WDW_API_SPEC.md](../WDW_API_SPEC.md). The full APK is much larger and includes third-party libraries; this selection does not claim to cover all of its classes. No decrypted environment JSON or secret value is included.
