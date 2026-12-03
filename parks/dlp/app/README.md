# Export de l'application Disneyland Paris 7.16

Cet arbre contient la décompilation Java de l'application Android `fr.disneylandparis.android` en version **7.16** (`com.dlp.BuildConfig.VERSION_NAME`). Il reprend l'export `app/` du dépôt de référence DLP (commit `986d7bb12`, « migrate to updated app export v7.16 »). L'archive décompilée de la 7.17.2 est publiée séparément dans les GitHub Releases du projet ; la spécification [`DISNEYLAND_PARIS_API_SPEC.md`](../DISNEYLAND_PARIS_API_SPEC.md) documente les différences entre la 7.16 et la 7.17.2.

- `src/main/java/` : 28 232 fichiers Java. L'application est construite avec React Native et Expo (moteur Hermes). Le Java contient donc surtout le shell Android, les modules natifs (`com.dlp`, `com.disney`, OneID, Allegion, Urban Airship, Contentsquare, AppDynamics…) et les bibliothèques React Native. La logique métier JavaScript est compilée dans le bundle Hermes, qui ne fait pas partie de cet arbre.
- Les ressources Android et les DEX ne sont pas versionnés.

**Secrets** : les 17 JWT présents dans `com/allegion/accesssdk/BuildConfig.java` et `com/allegion/accesshub/BuildConfig.java` sont remplacés par `REDACTED_ALLEGION_JWT`. Une recherche des autres motifs (clés Google ou AWS, clés privées, Stripe, Slack, GitHub, NewRelic, Mapbox, constantes `*_SECRET`, `*_API_KEY` ou `*_TOKEN`) n'a trouvé aucune autre valeur.

Les fichiers Java sont des reconstructions, pas le code source original ni un projet Android compilable.
