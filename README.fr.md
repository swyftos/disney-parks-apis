[🇬🇧 English](README.md) | [🇫🇷 Français](README.fr.md) | [🇪🇸 Español](README.es.md)

# Disney Parks APIs

Documentation technique des APIs des applications mobiles officielles des parcs Disney. Pour chaque application, le dépôt réunit les endpoints et leurs modèles de données, le fonctionnement interne (architecture, authentification, flux, stockage, règles métier), un contrat OpenAPI, et la source Java traitée comme donnée. Les nouvelles versions des applications sont suivies et comparées à la précédente.

Projet non officiel, à but éducatif et d'interopérabilité.

[![Destinations](https://img.shields.io/badge/destinations-8-blue.svg)](#état-du-projet)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Suivi](https://img.shields.io/badge/suivi_des_versions-automatique-orange.svg)](./CHANGELOG.md)
[![OpenAPI](https://img.shields.io/badge/contrats-OpenAPI_3.1-green.svg)](#structure-dun-parc)

---

## État du projet

| Destination | Application · version | Pile technique | Documentation |
| :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · **7.18** | React Native + Expo (Hermes) | Spec · internals · OpenAPI · source · clients Python (OneID, DRS) |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · **3.12.7** | Natif (Oriental Land) | Spec · internals · OpenAPI · source |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · **8.27** | Natif WDPR + Flutter/DPEP | Spec · internals · OpenAPI · source |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · **8.27** | Natif WDPR | Spec · internals · OpenAPI · source |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + SDK Commerce + Unity AR | Spec · internals · OpenAPI · source |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Natif WDPR (packer SecNeo) | Spec · internals · OpenAPI · source |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | Flutter (Dart AOT) + natif | Spec · internals · OpenAPI · source |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · **5.53.0** | Kotlin + Flutter + Unity | Spec · internals · OpenAPI · source |

- **Vue d'ensemble chiffrée** (versions, volumes de code, niveau de vérification) : [`INDEX.md`](./INDEX.md)
- Historique des versions et différences : [`CHANGELOG.md`](./CHANGELOG.md)
- APK analysés, dans [**Releases**](../../releases), tag `<parc>-v<version>`

Le portail 3D **Atlas** permet d'explorer tout ça visuellement : [`portal/`](./portal) → **https://swyftos.github.io/disney-parks-apis/**

---

## Suivi des versions & diffs

Les applications évoluent ; le dépôt le suit.

- **Veille** — [`tools/store_watch.py`](tools/store_watch.py), lancé chaque jour par [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml), compare la version publiée sur le store à celle du dépôt ([`tools/store_watch.json`](tools/store_watch.json)) et ouvre une issue quand une version plus récente sort.
- **Diff entre versions** — [`tools/apk_diff.py`](tools/apk_diff.py) compare deux versions et produit un rapport dans `parks/<parc>/diffs/` : classes Java par paquet, routes Retrofit, hôtes. Les classes renommées par l'obfuscateur (R8) sont comptées à part, pour qu'un gros total de fichiers ne soit pas pris pour un gros changement.
- **Journal** — [`CHANGELOG.md`](./CHANGELOG.md) résume chaque mise à jour en clair.

Dernières mises à jour : DLP `7.17.2 → 7.18` (clés de chambre NFC → BLE, analytics Amplitude/Segment, +1 route), DCL `5.52.0 → 5.53.0` (téléchargements PhotoPass, hôte DPI du navire), TDR `3.12.6 → 3.12.7` (interne uniquement, aucune route ni hôte modifié). Détails dans le [CHANGELOG](./CHANGELOG.md).

---

## Socle partagé

```mermaid
graph LR
    APP[App parc] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[Plateforme WDPR<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Gateways régionaux<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

La plupart des applications occidentales (DLP, WDW, DLR, Aulani, DCL, HKDL) partagent **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + en-têtes device) et la **plateforme WDPR** (`com.disney.wdpro.*` : réseau `OAuthApiClient`, navigation `aligator`, MagicBand `Hawkeye`). Shanghai ajoute une pile chinoise (signature maison, TigerTally, JPush, Baidu, FacialPass). Tokyo est seule sur une pile Oriental Land / AWS indépendante.

---

## Profondeur technique

Chaque `*_APP_INTERNALS.md` documente ce qu'une simple liste d'endpoints ne couvre pas :

- **Shanghai** — signature de requête maison `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot TigerTally, UI serveur Tangram/Glimmer, entrée FacialPass, push JPush/Huawei, cartes Baidu.
- **WDW / DLR** — Lightning Lane (`ma.orion` : Multi/Single/Premier), Virtual Queue (`vqguest-svc`), Mobile Order, MagicBand+ (BLE `Hawkeye`), persistance Room + Couchbase Lite, WorkManager, push FCM/Braze/Salesforce.
- **Tokyo** — Disney Premier Access, Priority Pass, Standby Pass, loterie d'entrée, Mobile Order, photos ; auth à trois niveaux (device → `cid` → `ctoken`), paiement VeriTrans 4G, balise BLE, stockage Realm chiffré.
- **Hong Kong** — SDK Commerce propriétaire (`hkdlcommercelib`, Retrofit annoté, `x-disney-hkdl-a2sAccessToken`), AR Unity/Vuforia/ARCore, catalogue UDS public.
- **Aulani** — application Flutter (logique métier en Dart AOT), clé de chambre BLE Assa Abloy/Seos, MagicBand NFC, API ORE `ore-m.wdprapps.disney.com`.
- **Disney Cruise Line** — multi-runtime (Kotlin + Flutter + Unity) ; résolution d'hôtes à l'exécution via Vendomatic, passerelle à bord Megalodon, chat Room + XMPP/Openfire, bases Room chiffrées SQLCipher, court-circuit réseau à bord (HTTP 499).
- **Disneyland Paris** — application React Native / Expo (logique dans le bundle Hermes), GraphQL `api.disneylandparis.com`, DRS Dining, clé de chambre Allegion BLE, push géolocalisé Airship.

Chaque document inclut la table des intercepteurs et en-têtes dynamiques, les schémas des modèles de données, les réponses d'erreur (401/403/429/503…), les flux de bout en bout et les règles métier.

---

## Structure d'un parc

```
parks/<parc>/
├── <PARC>_API_SPEC.md        # endpoints, hôtes, auth, modèles
├── <PARC>_APP_INTERNALS.md   # architecture, flux, intercepteurs, modèles, règles métier
├── openapi.yaml              # contrat OpenAPI
├── diffs/                    # différences entre versions successives
└── app/src/main/java/        # source Java (donnée)
```

---

## Démarrage rapide — Disneyland Paris

```bash
cd parks/dlp
cp ../../.env.example .env        # renseigner DLP_DRS_API_KEY (clé non publiée)
python dining_scanner.py 2026-11-27 --popular          # horaires resto publics (sans compte)
python auth_manager.py login                            # OneID
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # créneaux DRS
```

Détails : [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## Principes

- **Appuyé sur le code** : chaque affirmation renvoie à une classe ou un fichier. Marqueurs : 🧵 code · 📦 config · 🧾 ressources · 🔍 inféré.
- **Endpoints publics uniquement** observés en direct (calendrier web, API DLP avec compte propre) ; le reste est déduit du code, sans appel aux endpoints protégés.
- **Aucun secret** : les clés tierces (Google, NewRelic, WeChat, Baidu, `x-api-key`, JWT…) sont systématiquement remplacées par `REDACTED_*` ou lues depuis `.env`. Les ressources binaires ne sont pas publiées.

---

## Clause de non-responsabilité

Projet technique **à but éducatif et d'interopérabilité**, non officiel et **sans affiliation** avec Disney. Toutes les marques appartiennent à **The Walt Disney Company**, **Euro Disney Associés S.C.A.** et **Oriental Land Co., Ltd.** Aucun identifiant, secret ni donnée personnelle n'est distribué. Pour un retrait : ouvrir une *issue*.

Cadre complet, marques, licence et limites : [`NOTICE.md`](./NOTICE.md).
