# 🇫🇷 Disneyland Paris (`fr.disneylandparis.android` — v7.17.2)

- **Package ID** : `fr.disneylandparis.android`
- **Dernière version analysée** : `7.17.2` (`versionCode 1017172292`, `minSdkVersion 29`, `targetSdkVersion 36`)
- **Statut** : ✅ **100 % Rétro-ingénieré & Vérifié**

## Fichiers inclus
- [**`DISNEYLAND_PARIS_API_SPEC.md`**](./DISNEYLAND_PARIS_API_SPEC.md) : Spécification complète (WaitTimes, GraphQL, DRS Dining, OneID JGC v8, Diff `v7.16 → v7.17.2`).
- [**`auth_manager.py`**](./auth_manager.py) : Gestionnaire autonome OneID (Refresh 180j, Device Trust Playwright, OTP IMAP, Anti-Flag, `/guest/{swid}`).
- [**`dining_scanner.py`**](./dining_scanner.py) : Scanner GraphQL + DRS (`availableDates`, `availabilities`, `retrieve`, `restrictedHotelRestaurants`).
- [**`assets/app.config`**](./assets/app.config) : Configuration Expo extraite de la `v7.17.2`.
- [**`app/`**](./app/) : décompilation Java de l'application en `v7.16` (28 232 fichiers, shell natif et modules React Native) ; voir [`app/README.md`](./app/README.md).

> 📦 L’APK officiel et les archives sont publiés dans [**GitHub Releases**](../../releases).
