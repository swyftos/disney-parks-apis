# 🇭🇰 Hong Kong Disneyland (`com.disney.hongkongdisneyland_goo`)

- **Package ID** : `com.disney.hongkongdisneyland_goo`
- **Version analysée** : `8.26` (`versionCode 82603`, `minSdkVersion 29`)
- **Architecture** : Native Android (`18` fichiers DEX, socle partagé Disney Parks `8.26`)
- **Google Play** : https://play.google.com/store/apps/details?id=com.disney.hongkongdisneyland_goo
- **APKPure** : https://apkpure.com/search?q=com.disney.hongkongdisneyland_goo
- **Statut** : export complet décompilé disponible dans [`app/`](./app/) et analysé dans [`HKDL_APP_INTERNALS.md`](./HKDL_APP_INTERNALS.md) (analyse statique) ; seuls le catalogue et le stock publics du commerce sont vérifiés en production (2026-11-28 UTC) ; bases des environnements déchiffrées ; autres interfaces extraites mais non vérifiées.

## Fichiers

- [`app/README.md`](app/README.md) : export complet des classes, DEX et assets de tous les splits.
- [`decompiled/README.md`](decompiled/README.md) : sources Java décompilées et provenance.
- [`HKDL_API_SPEC.md`](HKDL_API_SPEC.md) : interfaces extraites, preuves réseau et limites.
- [`HKDL_APP_INTERNALS.md`](HKDL_APP_INTERNALS.md) : architecture interne, écrans, flux, stockage, schémas DTO et règles métier issus du code décompilé (statique, sans appel réseau).
- [`openapi.yaml`](openapi.yaml) : contrat des deux routes publiques de commerce vérifiées.
- [`requests/public.http`](requests/public.http) : requêtes prêtes pour REST Client ou JetBrains HTTP Client.
- [`tools/verify_endpoints.py`](tools/verify_endpoints.py) : contrôle du schéma en lecture seule, sans dépendance externe ; exécuter `py -3 parks/hkdl/tools/verify_endpoints.py --json` depuis la racine du dépôt, au plus une fois par jour.

## Accès confirmé

`GET https://www.hongkongdisneyland.com/uds/svc/v2/products/?productChannel=MOBILE_APP` renvoie le catalogue de commerce mobile; l'inventaire d'un produit est accessible par `GET /uds/svc/products/{productId}/inventory/?skipDetails=true`. Les URL OneID, Edge, Wallet et AR sont présentes dans l'APK, mais leurs flux HKDL ne sont pas validés ici. Aucun endpoint public de temps d'attente ou d'horaires de parc ou de restaurant n'est confirmé.
