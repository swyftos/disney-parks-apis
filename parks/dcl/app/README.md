# Export de l'application Disney Cruise Line Navigator 5.51.0

Cet arbre reprend l'organisation `app/src/main/` du dépôt de référence DLP. L'APK de base `com.disney.cruise.sept_goo` (SHA-256 `147df6b4cd1a56255d5ff8bafb87b5fc620f1b12a51f2be7a0f3ef7b3467f0d2`) provient du XAPK local `Disney+Cruise+Line+Navigator_5.51.0_APKPure.xapk`.

**Dans git** : seuls les paquets propres à l'application sont versionnés, `src/main/java/com/disney/` et `src/main/java/com/wdpr/` (3 488 fichiers `.java`), avec ce README, `run_export.ps1` et `jadx-logs/`. Les bibliothèques tierces décompilées, les DEX et `raw_apk` restent en local. On peut les régénérer avec `run_export.ps1` et `tools/export_xapk_resources.py`. Une recherche de secrets (motifs de clés, jetons, identifiants) n'a trouvé aucune valeur à masquer dans les paquets versionnés.

- `src/main/java/` : décompilation des **7 DEX** (28 660 fichiers `.java`) avec JADX 1.5.6 sur JDK 21, DEX par DEX (`-Xmx1500m`, `--no-res --threads-count 1 --show-bad-code`) en raison de la mémoire disponible. `--show-bad-code` conserve les résultats partiels quand JADX rencontre une erreur.
- `src/main/dex/` : les 7 DEX originaux de l'APK de base (`classes.dex` à `classes7.dex`), pour reproduire et auditer les classes que JADX ne restitue pas correctement.
- `src/main/resources/raw_apk/` : 4 906 fichiers non-DEX des **4 APK** du XAPK, séparés par split, plus les métadonnées externes du XAPK. Cela inclut les assets, ressources Android, signatures `META-INF`, manifestes et bibliothèques natives. L'extraction utilise [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/` : un journal par DEX et `status.tsv` avec les codes de retour. Les 7 DEX sortent avec le code `3` (erreurs partielles, code conservé) : `classes.dex` 124 erreurs, `classes2.dex` 9, `classes3.dex` 53, `classes4.dex` 16, `classes5.dex` 56, `classes6.dex` 21, `classes7.dex` 22. Ces erreurs n'impliquent pas qu'un DEX ait été omis ; vérifier les journaux et le nombre de fichiers.

Les XML Android compilés dans `raw_apk` sont conservés sous leur forme d'origine et peuvent nécessiter un décodeur. Les fichiers Java sont des reconstructions, pas le code source original ni un projet Android compilable.
