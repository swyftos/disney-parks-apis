# Walt Disney World — My Disney Experience

Analyse non officielle de l'application Android `com.disney.wdw.android` **8.26.1**.

- [Spécification et preuves](WDW_API_SPEC.md) : inventaire DEX des chemins, authentification, hôtes et résultats des appels en direct.
- [OpenAPI](openapi.yaml) : contrat du calendrier Web public et de la ressource média vérifiée.
- [Requêtes publiques](requests/public.http) et [vérificateur](tools/verify_endpoints.py) : deux vues du calendrier Web et un média, sans compte.

Les chemins d'attente, d'horaires, de restaurants et de Lightning Lane sont présents dans l'APK. L'environnement de production déchiffré confirme leurs bases de services candidates, dont `api.wdpro.disney.go.com`, mais le rattachement de chaque chemin et son contrat restent à établir. La route exacte de destinations répond `401` sans identifiants ; d'autres combinaisons de chemins ont répondu `503`.

Le calendrier JSON est confirmé en production, mais sa source est le **site Web WDW**, sans preuve que l'application Android emploie le même endpoint.

Les [classes Java décompilées pertinentes](decompiled/README.md) sont intégrées au dépôt avec leur DEX d'origine et leur portée.

L'[export complet du code reconstruit, des 37 DEX et des assets de tous les splits](app/README.md) est également disponible.
