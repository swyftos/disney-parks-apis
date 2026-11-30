# Export complet de l'application HKDL 8.26

Cet arbre suit l'organisation de l'export DLP : `src/main/java/` contient les classes Java reconstruites par JADX 1.5.6. `src/main/dex/` conserve les **18 DEX originaux** de l'APK de base pour les classes que JADX ne parvient pas à reconstruire. `src/main/resources/raw_apk/` conserve les fichiers non-DEX des **trois APK** du XAPK : assets, ressources Android, manifestes, bibliothèques natives et `manifest.json` du XAPK.

Source : `com.disney.hongkongdisneyland_goo` 8.26 (`82603`), APK de base SHA-256 `d0c958f8f45bc13c3d5999aad49dfe1adff489739bdc1634648ca3d186f86621`. L'extraction des ressources est reproductible avec [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py) depuis la racine du dépôt. Les ressources Android compilées sont conservées sous leur forme binaire d'origine.

L'APK entier dépassait la mémoire disponible lors du chargement par JADX. [`run_export.ps1`](run_export.ps1) décompile donc chaque DEX séparément vers `src/main/java/` avec `--no-res --show-bad-code`. Les fichiers `jadx-logs/classes*.log` et `*.exit.txt` consignent les erreurs et permettent une reprise sans retraiter les DEX achevés. Un code de sortie `3` signifie que JADX a produit des sources avec des erreurs de décompilation ; les DEX originaux sont inclus pour vérifier les classes concernées. Les sources reconstruites ne constituent pas un projet Android compilable.

Les classes liées aux API HKDL sont également pointées depuis la [spécification](../HKDL_API_SPEC.md) et l'[index des extraits ciblés](../decompiled/README.md).
