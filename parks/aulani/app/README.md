# Export complet de l'APK Aulani 2.4.0

`src/main/java/` contient la décompilation JADX 1.5.6 de tous les DEX de l'APK de base `com.disney.myaulanimobile_goo.apk` (SHA-256 `360788c53933df17dcb3b5dfbc03260c0327618400b0dce84c7f193f533e6689`). Les fichiers portent les noms de classes reconstruits et peuvent conserver des erreurs de décompilation ; ils ne constituent pas un projet compilable.

`src/main/resources/raw_apk/` contient les fichiers non-DEX de **tous les quatre APK** de l'XAPK, chacun dans son propre dossier : l'APK de base, `config.hdpi.apk`, `config.arm64_v8a.apk` et `config.en.apk`. Le manifeste externe du XAPK est sous `xapk/`. Cela inclut les assets, ressources Android, manifestes binaires et bibliothèques natives. L'extraction reproductible utilise [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py). Les ressources sont conservées sous leur forme d'origine ; les XML Android compilés peuvent nécessiter un décodeur.

`src/main/dex/` conserve aussi les huit DEX originaux de l'APK de base. Ils permettent de contrôler les cas où JADX émet une erreur ou reconstruit une classe imparfaitement.

Le code métier Flutter est compilé dans `config.arm64_v8a/lib/arm64-v8a/libapp.so` sous `raw_apk/`. Il est présent comme binaire original, mais JADX ne peut pas en recréer les fichiers Dart source. Les routes extraites de ce binaire sont indexées dans [`decompiled/flutter_aot_routes.txt`](../decompiled/flutter_aot_routes.txt).

L'export Java a été lancé DEX par DEX avec `--no-res --show-bad-code` à cause de la mémoire disponible (8 Go). La passe standard de `classes.dex` a ralenti fortement à 99 % ; son journal est conservé sous `classes.normal-attempt.jadx.log` et ce DEX est repris avec `-m simple`. Les journaux `classes*.jadx.log` consignent les limites éventuelles. [`run_export.ps1`](run_export.ps1) reprend les seuls DEX dont le journal n'indique pas une fin complète, à partir des copies du dépôt.
