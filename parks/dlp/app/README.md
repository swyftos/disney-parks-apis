# Export de l'application Disneyland Paris 7.17.2

Cet arbre reprend l'organisation `app/src/main/` des autres parcs. L'APK de base `fr.disneylandparis.android` 7.17.2 (`versionCode 1017172292`, SHA-256 `083d96f1a9e6ece2b816f6573c33a49e5aa479b699fc9317d715510d6481cd78`) provient du XAPK local `Disneyland®+Paris_7.17.2.xapk`.

- `src/main/java/` : décompilation des **6 DEX** (29 783 fichiers `.java`) avec JADX 1.5.6 sur JDK 21, DEX par DEX (`-Xmx1500m`, `--no-res --threads-count 1 --show-bad-code`). L'application est en React Native/Expo : le Java contient le shell Android, les modules natifs (`com.dlp`, OneID, Allegion, Airship, AppDynamics, Contentsquare…) et les bibliothèques React Native.
- `src/main/resources/raw_apk/` : 14 841 fichiers non-DEX des 20 APK du XAPK (sans `app-metadata.properties`), séparés par split, plus `manifest.json`. Extraction : [`tools/export_xapk_resources.py`](../../../tools/export_xapk_resources.py).
- `jadx-logs/` : un journal par DEX et `status.tsv`. Les 6 DEX sortent avec le code `3` (erreurs partielles, code conservé) : 22 31 12 7 40 72 erreurs selon le DEX.

**Non publiés** : les DEX (régénérables depuis le XAPK des Releases), les `resources.arsc` (clés tierces) et **`assets/index.android.bundle`**, le bundle Hermes (≈37,5 Mo) qui contient toute la logique JavaScript mais aussi les clés d'API embarquées. Il reste dans l'export local ; [`DLP_APP_INTERNALS.md`](../DLP_APP_INTERNALS.md) documente ce qui en a été extrait.

**Secrets** : les 17 JWT et 4 constantes de test du SDK Allegion (`com/allegion/accesssdk/BuildConfig.java`, `com/allegion/accesshub/BuildConfig.java`) sont remplacés par `REDACTED_ALLEGION_JWT` et `REDACTED_ALLEGION_VALUE`. Une recherche des autres motifs connus n'a rien trouvé dans les fichiers versionnés.

Les fichiers Java sont des reconstructions, pas le code source original ni un projet Android compilable.
