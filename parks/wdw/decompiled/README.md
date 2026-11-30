# Sources décompilées WDW

Extraits Java de l'APK de base `com.disney.wdw.android` 8.26.1, SHA-256 `cefdc75dbdd5c1dd4efa27de1b905af510af61f6371dee2bc757e4de848c928b`. Ils ont été produits avec JADX 1.5.6 à partir des DEX de l'APK. Les noms de classes obfusqués et les métadonnées Kotlin sont conservés. Ces fichiers ne sont pas le code source original et ne forment pas un projet Android compilable.

| Fichier | DEX | Usage dans la spécification |
| --- | --- | --- |
| [`en/a.java`](en/a.java) | `classes35.dex` | `decryptAssetFile`, AES/GCM, dérivation de la clé et du nonce. |
| [`com/disney/wdpro/android/mdx/application/settings/e.java`](com/disney/wdpro/android/mdx/application/settings/e.java) | `classes32.dex` | Modèle d'environnement, dont `orionTipBoardVasBaseUrl`. |
| [`com/disney/wdpro/ma/orion/services/tipboard/environment/OrionTipBoardEnvironmentKt.java`](com/disney/wdpro/ma/orion/services/tipboard/environment/OrionTipBoardEnvironmentKt.java) | `classes12.dex` | Transmission de la base Tip Board au client. |
| [`com/disney/wdpro/ma/orion/services/tipboard/client/availability/`](com/disney/wdpro/ma/orion/services/tipboard/client/availability/) | `classes12.dex` | Contrôleurs GET pour parcs, expériences et restauration. |

Sélection centrée sur les preuves de [WDW_API_SPEC.md](../WDW_API_SPEC.md). L'APK complet est beaucoup plus volumineux et comprend des bibliothèques tierces ; cette sélection n'affirme pas couvrir toutes ses classes. Aucun JSON d'environnement déchiffré ni valeur de secret n'est inclus.
