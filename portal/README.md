# 🌐 Atlas — portail 3D Disney Parks

Explorateur **3D interactif** du reverse engineering des applications Disney Parks.
Une planète que l'on fait tourner pour choisir une destination, puis quatre
« mondes » 3D par application : architecture, API internes, code source décompilé
et implémentation. Ton bleu ciel, tout en WebGL (Three.js).

## Expérience

1. **Globe** — faites tourner la Terre, chaque destination est un marqueur par pays.
2. **Hub du parc** — la sphère de l'app au centre, reliée à 4 mondes à explorer.
   La version d'APK analysée et son état (vérifié en direct / indexé) sont toujours affichés.
3. **Les 4 mondes 3D :**
   - **Fonctionnement** — graphe d'architecture : chaque service relié aux autres
     (client → plateforme → services → stockage / SDK / natif). Cliquez un nœud pour son détail.
   - **API internes** — le client au centre, les endpoints en étoile, des **paquets animés**
     qui circulent sur les liens ; chaque endpoint indique méthode, hôte, statut et ce qu'il répond.
   - **Code source** — nuage de packages dimensionnés à l'**échelle réelle** (nombre de classes
     décompilées) ; un clic ouvre le package sur GitHub.
   - **Implémentation** — cartes de commandes/scripts à copier pour rejouer les preuves.
4. **Historique APK** — bouton version : APK 1 (indexée) ⇄ APK 2 (à importer) + chargement
   du diff dès qu'une nouvelle version est ajoutée.

## Stack

Vite · TypeScript · Three.js · three-globe · CSS2DRenderer (labels 3D cliquables).
Aucune donnée dynamique : tout est dérivé statiquement des artefacts du dépôt
(specs, internals DLP, source décompilée). Aucun secret, aucun endpoint appelé en direct.

## Lancer en local

```bash
cd portal
npm install
npm run dev      # http://localhost:5173
npm run build    # bundle de production → dist/
npm run preview  # sert dist/
```

## Déploiement

GitHub Pages via `.github/workflows/portal-pages.yml` (build + deploy à chaque push
sur `main` touchant `portal/`). Activer une fois : **Settings → Pages → Source =
GitHub Actions**. `base` relatif, le site fonctionne en racine comme sous
`/<repo>/`.

## Données

Modèle dans `src/data.ts` : 8 destinations (DLP, TDR, WDW, DLR, HKDL, SHDR, Aulani, DCL),
leurs graphes d'architecture, endpoints, distribution de packages (comptes réels) et commandes.
