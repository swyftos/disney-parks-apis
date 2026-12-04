[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Reverse Engineering multi-parcs

> **Ingénierie inversée, décompilation complète et documentation « niveau DLP » des applications mobiles officielles des parcs Disney mondiaux — sans passerelle, sans scraper tiers, sans secret publié.**

[![Parcs](https://img.shields.io/badge/destinations-8-blue.svg)](#-état-du-projet)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Decompiled](https://img.shields.io/badge/fichiers_Java_décompilés-280k-purple.svg)](./REVERSE_ENGINEERING_STATUS.md)
[![Method](https://img.shields.io/badge/méthode-statique_·_code--backed-green.svg)](#-méthode--provenance)
[![Suivi](https://img.shields.io/badge/suivi_des_versions-automatique-orange.svg)](./CHANGELOG.md)
[![APKs](https://img.shields.io/badge/APKs-GitHub_Releases-black.svg)](../../releases)

Ce dépôt réunit, pour chaque application de parc Disney : la **source Java décompilée** (traitée comme donnée), une **spécification d'API** code-backed, un document **« internals » de niveau DLP** (architecture interne, flux, intercepteurs, stockage, règles métier, schémas DTO) et un **contrat OpenAPI** observé. Tout est dérivé **statiquement** de l'artefact livré, et les nouvelles versions des apps sont **suivies automatiquement** avec un diff à chaque mise à jour.

---

## 📊 État du projet

| Destination | Application · version | Pile / packer | Artefacts |
| :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · **7.17.2** | React Native + Expo (Hermes) | Spec · internals · OpenAPI · source · **clients Python CLI** (OneID, DRS) — *vérifié en direct* |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · **3.12.6** | Natif (Oriental Land) | Spec · internals · OpenAPI · source · *bootstrap vérifié en direct* |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · **8.27** | Natif WDPR + Flutter/DPEP | Spec · internals · OpenAPI · source |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · **8.27** | Natif WDPR | Spec · internals · OpenAPI · source |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + SDK Commerce + Unity AR | Spec · internals · OpenAPI · source · *commerce public vérifié* |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Natif WDPR · **packé SecNeo/Bangcle** | Spec · internals · OpenAPI · client de référence · source |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | **Flutter** (Dart AOT) + natif | Spec · internals · OpenAPI · source · *10 GET publics vérifiés* |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · 5.51.0 | **Multi-runtime** (Kotlin + Flutter + Unity) | Spec · internals · OpenAPI · source |

> 📋 Chiffres, règles de publication et limites de chaque export : [`REVERSE_ENGINEERING_STATUS.md`](./REVERSE_ENGINEERING_STATUS.md).
> 🔄 Historique des mises à jour et différences entre versions : [`CHANGELOG.md`](./CHANGELOG.md).
> 📦 APKs analysés (`.apk`/`.xapk`) dans [**Releases**](../../releases), tag `<parc>-v<version>`.

Le **portail 3D « Atlas »** explore tout ça visuellement : [`portal/`](./portal) → **https://swyftos.github.io/disney-parks-apis/**.

---

## 🔄 Suivi des versions & diffs

Les apps évoluent ; le dépôt le suit sans intervention manuelle.

- **Veille Google Play** — [`tools/store_watch.py`](tools/store_watch.py), lancé chaque jour par [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml), compare la version du store à celle du dépôt ([`tools/store_watch.json`](tools/store_watch.json)) et **ouvre une issue** quand une version plus récente sort.
- **Diff entre versions** — [`tools/apk_diff.py`](tools/apk_diff.py) compare deux exports décompilés et produit un rapport (`parks/<parc>/diffs/<ancienne>_to_<nouvelle>.md`) : classes Java par paquet, **routes Retrofit**, **hôtes**, permissions et ressources. Les classes obfusquées R8 (renommées à chaque build) sont comptées à part pour ne pas gonfler le diff.
- **Journal lisible** — [`CHANGELOG.md`](./CHANGELOG.md) résume chaque mise à jour en langage clair.

```bash
python tools/store_watch.py                              # versions store vs dépôt
python tools/apk_diff.py --park tdr --from 3.12.3 --to 3.12.6 \
    --old parks/tdr/app-3.12.3 --new parks/tdr/app --out parks/tdr/diffs
```

**Dernières mises à jour :** TDR `3.12.3 → 3.12.6` (API config v8→v9), WDW et DLR `8.26.1 → 8.27` (remaniement interne WDPR). Détails dans le [CHANGELOG](./CHANGELOG.md).

---

## 🧬 Socle partagé

```mermaid
graph LR
    APP[App parc] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[Plateforme WDPR<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Gateways régionaux<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

La majorité des apps occidentales (DLP, WDW, DLR, Aulani, DCL, HKDL) partagent **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + en-têtes device) et la **plateforme WDPR** (`com.disney.wdpro.*` : réseau `OAuthApiClient`, navigation `aligator`, MagicBand `Hawkeye`). SHDR greffe par-dessus une **pile chinoise** (signature maison, TigerTally, JPush, Baidu, FacialPass). TDR est seule sur une **pile Oriental Land / AWS** indépendante.

---

## 🔬 Profondeur technique

Chaque `*_APP_INTERNALS.md` documente, **code à l'appui**, ce qu'une simple spec d'endpoints ne couvre pas :

- **SHDR** — packer **SecNeo/Bangcle déballé statiquement** ; signature de requête maison `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot **TigerTally**, UI serveur **Tangram/Glimmer**, entrée **FacialPass** (刷脸), push JPush/Huawei, cartes Baidu.
- **WDW / DLR** — **Lightning Lane** (`ma.orion` : Multi/Single/Premier), **Virtual Queue** (`vqguest-svc`), **Mobile Order**, **MagicBand+** (BLE `Hawkeye`), persistance **Room + Couchbase Lite**, **WorkManager**, push **FCM/Braze/Salesforce**.
- **TDR** — **Disney Premier Access**, **Priority Pass**, **Standby Pass**, demande d'entrée (loterie), Mobile Order, photos ; auth à trois niveaux (device → `cid` → `ctoken`), paiement **VeriTrans 4G**, balise BLE « radio node », stockage **Realm chiffré**.
- **HKDL** — **SDK Commerce** propriétaire (`hkdlcommercelib`, Retrofit annoté, `x-disney-hkdl-a2sAccessToken`), **AR Unity/Vuforia/ARCore**, catalogue UDS public vérifié.
- **Aulani** — app **Flutter** (métier en `libapp.so` Dart AOT), **clé de chambre BLE Assa Abloy/Seos**, **self-encode MagicBand NFC**, API ORE `ore-m.wdprapps.disney.com`.
- **DCL** — **multi-runtime** (Kotlin + Flutter + Unity « Quest Engine ») ; résolution d'hôtes à l'exécution via **Vendomatic**, passerelle à bord **Megalodon**, chat **Room + XMPP/Openfire**, **15 bases Room chiffrées SQLCipher**, court-circuit réseau navire (HTTP 499).
- **DLP** — app **React Native / Expo** (logique dans le bundle Hermes), **GraphQL** `api.disneylandparis.com`, DRS Dining, clé de chambre **Allegion BLE**, push géolocalisé **Airship**.

Chaque doc inclut : table **exhaustive des intercepteurs** et en-têtes dynamiques, **schémas DTO** des API protégées, **réponses négatives** (401/403/429/503…), **flux de bout en bout** et **règles métier**.

---

## 🗂️ Structure d'un parc

```
parks/<parc>/
├── <PARC>_API_SPEC.md        # endpoints, hôtes, auth, modèles (code-backed)
├── <PARC>_APP_INTERNALS.md   # niveau DLP : archi, flux, intercepteurs, DTO, règles métier
├── openapi.yaml              # contrat observé (sous-ensemble représentatif)
├── diffs/                    # différences entre versions successives
└── app/src/main/java/        # source Java décompilée (donnée)
```

---

## 🚀 Démarrage rapide — Disneyland Paris

```bash
cd parks/dlp
cp ../../.env.example .env        # y renseigner DLP_DRS_API_KEY (clé embarquée, non publiée)
python dining_scanner.py 2026-11-27 --popular          # horaires resto publics (sans compte)
python auth_manager.py login                            # OneID (Device Trust / refresh 180j)
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # créneaux DRS en direct
```

Détails : [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## 🧭 Méthode & provenance

- **Statique & code-backed** : chaque affirmation est adossée à une classe/fichier décompilé. Marqueurs : 🧵 code · 📦 config · 🧾 ressources · 🔍 inféré.
- **Aucun appel protégé** : seuls des endpoints **publics** (ou le calendrier Web, ou l'API DLP avec compte propre) ont été observés en direct ; tout le reste est inféré statiquement.
- **Zéro secret** : clés tierces (Google, NewRelic, WeChat, Baidu, `x-api-key` TDR/DLP, JWT Allegion…) systématiquement `REDACTED_*` ou lues depuis `.env` ; `resources.arsc`, `strings.xml` et bundle Hermes non publiés.
- **Décompilation** : `jadx` (reconstruction par-DEX, par-DEX contre l'OOM). Les méthodes obfusquées non reconstruites sont conservées en l'état ; les DEX d'origine restent dans les exports locaux (non versionnés) et se régénèrent depuis les APK des Releases.

---

## ⚖️ Clause de non-responsabilité

Projet technique **à but éducatif et d'interopérabilité**, non officiel et **sans affiliation** avec Disney. Toutes les marques appartiennent à **The Walt Disney Company**, **Euro Disney Associés S.C.A.** et **Oriental Land Co., Ltd.** Aucun identifiant, secret ni donnée personnelle n'est distribué. Signalement de retrait : ouvrir une *issue*.
