# 🌺 Aulani, A Disney Resort & Spa (`com.disney.myaulanimobile_goo`)

- **Package ID** : `com.disney.myaulanimobile_goo` (Google Play: `com.disney.disneysaulani_goo`)
- **Version analysée** : `2.4.0` (`minSdkVersion 31`)
- **Architecture** : Native Android (DEX)
- **Google Play** : https://play.google.com/store/apps/details?id=com.disney.disneysaulani_goo
- **APKPure** : https://apkpure.com/search?q=com.disney.disneysaulani_goo
- **Statut** : 📄 *Snapshot Flutter analysé avec REA ; 10 GET publics vérifiés le 2026-11-28 UTC. Flux privés à valider.*

## Domaines & Endpoints de Production Extraits
- **Authentification OneID** : `https://registerdisney.go.com`, `https://cdn.registerdisney.go.com`, `https://login.disney.com`
- **Microservices Disney / Aulani** : `https://api.wdpro.disney.go.com`, `https://gem-svc.wdprapps.disney.com`, `https://ore-m.wdprapps.disney.com`
- **Portail** : `https://www.disneyaulani.com`

## Utilisation et preuves

- [Sources Android décompilées et catalogue Flutter AOT](./decompiled/README.md)
- [Export complet des DEX Java et des assets de tous les splits](./app/README.md)
- [Spécification avec provenance et niveaux de preuve](./AULANI_API_SPEC.md)
- [Requêtes HTTP publiques](./requests/public.http)
- [Contrat OpenAPI des GET observés](./openapi.yaml)
- [Vérificateur des réponses publiques](./tools/verify_endpoints.py) : `python tools/verify_endpoints.py --json`

Le vérificateur n'utilise aucun compte et n'enregistre pas les corps de réponse. À lancer avec parcimonie.
