# Export de l'application Disneyland Resort 8.26.1

Cet arbre reprend l'organisation `app/src/main/` du dépôt de référence DLP. L'APK de base `com.disney.wdpro.dlr` (SHA-256 `43c54dfec506a9c3be564a67524df431709f50b70bb249e4223eb20f223a6a2b`) provient du XAPK local `Disneyland®_8.26.1_APKPure.xapk`.

- `src/main/java/` : décompilation de **tous les 35 DEX** avec JADX 1.5.6, DEX par DEX en raison de la mémoire disponible. `--show-bad-code` conserve les résultats partiels quand JADX rencontre une erreur.
- `src/main/dex/` : les 35 DEX originaux de l'APK de base, pour reproduire et auditer les classes que JADX ne restitue pas correctement.
- `src/main/resources/raw_apk/` : 6 538 fichiers non-DEX de **tous les trois APK** du XAPK, séparés par split, plus les métadonnées externes du XAPK. Cela inclut les assets, ressources Android, signatures `META-INF`, manifestes et bibliothèques natives. L'extraction utilise [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/` : un journal par DEX et `status.tsv` avec les codes de retour. Les erreurs de décompilation n'impliquent pas qu'un DEX ait été omis ; vérifier les journaux et le nombre de fichiers.

Les XML Android compilés dans `raw_apk` sont conservés sous leur forme d'origine et peuvent nécessiter un décodeur. Les fichiers Java sont des reconstructions, pas le code source original ni un projet Android compilable.
