# Export complet de l'APK WDW 8.26.1

L'APK de base `com.disney.wdw.android` (SHA-256 `cefdc75dbdd5c1dd4efa27de1b905af510af61f6371dee2bc757e4de848c928b`) a été exporté avec JADX 1.5.6. La machine dispose d'environ 8 Go de RAM : le chargement de l'APK entier a échoué par manque de mémoire. Les 37 DEX ont donc été décompilés un à un vers `src/main/java/`, avec `--no-res --show-bad-code`, puis rassemblés sous la même arborescence de packages.

| Dossier | Contenu |
| --- | --- |
| [`src/main/java/`](src/main/java/) | Classes Java reconstruites depuis les 37 DEX de l'APK de base. Les noms obfusqués et les éventuelles erreurs JADX sont conservés. |
| [`src/main/dex/`](src/main/dex/) | 37 DEX originaux (190 827 744 octets) pour retrouver le bytecode lorsque JADX ne reconstruit pas correctement une méthode. |
| [`src/main/resources/raw_apk/`](src/main/resources/raw_apk/) | 6 914 fichiers non-DEX extraits des trois APK du XAPK et de ses métadonnées externes, avec répertoire distinct par split : assets, ressources Android, signatures `META-INF`, manifestes, bibliothèques natives et fichiers de configuration. Les XML compilés restent parfois binaires. |
| [`jadx-logs/`](jadx-logs/) | Journal de chaque DEX ; les avertissements et erreurs non fatales sont consignés, sans prétendre que tout le Java soit compilable. |

L'extraction des ressources est reproductible avec [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py). Cet export est une reconstruction et un inventaire des fichiers de l'APK, pas le projet source original.
