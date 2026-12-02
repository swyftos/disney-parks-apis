# Export de l'application Tokyo Disney Resort 3.12.3

Cet arbre reprend l'organisation `app/src/main/` du dépôt de référence DLP. L'APK de base `jp.tokyodisneyresort.portalapp` (SHA-256 `9388a3d779f1f76419c767a24248028b31bdb337c7b0e4119d379bf8aaf0914b`) provient du XAPK local `Tokyo_Disney_Resort_3.12.3.xapk`.

**Dans git** : seuls les paquets propres à l'application sont versionnés, `src/main/java/jp/tokyodisneyresort/` et `src/main/java/com/disney/` (1 502 fichiers `.java`), avec ce README, `run_export.ps1` et `jadx-logs/`. Les bibliothèques tierces décompilées, les DEX et `raw_apk` restent en local. On peut les régénérer avec `run_export.ps1` et `tools/export_xapk_resources.py`. Une recherche de secrets (motifs de clés, jetons, identifiants) n'a trouvé aucune valeur à masquer dans les paquets versionnés.

- `src/main/java/` : décompilation des **3 DEX** (13 910 fichiers `.java`) avec JADX 1.5.6 sur JDK 21, DEX par DEX (`-Xmx1500m`, `--no-res --threads-count 1 --show-bad-code`) en raison de la mémoire disponible. `--show-bad-code` conserve les résultats partiels quand JADX rencontre une erreur.
- `src/main/dex/` : les 3 DEX originaux de l'APK de base (`classes.dex`, `classes2.dex`, `classes3.dex`), pour reproduire et auditer les classes que JADX ne restitue pas correctement.
- `src/main/resources/raw_apk/` : 2 583 fichiers non-DEX des **20 APK** du XAPK, séparés par split, plus les métadonnées externes du XAPK. Cela inclut les assets, ressources Android, signatures `META-INF`, manifestes et bibliothèques natives. L'extraction utilise [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/` : un journal par DEX et `status.tsv` avec les codes de retour. Les 3 DEX sortent avec le code `3` (erreurs partielles, code conservé) : `classes.dex` 361 erreurs, `classes2.dex` 4, `classes3.dex` 1 776. Ces erreurs n'impliquent pas qu'un DEX ait été omis ; vérifier les journaux et le nombre de fichiers.

Les XML Android compilés dans `raw_apk` sont conservés sous leur forme d'origine et peuvent nécessiter un décodeur. Les fichiers Java sont des reconstructions, pas le code source original ni un projet Android compilable.
