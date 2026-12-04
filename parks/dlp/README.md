# 🇫🇷 Disneyland Paris (`fr.disneylandparis.android` — v7.17.2)

- **Package ID** : `fr.disneylandparis.android`
- **Dernière version analysée** : `7.17.2` (`versionCode 1017172292`, `minSdkVersion 29`, `targetSdkVersion 36`)
- **Statut** : ✅ **100 % Rétro-ingénieré & Vérifié**

## Fichiers inclus
- [**`DISNEYLAND_PARIS_API_SPEC.md`**](./DISNEYLAND_PARIS_API_SPEC.md) : Spécification complète (WaitTimes, GraphQL, DRS Dining, OneID JGC v8, Diff `v7.16 → v7.17.2`).
- [**`auth_manager.py`**](./auth_manager.py) *(clé DRS à fournir dans `.env` : `DLP_DRS_API_KEY`)* : Gestionnaire autonome OneID (Refresh 180j, Device Trust Playwright, OTP IMAP, Anti-Flag, `/guest/{swid}`).
- [**`dining_scanner.py`**](./dining_scanner.py) : Scanner GraphQL + DRS (`availableDates`, `availabilities`, `retrieve`, `restrictedHotelRestaurants`).
- [**`assets/app.config`**](./assets/app.config) : Configuration Expo extraite de la `v7.17.2`.
- [**`app/`**](./app/) : export décompilé de la `v7.17.2` (29 783 fichiers Java, ressources des 20 APK du XAPK, hors bundle Hermes et `resources.arsc`) ; voir [`app/README.md`](./app/README.md).
- [**`DLP_APP_INTERNALS.md`**](./DLP_APP_INTERNALS.md) : internals de l'app (shell natif et bundle Hermes, navigation, flux, stockage, intercepteurs, SDK, règles métier, différences 7.16 → 7.17.2).
- [**`openapi.yaml`**](./openapi.yaml) : contrat OpenAPI 3.1, 47 opérations publiques et protégées (16 vérifiées), plus 30 opérations GraphQL nommées.

> 📦 L’APK officiel et les archives sont publiés dans [**GitHub Releases**](../../releases).
