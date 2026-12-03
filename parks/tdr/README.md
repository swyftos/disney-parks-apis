# 🇯🇵 Tokyo Disney Resort (`jp.tokyodisneyresort.portalapp`)

- **Package ID** : `jp.tokyodisneyresort.portalapp` *(remplace l'ancien ID obsolète `jp.co.olc.tokyodisneyresort.android_googleplay`)*
- **Version analysée** : `3.12.3` (`versionCode 184`, `minSdk 30`, `targetSdk 36` — version API live minimale acceptée : `3.12.6`)
- **Certificat de signature** : `APK Sig Block 42` (`Oriental Land`, Chiba, JP)
- **Google Play** : https://play.google.com/store/apps/details?id=jp.tokyodisneyresort.portalapp
- **Base APIs** : `https://api-portal.tokyodisneyresort.jp/` · `https://contents-portal.tokyodisneyresort.jp/` · `https://api3.veritrans.co.jp/`
- **Spécification complète** : [`TDR_API_SPEC.md`](./TDR_API_SPEC.md)
- **Code décompilé** : [`app/`](./app/) — export complet JADX 1.5.6 de la 3.12.3 (13 910 fichiers Java, 2 563 ressources des 20 APK du XAPK, hors `resources.arsc`) ; voir [`app/README.md`](./app/README.md).
- **Statut** : ✅ *Décompilé via `jadx 1.4.7` (9 100 classes), 58 services Retrofit documentés, bootstrap `deviceId` + `cid` + endpoints live vérifiés (`200 OK`).*
