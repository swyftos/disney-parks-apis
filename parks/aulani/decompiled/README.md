# Sources décompilées — Aulani 2.4.0

Ce dossier contient les interfaces Java natives extraites de l'APK de base `com.disney.myaulanimobile_goo.apk` (SHA-256 `360788c53933df17dcb3b5dfbc03260c0327618400b0dce84c7f193f533e6689`) avec JADX 1.5.6. Chaque fichier garde son nom de package et le commentaire JADX qui indique son DEX d'origine (`classes4.dex`). Les trois interfaces OneID sont des sources reconstruites, distinctes du code métier Flutter.

| Source | Utilité |
| --- | --- |
| [`GCService.java`](java/com/disney/id/android/services/GCService.java) | Routes OneID JGC v8. |
| [`OrchestrationService.java`](java/com/disney/id/android/network/OrchestrationService.java) | Routes de l'orchestration OneID. |
| [`MigrationService.java`](java/com/disney/id/android/network/MigrationService.java) | Échange du jeton ancien vers OneID. |
| [`flutter_aot_routes.txt`](flutter_aot_routes.txt) | 73 chaînes `/api/v1/...` trouvées dans `libapp.so`, avec leur offset hexadécimal. |

Le code Dart de l'application est compilé AOT dans le split ARM64 `config.arm64_v8a.apk` (SHA-256 `c5b940dbb3630c86a5ddb48b91b0d7e888451461e20d2f5a69aac69f6ab510a5`). REA `inspect-dart-aot` identifie le snapshot (`78da37fed6bf1489361a312568249f3f`, preuve `ev_e9e1de0ac318c88d916f349f80014f5fac371fff952ae5a521f45196f6251459`) mais ne reconstruit pas des fichiers Dart fiables. Le catalogue est donc présenté comme **chaînes du binaire**, sans méthode HTTP ni corps de requête déduits. Les seules réponses réseau confirmées sont celles de la [spécification API](../AULANI_API_SPEC.md).

Les fichiers sont destinés à l'étude et peuvent contenir des artefacts de décompilation, des noms obfusqués et des références à des classes absentes. Ils ne constituent pas un projet Android compilable.
