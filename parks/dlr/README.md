# Disneyland Resort California (DLR)

Analyse non officielle de l'APK Android `com.disney.wdpro.dlr` **8.26.1** et vérification distincte de l'API publique du calendrier Web Disneyland.

- [Spécification et preuves](DLR_API_SPEC.md) : provenance APK, chemins extraits, limites et résultats HTTP datés.
- [OpenAPI](openapi.yaml) : contrat **observé** de l'API JSON du calendrier Web.
- [Requêtes publiques](requests/public.http) et [vérificateur](tools/verify_endpoints.py) : deux vues du calendrier, sans compte.

L'APK contient des chemins de disponibilité, de restauration et de Lightning Lane. Son environnement de production a été déchiffré : il confirme plusieurs bases de services, mais le rattachement de chaque chemin, ses paramètres et son accès anonyme restent à établir. Le calendrier JSON vérifié provient du bundle du **site Web**, pas d'un appel mobile démontré.

Les [classes Java décompilées pertinentes](decompiled/README.md) sont intégrées au dépôt avec leur DEX d'origine et leur portée.

L'[export complet de l'APK, des DEX et des assets de tous les splits](app/README.md) se trouve sous `app/src/main/`.

```powershell
python parks/dlr/tools/verify_endpoints.py --json
```
