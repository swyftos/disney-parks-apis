# Journal des mises à jour des applications

Suivi des nouvelles versions des apps des parcs et de ce qui change d'une version à l'autre.

- Les versions publiées sur Google Play sont surveillées chaque jour par [`tools/store_watch.py`](tools/store_watch.py) (workflow [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml)), qui ouvre une issue à chaque nouvelle version.
- Les différences entre deux versions sont produites par [`tools/apk_diff.py`](tools/apk_diff.py) et rangées dans `parks/<parc>/diffs/<ancienne>_to_<nouvelle>.md`.
- **Lecture des chiffres :** les apps sont obfusquées par R8, donc la plupart des classes sont renommées d'une version à l'autre. L'outil compte ces classes obfusquées **à part** : un gros total de fichiers « ajoutés/supprimés » ne veut pas dire un gros changement. Le signal fiable, ce sont les **routes**, les **hôtes** et les **classes nommées**.

---

## Décembre 2026

Quatre applications ont changé de version. Voici ce qui diffère entre l'ancienne et la nouvelle.

### 🇯🇵 Tokyo Disney Resort — 3.12.3 → 3.12.6

[Diff complet](parks/tdr/diffs/3.12.3_to_3.12.6.md) · 13 910 → 13 946 fichiers Java.

| | |
| --- | --- |
| **Route modifiée** | `GET rest/v8/applications/master` → **`GET rest/v9/applications/master`** (endpoint de configuration passé de v8 à v9) |
| **Hôte retiré** | `firebaseremoteconfig.googleapis.com` (Firebase Remote Config abandonné) |
| **Reste** | mises à jour de bibliothèques (Play Services, Firebase, Braze, media3, Glide, AppCompat) et renommage R8 |

> C'est la montée de l'API `applications/master` de v8 à v9 qui explique pourquoi l'API de production **refuse désormais les versions < 3.12.6** (`error.invalidVersion`). La 3.12.6 est donc la version à utiliser pour tout appel réel.

### 🇺🇸 Walt Disney World — 8.26.1 → 8.27

[Diff complet](parks/wdw/diffs/8.26.1_to_8.27.md) · 65 431 → 67 063 fichiers Java.

| | |
| --- | --- |
| **Routes Retrofit** | aucune route annotée ajoutée ou supprimée (WDW construit ses URL dynamiquement) |
| **Cœur `com/disney/wdpro`** | fort remaniement interne (beaucoup de classes modifiées) |
| **Hôtes** | les entrées listées (`apache.org`, `oracle.com`, `openxmlformats.org`…) sont des **namespaces XML** d'une bibliothèque, pas de vrais serveurs |

### 🇺🇸 Disneyland Resort — 8.26.1 → 8.27

[Diff complet](parks/dlr/diffs/8.26.1_to_8.27.md) · 63 884 → 65 904 fichiers Java.

| | |
| --- | --- |
| **Routes Retrofit** | aucune route annotée ajoutée ou supprimée |
| **Cœur `com/disney/wdpro`** | fort remaniement interne, comme WDW (plateforme WDPR partagée) |
| **Hôtes** | même bruit de namespaces XML que WDW |

> **Nuance sur le nombre de « modifiés » pour WDW et DLR :** ce total n'est pas un indicateur fiable du changement réel. Les **routes** et les **classes nommées ajoutées ou supprimées** le sont.

### 🚢 Disney Cruise Line — 5.51.0 → 5.52.0

[Diff complet](parks/dcl/diffs/5.51.0_to_5.52.0.md) · 28 662 → 28 388 fichiers Java.

| | |
| --- | --- |
| **Plateforme** | `minSdk` 30 → **34 (Android 14 requis)**, `targetSdk` 35 → 36, `versionCode` 141000 → 142000 |
| **Routes Retrofit** | aucune changée (25 → 25) ; aucun hôte modifié |
| **Gros du changement** | adaptation à Android 14 : classes de compatibilité d'API (shims `Api34`/`$$ExternalSyntheticApiModelOutline`) et relocalisation AndroidX `activity` → `view` ; mises à jour de bibliothèques (Compose, media3, Unity) |
| **Code métier** | `com/go/disney` et `com/disney/cruise` : évolutions modestes, aucun nouvel endpoint |

> La 5.52.0 relève le minimum à **Android 14** (`minSdk 34`). C'est aussi pourquoi elle est signalée « incompatible » sur un appareil ou un émulateur en Android 13 ou plus ancien.

---

*Les versions antérieures et la première documentation de chaque app sont décrites dans les `parks/<parc>/README.md`.*
