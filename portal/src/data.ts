// Données du portail 3D « Atlas ». Tout est dérivé statiquement des artefacts
// documentés dans le dépôt (specs, internals DLP, source décompilée). Les
// graphes (nodes/links) sont logiques : le moteur 3D calcule les positions.

export type ViewId = "architecture" | "apis" | "source" | "implementation";

export type NodeKind =
  | "client"
  | "platform"
  | "service"
  | "sdk"
  | "store"
  | "native";

export type GraphNode = {
  id: string;
  label: string;
  kind: NodeKind;
  detail: string;
  /** Longer explanation: what this component does and why it matters. */
  purpose?: string;
  /** Concrete resources tied to it: classes, services, endpoints, stores. */
  resources?: string[];
};

export type GraphLink = { from: string; to: string; label?: string };

export type Endpoint = {
  group: string;
  method: string;
  path: string;
  host: string;
  status: "verified" | "protected" | "extracted";
  responds: string;
  /** What the endpoint is for, in plain terms. */
  purpose?: string;
  /** How it is called: auth, headers, signing, notable params. */
  how?: string;
};

export type SourcePkg = { path: string; count: number; role: string; detail?: string };

/** A third-party SDK / service the app relies on, and how to work with it. */
export type ExternalApi = {
  name: string;
  purpose: string;
  usage: string;
  /** false when the integration needs a credential the analyst must bring. */
  keyless?: boolean;
};

/** One step of the "run it at home" integration guide. */
export type ImplStep = { title: string; body: string; command?: string };

export type ApkRelease = {
  version: string;
  code?: string;
  indexed: boolean;
  note: string;
};

export type DocLink = { label: string; href: string };

export type Park = {
  id: "dlp" | "tdr" | "wdw" | "dlr" | "hkdl" | "shdr" | "aulani" | "dcl";
  shortName: string;
  name: string;
  location: string;
  country: string;
  lat: number;
  lng: number;
  version: string;
  packageId: string;
  accent: string;
  stack: string;
  status: "live" | "indexed";
  description: string;
  evidence: string;
  counts: { java: number; dex: number; endpoints: number };
  arch: { nodes: GraphNode[]; links: GraphLink[] };
  endpoints: Endpoint[];
  source: SourcePkg[];
  commands: Array<{ label: string; command: string }>;
  apks: ApkRelease[];
  docs: DocLink[];
  /** One-paragraph overview of how the app works end to end. */
  howItWorks?: string;
  /** Step-by-step guide to reproduce / integrate at home. */
  implementation?: ImplStep[];
  /** Third-party APIs/SDKs the app depends on, documented for integrators. */
  externalApis?: ExternalApi[];
};

const REPO = "https://github.com/swyftos/disney-parks-apis";

export const parks: Park[] = [
  // ───────────────────────────── DLP ─────────────────────────────
  {
    id: "dlp",
    shortName: "DLP",
    name: "Disneyland Paris",
    location: "Marne-la-Vallée, France",
    country: "France",
    lat: 48.8722,
    lng: 2.7758,
    version: "7.17.2",
    packageId: "fr.disneylandparis.android",
    accent: "#8fd2ff",
    stack: "React Native + Expo · SDK natifs",
    status: "live",
    description:
      "Point d'entrée du corpus : seule application vérifiée en direct, avec deux clients Python de référence (OneID + réservation restaurant DRS).",
    evidence:
      "Observé en direct avec un compte propre : OneID (Device Trust, refresh 180 j) et créneaux DRS. Aucun secret publié.",
    counts: { java: 0, dex: 0, endpoints: 8 },
    arch: {
      nodes: [
        { id: "app", label: "DLP App", kind: "client", detail: "fr.disneylandparis.android · React Native + Expo (Hermes)",
          purpose: "Application hybride React Native + Expo SDK 53 (bytecode Hermes) posée sur des SDK natifs. La donnée publique (horaires, temps d'attente) passe par GraphQL et WaitTimes ; le compte et la réservation passent par OneID + DRS.",
          resources: ["Moteur Hermes v96 (~53 751 fonctions)", "versionCode 1017172292 · minSdk 29 (Android 10+)", "Modules natifs : com.disney.id.android, com.urbanairship, com.appdynamics, com.allegion.accessblecredential"] },
        { id: "oneid", label: "OneID SDK", kind: "platform", detail: "com.disney.id.android — identité Disney",
          purpose: "Authentification centralisée Disney (Guest Controller JGC v8). L'AuthorizationInterceptor injecte « Authorization: BEARER <token> » (ou « APIKEY <key> ») et gère le cycle de vie des sessions.",
          resources: ["registerdisney.go.com/jgc/v8/client/", "AuthorizationInterceptor (BEARER / APIKEY)", "GuestHandler · Token · Session"] },
        { id: "gql", label: "GraphQL api.disneylandparis.com", kind: "service", detail: "Horaires & entités (vérifié en direct)",
          purpose: "API GraphQL centrale (POST /query) : horaires des parcs/spectacles (activitySchedules), catalogues d'entités (62 attractions, 105 restaurants, 2 parcs) et disponibilités restaurants — sans compte.",
          resources: ["POST api.disneylandparis.com/query", "Header x-application-id: mobile-app", "activitySchedules · activities · restaurantAvailabilities"] },
        { id: "wt", label: "WaitTimes", kind: "service", detail: "dlp-wt — temps d'attente temps réel (vérifié)",
          purpose: "Temps d'attente temps réel de toutes les attractions (standby, single rider, file virtuelle, Premier Access + tarif). Clé API fixe embarquée, sans compte ni jeton.",
          resources: ["GET dlp-wt.wdprapps.disney.com/prod/v1/waitTimes", "Clé x-api-key embarquée (non reproduite)", "Statuts OPERATING / DOWN / CLOSED / REFURBISHMENT"] },
        { id: "drs", label: "DRS Dining", kind: "service", detail: "dlp-is-sales-drs-book-dine — réservation (high-trust)",
          purpose: "Disney Reservation Service : dates et créneaux de table, réservation. Exige un jeton Bearer « high-trust » (AUTHZ_GUEST_SECURED_SESSION) ; une session non sécurisée renvoie FORBIDDEN_SCOPE.",
          resources: ["GET /v4/book-dine/availableDates/{market}", "POST /v4/book-dine/availabilities/{market}", "Clé x-api-key + Bearer high-trust (non reproduits)"] },
        { id: "ble", label: "Allegion BLE", kind: "native", detail: "Clé de chambre Bluetooth",
          purpose: "Transforme le téléphone en clé numérique BLE pour déverrouiller les chambres des hôtels Disney (Disneyland Hotel, New York - Art of Marvel, Newport Bay…).",
          resources: ["com.allegion.accessblecredential"] },
        { id: "push", label: "Airship", kind: "sdk", detail: "Push géolocalisé & messagerie",
          purpose: "Notifications push géolocalisées (arrivée au parc, rappels de file virtuelle) et messagerie in-app.",
          resources: ["com.urbanairship", "Clé embarquée — à ne pas réutiliser"] },
        { id: "apm", label: "AppDynamics", kind: "sdk", detail: "Télémétrie réseau (EUM)",
          purpose: "End User Monitoring : intercepte les requêtes OkHttp pour mesurer temps de réponse et anomalies réseau.",
          resources: ["com.appdynamics.eumagent.runtime"] },
        { id: "auth", label: "auth_manager.py", kind: "sdk", detail: "Client OneID de référence",
          purpose: "Client Python de référence : connexion OneID (Device Trust) et rafraîchissement de session (refresh 180 j).",
          resources: ["parks/dlp/auth_manager.py", "login · refresh"] },
        { id: "scan", label: "dining_scanner.py", kind: "sdk", detail: "Client DRS / horaires de référence",
          purpose: "Client Python de référence : horaires restaurants publics (GraphQL) et scan de créneaux DRS en direct avec un compte propre.",
          resources: ["parks/dlp/dining_scanner.py", "GraphQL horaires · DRS availabilities"] },
      ],
      links: [
        { from: "app", to: "oneid" },
        { from: "app", to: "gql" },
        { from: "app", to: "wt" },
        { from: "app", to: "push" },
        { from: "app", to: "apm" },
        { from: "app", to: "ble" },
        { from: "oneid", to: "drs", label: "Bearer high-trust" },
        { from: "auth", to: "oneid" },
        { from: "scan", to: "gql" },
        { from: "scan", to: "drs" },
      ],
    },
    endpoints: [
      { group: "WaitTimes", method: "GET", path: "/prod/v1/waitTimes", host: "dlp-wt.wdprapps.disney.com", status: "verified",
        responds: "Tableau des attractions : status, postedWaitMinutes, singleRider, premierAccess (prix)…",
        purpose: "Temps d'attente temps réel de tout le resort (la nuit, renvoie []).",
        how: "GET avec clé x-api-key fixe embarquée (non reproduite). Aucun compte ni Bearer. Vérifié en direct (HTTP 200)." },
      { group: "Horaires", method: "POST", path: "/query — activitySchedules", host: "api.disneylandparis.com", status: "verified",
        responds: "Horaires parcs (dont Extra Magic Hours), spectacles, parades, fermetures",
        purpose: "Horaires d'ouverture et créneaux par entité et par date.",
        how: "POST GraphQL, header x-application-id: mobile-app. Sans compte. Vérifié en direct." },
      { group: "Entités", method: "POST", path: "/query — activities", host: "api.disneylandparis.com", status: "verified",
        responds: "Catalogues : 62 attractions, 105 restaurants, 2 parcs + coordonnées GPS",
        purpose: "Référentiel des entités du resort (attraction / restaurant / themePark).",
        how: "POST GraphQL (queries attraction, restaurants, themeParks). Sans compte. Vérifié." },
      { group: "Restaurants", method: "POST", path: "/query — restaurantAvailabilities", host: "api.disneylandparis.com", status: "verified",
        responds: "État d'ouverture et plages de service (OPERATING / REFURBISHMENT / CLOSED)",
        purpose: "Disponibilité horaire des restaurants, sans réservation ni compte.",
        how: "POST GraphQL. Sans Bearer. Vérifié en direct." },
      { group: "OneID", method: "POST", path: "/jgc/v8/client/{clientId}/guest/login", host: "registerdisney.go.com", status: "protected",
        responds: "accessToken + refreshToken (Device Trust)",
        purpose: "Connexion au compte Disney (requise pour la réservation DRS).",
        how: "POST OneID JGC v8 ; l'AuthorizationInterceptor gère ensuite BEARER/APIKEY. Compte requis ; aucun jeton publié." },
      { group: "OneID", method: "POST", path: "/jgc/v8/client/{clientId}/guest/refresh-auth", host: "registerdisney.go.com", status: "protected",
        responds: "Session renouvelée (refresh 180 j)",
        purpose: "Rafraîchissement de session sans ressaisie.",
        how: "POST OneID avec le refreshToken. Compte requis." },
      { group: "DRS", method: "GET", path: "/prod/v4/book-dine/availableDates/{market}", host: "dlp-is-sales-drs-book-dine.wdprapps.disney.com", status: "protected",
        responds: "Dates où un restaurant a des créneaux",
        purpose: "Calendrier des dates réservables d'un restaurant.",
        how: "GET avec clé x-api-key + Bearer high-trust (AUTHZ_GUEST_SECURED_SESSION) — non reproduits. Session sécurisée requise." },
      { group: "DRS", method: "POST", path: "/prod/v4/book-dine/availabilities/{market}?scope=Restaurant", host: "dlp-is-sales-drs-book-dine.wdprapps.disney.com", status: "verified",
        responds: "Créneaux de table disponibles (vérifié avec un compte propre)",
        purpose: "Créneaux réservables pour un restaurant / date / nombre de couverts.",
        how: "POST JSON (restaurantId, date, partyMix). Clé x-api-key + Bearer high-trust (non reproduits). Vérifié en direct avec un compte propre." },
    ],
    source: [
      { path: "parks/dlp/auth_manager.py", count: 1, role: "Client OneID de référence (login, refresh, Device Trust)", detail: "Montre la connexion OneID JGC v8 et le refresh 180 j (Device Trust), prêt à réutiliser avec votre propre compte." },
      { path: "parks/dlp/dining_scanner.py", count: 1, role: "Scanner de créneaux DRS + horaires", detail: "Récupère les horaires restaurants publics (GraphQL) puis scanne les créneaux DRS en direct avec une session sécurisée." },
    ],
    commands: [
      { label: "Horaires resto publics (sans compte)", command: "python dining_scanner.py 2026-11-27 --popular" },
      { label: "Connexion OneID (Device Trust)", command: "python auth_manager.py login" },
      { label: "Créneaux DRS en direct", command: "python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2" },
    ],
    howItWorks:
      "L'app (React Native + Expo, moteur Hermes) sépare la donnée publique du compte : les horaires et entités passent par l'API GraphQL (api.disneylandparis.com/query, header x-application-id: mobile-app) et les temps d'attente par WaitTimes (dlp-wt, clé API fixe) — le tout sans compte. L'identité passe par le SDK OneID (registerdisney.go.com) dont l'AuthorizationInterceptor injecte le Bearer ; la réservation de restaurant (DRS) exige en plus une session « high-trust ». Des SDK natifs complètent l'app : clé de chambre BLE (Allegion), push géolocalisé (Airship), télémétrie (AppDynamics). Deux clients Python de référence rejouent OneID et DRS.",
    implementation: [
      { title: "Horaires & entités publics (GraphQL)", body: "Interroger api.disneylandparis.com/query avec le header x-application-id: mobile-app — aucun compte. Renvoie horaires, 62 attractions et 105 restaurants.", command: "python dining_scanner.py 2026-11-27 --popular" },
      { title: "Temps d'attente temps réel", body: "GET dlp-wt.wdprapps.disney.com/prod/v1/waitTimes avec la clé API fixe embarquée (à extraire de l'app vous-même) — sans compte.", command: "" },
      { title: "Connexion OneID (Device Trust)", body: "Le client de référence gère login + refresh 180 j. Utilisez VOTRE compte ; aucun jeton n'est fourni.", command: "python auth_manager.py login" },
      { title: "Créneaux DRS en direct", body: "Avec une session sécurisée (high-trust), scanner les créneaux d'un restaurant. Les clés DRS ne sont pas reproduites ici — utilisez les vôtres.", command: "python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2" },
    ],
    externalApis: [
      { name: "Airship", purpose: "Push géolocalisé et messagerie in-app.", usage: "SDK com.urbanairship. Nécessite votre propre clé Airship — ne jamais réutiliser la clé embarquée de l'app.", keyless: false },
      { name: "AppDynamics EUM", purpose: "Télémétrie réseau (temps de réponse, anomalies).", usage: "SDK com.appdynamics.eumagent.runtime. Clé d'application propre requise.", keyless: false },
      { name: "Allegion BLE (Seos)", purpose: "Clé de chambre d'hôtel par Bluetooth.", usage: "Module com.allegion.accessblecredential ; nécessite l'appairage hôtelier Disney — non reproductible hors séjour.", keyless: true },
      { name: "Akamai", purpose: "Edge, file d'attente (waiting room) et protection.", usage: "register.disneylandparis.com passe par Akamai Edge ; transparent côté client.", keyless: true },
    ],
    apks: [{ version: "7.17.2", indexed: true, note: "Vérifié en direct — client de référence fonctionnel" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/dlp/DISNEYLAND_PARIS_API_SPEC.md` },
      { label: "Clients Python", href: `${REPO}/tree/main/parks/dlp` },
    ],
  },

  // ───────────────────────────── TDR ─────────────────────────────
  {
    id: "tdr",
    shortName: "TDR",
    name: "Tokyo Disney Resort",
    location: "Urayasu, Chiba, Japon",
    country: "Japon",
    lat: 35.6329,
    lng: 139.8804,
    version: "3.12.3",
    packageId: "jp.tokyodisneyresort.portalapp",
    accent: "#ff9ec2",
    stack: "Natif (OLC)",
    status: "live",
    description:
      "Application exploitée par Oriental Land Co. (hors plateforme WDPR). Flux de démarrage (bootstrap) vérifié en direct.",
    evidence: "Pile Oriental Land / AWS indépendante (ni WDPRO ni OneID). 3 DEX, ~9 100 classes décompilées (jadx), 58 services d'API catalogués ; 10 endpoints confirmés en direct le 2026-11-27. Clés x-api-key embarquées non reproduites.",
    counts: { java: 0, dex: 0, endpoints: 12 },
    arch: {
      nodes: [
        { id: "app", label: "TDR Portal", kind: "client", detail: "jp.tokyodisneyresort.portalapp — natif Kotlin/Java (OLC)",
          purpose: "Application du portail Tokyo Disney Resort, exploitée par Oriental Land Co. sur une pile AWS indépendante — elle n'utilise ni WDPRO ni OneID. Toute la donnée passe par une API REST versionnée (rest/vN/…).",
          resources: ["3 DEX · ~9 100 classes (jadx)", "Base api-portal.tokyodisneyresort.jp", "58 services d'API catalogués"] },
        { id: "auth", label: "Auth 3 niveaux", kind: "platform", detail: "device → guest (cid) → user (token)",
          purpose: "Modèle d'authentification à 3 étages par en-têtes : enregistrement appareil (deviceId), identité invité (cid Cognito), puis session utilisateur. Pas de OneID ; un jeton disneyId existe pour certains appels.",
          resources: ["POST /rest/v1/devices → deviceId", "POST /rest/v1/guests → cid", "Headers X-PORTAL-DEVICE-ID · X-PORTAL-AUTH", "x-api-key embarquée (non reproduite)"] },
        { id: "parks", label: "Parks & Facilities", kind: "service", detail: "Horaires, conditions, temps d'attente (vérifié)",
          purpose: "Données publiques du parc : conditions (TDL/TDS), zones, calendriers, catalogue maître (~915 Ko) et temps d'attente en direct.",
          resources: ["GET /rest/v3/parks/conditions", "GET /rest/v7/facilities/conditions (standbyTime)", "GET /rest/v4/facilities"] },
        { id: "passes", label: "Pass & entrées", kind: "service", detail: "DPA · Priority Pass · Standby Pass · Entry Request",
          purpose: "Tout l'accès aux expériences : Disney Premier Access (payant), Priority Pass 40e anniversaire, Standby Pass, FastPass, et Entry Request (spectacles / rencontres).",
          resources: ["/rest/v5/premier-access/*", "/rest/v*/standby-pass/*", "/rest/v3/entry-request/*", "jeton ctoken requis"] },
        { id: "tickets", label: "Billets & séjour", kind: "service", detail: "Billets, Mobile Order, réservations, check-in hôtel",
          purpose: "Billetterie (QR, groupes, open tickets), Disney Mobile Order, historique de réservations et check-in en ligne des hôtels (clé de chambre).",
          resources: ["/rest/v7/tickets", "/rest/v1/mobile-order/*", "/rest/v6/onlinecheckin/*"] },
        { id: "photo", label: "Online Photo", kind: "service", detail: "Photos de ride, commandes, paiement",
          purpose: "Service photo : association de photos de ride, clés photo, commandes et paiement in-app.",
          resources: ["/rest/v2/photo/photos", "/rest/v1/photo/orders", "Google Play Billing"] },
        { id: "pay", label: "VeriTrans 4G", kind: "platform", detail: "Tokenisation carte bancaire",
          purpose: "Tokenisation de carte bancaire chez VeriTrans (prestataire japonais) : l'app n'envoie jamais le PAN en clair à OLC.",
          resources: ["POST 4gtoken (api3.veritrans.co.jp)", "/rest/v1/payments/creditcards"] },
        { id: "cdn", label: "CloudFront contents-portal", kind: "store", detail: "Médias, tuiles de carte, URLs signées",
          purpose: "Contenus statiques et médias servis par CloudFront via des URLs signées (cookie de signature) : tuiles de carte, animations, images de news.",
          resources: ["contents-portal.tokyodisneyresort.jp", "GET /rest/v1/signature/cookie", "limited/map-image/…"] },
        { id: "tel", label: "Analytics / logs", kind: "sdk", detail: "Télémétrie client",
          purpose: "Journalisation et analytics client (événements, logs généraux).",
          resources: ["POST /rest/v1/analytics", "POST /rest/v1/client/general-logs"] },
      ],
      links: [
        { from: "app", to: "auth", label: "au démarrage" },
        { from: "auth", to: "parks" },
        { from: "auth", to: "passes", label: "ctoken" },
        { from: "auth", to: "tickets" },
        { from: "auth", to: "photo" },
        { from: "app", to: "cdn" },
        { from: "tickets", to: "pay" },
        { from: "photo", to: "pay" },
        { from: "app", to: "tel" },
      ],
    },
    endpoints: [
      { group: "Bootstrap", method: "POST", path: "/rest/v1/devices", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "{ deviceId }",
        purpose: "Enregistrement de l'appareil — 1re étape de l'auth à 3 niveaux.",
        how: "POST avec x-api-key + en-têtes X-PORTAL-* (langue, OS, version, device). X-PORTAL-APP-VERSION doit être ≥ 3.12.6 (les versions antérieures renvoient error.invalidVersion). Vérifié en direct." },
      { group: "Bootstrap", method: "POST", path: "/rest/v1/guests", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "{ cid } (identifiant Cognito invité)",
        purpose: "Identité invité — 2e étape de l'auth.",
        how: "POST avec X-PORTAL-DEVICE-ID + X-PORTAL-AUTH = deviceId. Vérifié en direct." },
      { group: "Parks", method: "GET", path: "/rest/v3/parks/conditions", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "Horaires TDL/TDS, outsideParkOpenFlg, ticketSales (≈429 o)",
        purpose: "État et horaires des deux parcs.",
        how: "GET avec deviceId + cid dans les en-têtes X-PORTAL-*. Vérifié en direct." },
      { group: "Facilities", method: "GET", path: "/rest/v7/facilities/conditions", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "Temps d'attente en direct, operatingStatus, acceptation des pass (≈120 Ko)",
        purpose: "Temps d'attente et statut d'exploitation de toutes les installations.",
        how: "GET invité (deviceId + cid). ETag pour la mise en cache. Vérifié en direct." },
      { group: "Facilities", method: "GET", path: "/rest/v4/facilities", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "Catalogue maître : attractions, restaurants, boutiques, spectacles (≈915 Ko)",
        purpose: "Référentiel complet des installations du resort.",
        how: "GET invité. Vérifié en direct." },
      { group: "Parks", method: "GET", path: "/rest/v1/parks/calendars", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "Horaires d'ouverture et mentions spéciales TDL/TDS (≈81 Ko)",
        purpose: "Calendriers d'exploitation.",
        how: "GET invité. Vérifié en direct." },
      { group: "Content", method: "GET", path: "/rest/v4/news", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "Actualités + URLs CloudFront signées",
        purpose: "Fil d'actualités avec médias signés.",
        how: "GET invité ; les médias pointent vers contents-portal (URL signée). Vérifié en direct." },
      { group: "App", method: "GET", path: "/rest/v8/applications/master", host: "api-portal.tokyodisneyresort.jp", status: "verified",
        responds: "Textes et règles Standby Pass / app (≈4,5 Ko)",
        purpose: "Configuration maître de l'app.",
        how: "GET invité. Vérifié en direct." },
      { group: "Auth", method: "POST", path: "/rest/v4/authentications/login", host: "api-portal.tokyodisneyresort.jp", status: "protected",
        responds: "cognitoId, token, refreshToken, disneyIdAccessToken",
        purpose: "Connexion utilisateur (3e étage) pour les endpoints personnels.",
        how: "POST ; ensuite X-PORTAL-AUTH = cid:token, et Authorization: Bearer disneyId pour certains appels. Compte requis ; aucun jeton publié." },
      { group: "DPA", method: "POST", path: "/rest/v5/premier-access/available-facility/{parkType}", host: "api-portal.tokyodisneyresort.jp", status: "protected",
        responds: "Installations éligibles au Premier Access payant",
        purpose: "Disney Premier Access : disponibilité des coupe-files payants.",
        how: "POST signé par jeton ctoken (CtokenPremierAccessService). Session requise." },
      { group: "Standby Pass", method: "POST", path: "/rest/v1/standby-pass/{parkType}", host: "api-portal.tokyodisneyresort.jp", status: "extracted",
        responds: "Standby Pass disponibles",
        purpose: "Réservation de créneaux Standby Pass.",
        how: "POST ctoken (CtokenStandbyPassService) — extrait du code, non testé." },
      { group: "Paiement", method: "POST", path: "/4gtoken", host: "api3.veritrans.co.jp", status: "extracted",
        responds: "Jeton de carte bancaire (tokenisation)",
        purpose: "Tokenisation CB chez VeriTrans avant tout paiement — le PAN ne transite pas en clair par OLC.",
        how: "POST vers VeriTrans 4G (VeriTransService) — extrait du code, non testé." },
    ],
    source: [],
    commands: [
      { label: "Lire le catalogue des 58 services", command: "code parks/tdr/TDR_API_SPEC.md" },
    ],
    howItWorks:
      "TDR est sur une pile Oriental Land / AWS indépendante — ni WDPRO ni OneID. L'app s'amorce en 3 temps : POST /rest/v1/devices (deviceId), POST /rest/v1/guests (cid), puis les endpoints invités (horaires, temps d'attente, installations, news) avec les en-têtes X-PORTAL-DEVICE-ID + X-PORTAL-AUTH et une x-api-key embarquée. La connexion utilisateur (/rest/v4/authentications/login) ouvre les endpoints personnels (billets, pass, commande, check-in hôtel) signés par un jeton ctoken. Les paiements passent par VeriTrans (tokenisation CB) et les médias par CloudFront via des URLs signées. Attention : l'API exige une version d'app récente (≥ 3.12.6).",
    implementation: [
      { title: "Amorcer la session (device + guest)", body: "Rejouer POST /rest/v1/devices puis /rest/v1/guests avec vos propres en-têtes X-PORTAL-* et une x-api-key (à extraire de l'app vous-même). Utilisez X-PORTAL-APP-VERSION ≥ 3.12.6, sinon error.invalidVersion.", command: "" },
      { title: "Lire les données publiques du parc", body: "Avec deviceId + cid, interroger conditions, calendars, facilities et facilities/conditions (temps d'attente). Tous confirmés en direct.", command: "" },
      { title: "Explorer le catalogue de 58 services", body: "La spec liste chaque service décompilé (auth, pass, billets, photo, check-in, paiement) avec sa route — point de départ pour tout le reste.", command: "code parks/tdr/TDR_API_SPEC.md" },
      { title: "Endpoints personnels (compte requis)", body: "DPA, Standby Pass, billets et check-in exigent une session utilisateur + jeton ctoken. Utilisez VOTRE compte ; aucune clé ni jeton n'est fourni ici.", command: "" },
    ],
    externalApis: [
      { name: "VeriTrans 4G", purpose: "Tokenisation de carte bancaire (prestataire de paiement japonais).", usage: "POST api3.veritrans.co.jp/4gtoken. Nécessite votre propre marchand VeriTrans — ne jamais réutiliser les identifiants embarqués.", keyless: false },
      { name: "AWS API Gateway + CloudFront", purpose: "Hébergement de l'API et distribution des médias.", usage: "api-portal (API) et contents-portal (médias) ; les contenus sont servis via des URLs CloudFront signées.", keyless: true },
      { name: "Google Play Billing", purpose: "Achats in-app (commandes photo).", usage: "Facturation Play Store côté app ; nécessite votre propre configuration Play Console.", keyless: true },
    ],
    apks: [{ version: "3.12.3", indexed: true, note: "Vérifié en direct (API min. 3.12.6) · 58 services catalogués" }],
    docs: [{ label: "API spec", href: `${REPO}/blob/main/parks/tdr/TDR_API_SPEC.md` }],
  },

  // ───────────────────────────── WDW ─────────────────────────────
  {
    id: "wdw",
    shortName: "WDW",
    name: "Walt Disney World",
    location: "Lake Buena Vista, Floride",
    country: "États-Unis",
    lat: 28.3772,
    lng: -81.5707,
    version: "8.26.1",
    packageId: "com.disney.wdw.android",
    accent: "#ffcf72",
    stack: "WDPR natif + Flutter/DPEP",
    status: "indexed",
    description:
      "L'application la plus dense du corpus : Lightning Lane, file virtuelle, Mobile Order, MagicBand+, lentilles AR Snap. Documentée au niveau DLP.",
    evidence: "APK natif décompilé · intercepteurs OneID reconstruits · calendrier Web vérifié. Aucun secret publié (REDACTED_*).",
    counts: { java: 65431, dex: 37, endpoints: 7 },
    arch: {
      nodes: [
        { id: "app", label: "WDW App", kind: "client", detail: "com.disney.wdw.android — UI native + modules Flutter/DPEP" },
        { id: "http", label: "OAuthApiClient", kind: "platform", detail: "httpclient.x — pile réseau WDPR commune" },
        { id: "authint", label: "AuthorizationInterceptor", kind: "platform", detail: "Injecte Authorization: BEARER depuis OneID" },
        { id: "oneid", label: "OneID JGC v8", kind: "platform", detail: "registerdisney.go.com — identité Disney" },
        { id: "orion", label: "ma.orion (Lightning Lane)", kind: "service", detail: "Lightning Lane Multi / Single / Premier" },
        { id: "vq", label: "Virtual Queue", kind: "service", detail: "vqguest-svc — files virtuelles" },
        { id: "moo", label: "Mobile Order", kind: "service", detail: "moo.wdprapps — commande de restauration" },
        { id: "explorer", label: "Explorer / Tip Board", kind: "service", detail: "Destinations, calendrier, Tip Board" },
        { id: "room", label: "Room + Couchbase", kind: "store", detail: "11 bases Room + Couchbase Lite (sync)" },
        { id: "work", label: "WorkManager", kind: "native", detail: "15 Workers (sync, préchargement, push)" },
        { id: "hawkeye", label: "Hawkeye (MagicBand+)", kind: "native", detail: "BLE MagicBand+ — appairage et effets" },
        { id: "snap", label: "Snap CameraKit", kind: "sdk", detail: "Lentilles AR (6 377 classes décompilées)" },
        { id: "push", label: "FCM / Braze / Salesforce", kind: "sdk", detail: "Notifications et messagerie invité" },
      ],
      links: [
        { from: "app", to: "http" }, { from: "http", to: "authint" }, { from: "authint", to: "oneid", label: "BEARER" },
        { from: "http", to: "orion" }, { from: "http", to: "vq" }, { from: "http", to: "moo" }, { from: "http", to: "explorer" },
        { from: "app", to: "room" }, { from: "app", to: "work" }, { from: "work", to: "room" },
        { from: "app", to: "hawkeye" }, { from: "app", to: "snap" }, { from: "app", to: "push" },
      ],
    },
    endpoints: [
      { group: "Lightning Lane", method: "POST", path: "/orion/.../entitlements", host: "ma.orion (api.wdpro)", status: "protected", responds: "Attributions Lightning Lane (Multi/Single/Premier)" },
      { group: "Virtual Queue", method: "POST", path: "/application/v1/guest/getQueues", host: "vqguest-svc-wdw.wdprapps.disney.com", status: "extracted", responds: "État des files virtuelles" },
      { group: "Mobile Order", method: "POST", path: "/orders", host: "moo.wdprapps.disney.com", status: "extracted", responds: "Panier et commande restauration" },
      { group: "Explorer", method: "GET", path: "/explorer-service/destinations", host: "api.wdpro.disney.go.com", status: "protected", responds: "Destinations et entités du parc" },
      { group: "Tip Board", method: "GET", path: "/tipboard-vas/...", host: "disneyworld.disney.go.com", status: "protected", responds: "Attentes et expériences (accès contrôlé)" },
      { group: "Calendrier", method: "GET", path: "/calendar", host: "disneyworld.disney.go.com", status: "verified", responds: "Horaires jour / 5 jours (vérifié)" },
      { group: "OneID", method: "POST", path: "/jgc/v8/client/{id}/guest/login", host: "registerdisney.go.com", status: "protected", responds: "Jetons d'identité Disney" },
    ],
    source: [
      { path: "com/disney/wdpro", count: 26594, role: "Plateforme WDPR (réseau, nav aligator, features parc)" },
      { path: "com/snap/camerakit", count: 6377, role: "SDK AR Snap — lentilles" },
      { path: "com/google/android", count: 5843, role: "Google Play Services, ML, maps" },
      { path: "com/disney/id", count: 773, role: "OneID — identité Disney" },
      { path: "org/bouncycastle", count: 1276, role: "Crypto (TLS, signatures)" },
      { path: "com/assaabloy/mobilekeys", count: 490, role: "Clés mobiles (MagicBand/BLE)" },
      { path: "com/onetrust/otpublishers", count: 524, role: "Consentement / confidentialité" },
      { path: "apptentive/com/android", count: 442, role: "Feedback / enquêtes in-app" },
    ],
    commands: [
      { label: "Vérifier les endpoints publics", command: "python parks/wdw/tools/verify_endpoints.py --json" },
      { label: "Ouvrir le contrat OpenAPI", command: "code parks/wdw/openapi.yaml" },
    ],
    apks: [{ version: "8.26.1", code: "v8.26.1", indexed: true, note: "Dernière version analysée · 37 DEX conservés" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/wdw/WDW_API_SPEC.md` },
      { label: "Internals (DLP)", href: `${REPO}/pull/4` },
      { label: "Source décompilée", href: `${REPO}/tree/main/parks/wdw/app/src/main/java` },
    ],
  },

  // ───────────────────────────── DLR ─────────────────────────────
  {
    id: "dlr",
    shortName: "DLR",
    name: "Disneyland Resort",
    location: "Anaheim, Californie",
    country: "États-Unis",
    lat: 33.8121,
    lng: -117.919,
    version: "8.26.1",
    packageId: "com.disney.wdpro.dlr",
    accent: "#ff8e82",
    stack: "WDPR natif",
    status: "indexed",
    description:
      "Le jumeau californien de la plateforme 8.26 : Lightning Lane orion, FastPass, localisation, messagerie Salesforce. Documenté au niveau DLP.",
    evidence: "APK natif décompilé · iamessage identifié comme chat Salesforce (pas OneID) · coffre de jetons EncryptedSharedPreferences.",
    counts: { java: 63884, dex: 35, endpoints: 6 },
    arch: {
      nodes: [
        { id: "app", label: "DLR App", kind: "client", detail: "com.disney.wdpro.dlr — pile native WDPR" },
        { id: "http", label: "OAuthApiClient", kind: "platform", detail: "httpclient.x — pile réseau commune" },
        { id: "oneid", label: "OneID JGC v8", kind: "platform", detail: "AuthorizationInterceptor BEARER" },
        { id: "vault", label: "Token vault", kind: "store", detail: "EncryptedSharedPreferences — jetons chiffrés" },
        { id: "orion", label: "ma.orion (Lightning Lane)", kind: "service", detail: "Lightning Lane (pas l'ancien fastpass_lib)" },
        { id: "fp", label: "FastPass selection", kind: "service", detail: "selection-svcs.fastpass.disneyland" },
        { id: "mobile", label: "Mobile Service", kind: "service", detail: "api.wdpro — destinations" },
        { id: "loc", label: "Location", kind: "service", detail: "locationsvc-dlr.wdprapps — présence" },
        { id: "iam", label: "iamessage (Salesforce)", kind: "sdk", detail: "Chat invité Salesforce (et non OneID)" },
        { id: "snap", label: "Snap CameraKit", kind: "sdk", detail: "Lentilles AR (6 377 classes)" },
      ],
      links: [
        { from: "app", to: "http" }, { from: "http", to: "oneid", label: "BEARER" }, { from: "oneid", to: "vault" },
        { from: "http", to: "orion" }, { from: "http", to: "fp" }, { from: "http", to: "mobile" }, { from: "http", to: "loc" },
        { from: "app", to: "iam" }, { from: "app", to: "snap" },
      ],
    },
    endpoints: [
      { group: "Lightning Lane", method: "POST", path: "/orion/.../entitlements", host: "ma.orion (api.wdpro)", status: "protected", responds: "Attributions Lightning Lane" },
      { group: "FastPass", method: "POST", path: "/selection", host: "selection-svcs.fastpass.disneyland.disney.go.com", status: "extracted", responds: "Sélection d'expériences" },
      { group: "Mobile", method: "GET", path: "/mobile-service/destinations", host: "api.wdpro.disney.go.com", status: "protected", responds: "Destinations et entités" },
      { group: "Location", method: "POST", path: "/location", host: "locationsvc-dlr.wdprapps.disney.com", status: "extracted", responds: "Présence / géolocalisation" },
      { group: "Tip Board", method: "GET", path: "/tipboard-vas/...", host: "disneyland.disney.go.com", status: "protected", responds: "Attentes et expériences" },
      { group: "Calendrier", method: "GET", path: "/calendar", host: "disneyland.disney.go.com", status: "verified", responds: "Horaires (2 parcs identifiés, vérifié)" },
    ],
    source: [
      { path: "com/disney/wdpro", count: 25237, role: "Plateforme WDPR" },
      { path: "com/snap/camerakit", count: 6377, role: "SDK AR Snap" },
      { path: "com/google/android", count: 5843, role: "Google Play Services" },
      { path: "com/disney/id", count: 773, role: "OneID" },
      { path: "org/bouncycastle", count: 1276, role: "Crypto" },
      { path: "com/assaabloy/mobilekeys", count: 490, role: "Clés mobiles / BLE" },
      { path: "com/onetrust/otpublishers", count: 524, role: "Consentement" },
      { path: "apptentive/com/android", count: 442, role: "Feedback in-app" },
    ],
    commands: [
      { label: "Vérifier le calendrier", command: "python parks/dlr/tools/verify_endpoints.py --json" },
      { label: "Lire les requêtes publiques", command: "code parks/dlr/requests/public.http" },
    ],
    apks: [{ version: "8.26.1", indexed: true, note: "Dernière version analysée · 35 DEX conservés" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/dlr/DLR_API_SPEC.md` },
      { label: "Internals (DLP)", href: `${REPO}/pull/3` },
      { label: "Source décompilée", href: `${REPO}/tree/main/parks/dlr/app/src/main/java` },
    ],
  },

  // ───────────────────────────── HKDL ─────────────────────────────
  {
    id: "hkdl",
    shortName: "HKDL",
    name: "Hong Kong Disneyland",
    location: "Lantau, Hong Kong",
    country: "Hong Kong",
    lat: 22.313,
    lng: 114.0413,
    version: "8.26",
    packageId: "com.disney.hongkongdisneyland_goo",
    accent: "#ba9cff",
    stack: "WDPR + SDK Commerce + Unity AR",
    status: "indexed",
    description:
      "Plateforme Disney Parks greffée sur un SDK commerce propriétaire (hkdlcommercelib), de l'AR Unity/Vuforia et des cartes Baidu. Commerce UDS vérifié.",
    evidence: "APK natif décompilé · HKDLRetrofitManager / NetworkClient reconstruits · 476 produits commerce vérifiés (public). HKDLARConstants.API_KEY_NAME = nom d'en-tête, pas un secret.",
    counts: { java: 37730, dex: 18, endpoints: 11 },
    arch: {
      nodes: [
        { id: "app", label: "HKDL App", kind: "client", detail: "com.disney.hongkongdisneyland_goo",
          purpose: "Application mobile officielle de Hong Kong Disneyland : socle Disney Parks 8.26 greffé sur un SDK commerce propriétaire, de l'AR Unity/Vuforia et des cartes Baidu pour le marché régional.",
          resources: ["18 DEX · ~38 451 classes chargées (REA/JADX 0.7.1)", "minSdk 29 (Android 10+) · versionCode 82603", "default_config.json → environnement production, timeout 30 s"] },
        { id: "net", label: "NetworkClient", kind: "platform", detail: "createRequest — fabrique de requêtes",
          purpose: "Point de passage de toutes les requêtes : ajoute un conversationId aléatoire, un en-tête Cache-Control: no-cache et un User-Agent, peut activer un traitement Akamai, et transforme un jeton A2S fourni en « Bearer <token> ».",
          resources: ["NetworkClient.createRequest()", "AuthorizationInterceptor : BEARER + X_DISNEY_DEVICE_ID_HEADER", "Intercepteur User-Agent · Akamai optionnel"] },
        { id: "retro", label: "HKDLRetrofitManager", kind: "platform", detail: "Retrofit annoté par service",
          purpose: "Construit un client Retrofit par domaine à partir de HKDLCoreEnvironmentModel (hkdlBaseUrl, serviceBaseUrl, profileServiceBaseUrl, fastPassServiceUrl…). uds() et commonResource() pointent sur la base HKDL (www.hongkongdisneyland.com).",
          resources: ["HKDLRetrofitManager.uds() / commonResource()", "HKDLCoreEnvironmentModel (8+ URLs de services)", "ProductService · BasketService · MyPurchaseService · ProfileApiService"] },
        { id: "oneid", label: "GraphQL OneID", kind: "platform", detail: "Identité Disney via GraphQL",
          purpose: "Identité Disney (OneID JGC v8 + OAuth2) : orchestration GraphQL sur l'edge bamgrid, flux DSL, et services invité (login, register, refresh, OTP). Le BEARER est injecté dans les appels protégés.",
          resources: ["OrchestrationGraphService (/api/graphql/)", "GCService (guest/login, refresh-auth, otp…)", "IdentityProviderService (authorize, token, revoke)", "disney.api.edge.bamgrid.com"] },
        { id: "commerce", label: "hkdlcommercelib", kind: "service", detail: "SDK commerce propriétaire — a2sAccessToken",
          purpose: "SDK commerce maison : catalogue, panier, achats et objets de collection. Les routes protégées passent un jeton A2S (a2sAccessToken) transformé en Bearer par NetworkClient.",
          resources: ["ProductService (list, inventory)", "BasketService (POST /uds/svc/basket/)", "MyPurchaseService · ProfileApiService (collectables)"] },
        { id: "uds", label: "UDS Commerce", kind: "service", detail: "Catalogue + inventaire (vérifié : 476 produits)",
          purpose: "Back-end commerce UDS sur www.hongkongdisneyland.com — le seul hôte d'API HKDL confirmé par une réponse métier publique. Catalogue de ~476 produits mobiles (dont F&B) et stock par produit, en GET anonyme.",
          resources: ["GET /uds/svc/v2/products/?productChannel=MOBILE_APP (≈3 Mo)", "GET /uds/svc/products/{id}/inventory/", "Table facilityId↔productId embarquée (40 lieux)"] },
        { id: "profile", label: "Profile service", kind: "service", detail: "api.wdpro — profil visiteur",
          purpose: "Profil visiteur et objets de collection, servis par la plateforme WDPR (api.wdpro). Accès protégé (GraphQL / session).",
          resources: ["ProfileApiService (uds/svc/collectables/)", "profileServiceBaseUrl", "api.wdpro.disney.go.com"] },
        { id: "ar", label: "Unity / Vuforia / ARCore", kind: "native", detail: "Réalité augmentée (chasses, effets)",
          purpose: "Expériences de réalité augmentée via Unity + Vuforia + ARCore. Les assets AR sont servis par /ar-assets (base distincte, non-JSON).",
          resources: ["HKDLARConstants.API_KEY_NAME (nom d'en-tête, pas un secret)", "arApiBaseUrl / arCdnBaseUrl = /ar-assets", "assets/ar_environments.json"] },
        { id: "baidu", label: "Baidu Maps", kind: "sdk", detail: "Cartographie (build régional)",
          purpose: "Cartographie Baidu pour le marché chinois/régional (build goo). Nécessite une clé Baidu propre pour toute réutilisation.",
          resources: ["com/baidu/mapapi (379 classes)", "Clé API embarquée — à ne pas réutiliser"] },
        { id: "nr", label: "New Relic", kind: "sdk", detail: "Observabilité mobile",
          purpose: "Observabilité mobile (performances, erreurs, traces réseau) via l'agent New Relic. Jeton d'ingestion propre à l'app.",
          resources: ["com/newrelic/agent (379 classes)", "Jeton d'ingestion embarqué — à ne pas réutiliser"] },
      ],
      links: [
        { from: "app", to: "net" }, { from: "net", to: "retro" }, { from: "retro", to: "oneid", label: "GraphQL" },
        { from: "retro", to: "commerce" }, { from: "commerce", to: "uds", label: "a2sAccessToken" },
        { from: "retro", to: "profile" }, { from: "app", to: "ar" }, { from: "app", to: "baidu" }, { from: "app", to: "nr" },
      ],
    },
    endpoints: [
      { group: "Commerce", method: "GET", path: "/uds/svc/v2/products/?productChannel=MOBILE_APP", host: "www.hongkongdisneyland.com", status: "verified",
        responds: "Catalogue : ~476 produits mobiles (≈3 Mo) ; conversationId, data[], paging",
        purpose: "Catalogue commerce mobile complet : produits, prix, images, lieux de vente (dont F&B). Ce n'est pas un flux d'horaires ni de réservation resto.",
        how: "GET anonyme (sans compte, cookie ni jeton) sur hkdlBaseUrl. Accept: application/json. Vérifié en direct — HTTP 200 le 2026-11-28." },
      { group: "Commerce", method: "GET", path: "/uds/svc/products/{productId}/inventory/?skipDetails=true", host: "www.hongkongdisneyland.com", status: "verified",
        responds: "Disponibilité : available, salesProgram, resourceId, poiList",
        purpose: "Stock/disponibilité d'un produit du catalogue. Ne renseigne pas sur les temps d'attente des attractions.",
        how: "GET anonyme. productId provient de data[].productId du catalogue. Vérifié en direct — HTTP 200 le 2026-11-28." },
      { group: "Commerce", method: "POST", path: "/uds/svc/basket/", host: "www.hongkongdisneyland.com", status: "extracted",
        responds: "Panier commerce (création / mise à jour)",
        purpose: "Panier d'achat du SDK commerce.",
        how: "Extrait de BasketService — non testé. Requiert vraisemblablement une session + jeton A2S (Bearer)." },
      { group: "Commerce", method: "GET", path: "/uds/svc/my-purchase/", host: "www.hongkongdisneyland.com", status: "extracted",
        responds: "Historique d'achats de l'invité",
        purpose: "Achats passés rattachés au compte.",
        how: "Extrait de MyPurchaseService — non testé. Session requise." },
      { group: "Profil", method: "GET", path: "/uds/svc/collectables/", host: "www.hongkongdisneyland.com", status: "extracted",
        responds: "Objets de collection de l'invité",
        purpose: "Collectables liés au profil visiteur.",
        how: "Extrait de ProfileApiService — non testé. Session requise." },
      { group: "OneID", method: "POST", path: "/api/graphql/", host: "disney.api.edge.bamgrid.com", status: "protected",
        responds: "Orchestration d'identité (GraphQL)",
        purpose: "Identité Disney : orchestration des flux de connexion/inscription en GraphQL.",
        how: "POST/GET application/json sur l'edge bamgrid. AuthorizationInterceptor : BEARER + X_DISNEY_DEVICE_ID_HEADER." },
      { group: "OneID", method: "POST", path: "/jgc/v8/.../guest/login", host: "registerdisney.go.com", status: "protected",
        responds: "Jetons d'identité Disney (login invité)",
        purpose: "Connexion / inscription / rafraîchissement de session OneID.",
        how: "Extrait de GCService (guest/login, guest/register, guest/refresh-auth, otp/redeem…). Compte requis ; aucun jeton publié." },
      { group: "OneID", method: "POST", path: "/token", host: "registerdisney.go.com", status: "protected",
        responds: "Échange de jeton OAuth2",
        purpose: "Flux OAuth2 d'autorisation et de jetons.",
        how: "Extrait de IdentityProviderService (authorize, token, finish-authorize, migrate-token, revoke)." },
      { group: "Location", method: "POST", path: "/location-service/api/v1/location", host: "locationsvc-hkdl.wdprapps.disney.com", status: "extracted",
        responds: "Position / présence dans le parc",
        purpose: "Service de présence / géolocalisation.",
        how: "locationServicesBaseUrl déchiffré de la config production — non testé ; protégé." },
      { group: "Config", method: "GET", path: "/lists-service/configurations/MODEL_HKDL_MOBILE_SETTINGS/HKDL_Mobile_Settings_V1", host: "api.wdpro.disney.go.com", status: "protected",
        responds: "Configuration distante (remoteConfigurationUrl)",
        purpose: "Réglages mobiles pilotés serveur (feature flags, versions d'API).",
        how: "GET anonyme → HTTP 401 application/json (2026-11-28). Session requise." },
      { group: "Télémétrie", method: "POST", path: "/v5/log", host: "FEETService", status: "extracted",
        responds: "Journalisation d'événements applicatifs",
        purpose: "Télémétrie / journalisation interne.",
        how: "Extrait de FEETService — non testé." },
    ],
    source: [
      { path: "com/google/android", count: 5806, role: "Google Play Services", detail: "Localisation, ML Kit, cartes, auth — socle Android commun à tous les builds." },
      { path: "com/disney/wdpro", count: 5366, role: "Plateforme WDPR", detail: "Socle Disney Parks (réseau OAuthApiClient, navigation, modules parc) partagé avec WDW/DLR." },
      { path: "com/disney/id", count: 742, role: "OneID", detail: "Identité Disney : JGC v8, OAuth2, orchestration GraphQL, intercepteur BEARER." },
      { path: "com/disney/commerce", count: 668, role: "SDK commerce HKDL (a2s)", detail: "hkdlcommercelib : catalogue, panier, achats, collectables ; jeton A2S → Bearer." },
      { path: "com/fasterxml/jackson", count: 412, role: "Sérialisation JSON", detail: "Désérialisation des réponses API (catalogue, inventaire, profils)." },
      { path: "com/newrelic/agent", count: 379, role: "Observabilité New Relic", detail: "Agent mobile : performances, erreurs, traces réseau (jeton d'ingestion propre)." },
      { path: "com/baidu/mapapi", count: 379, role: "Cartes Baidu (régional)", detail: "SDK cartographie pour le build chinois/régional (clé propre requise)." },
      { path: "org/apache/tika", count: 365, role: "Détection de type de fichier", detail: "Détection MIME des médias téléchargés / assets." },
      { path: "com/onetrust/otpublishers", count: 524, role: "Consentement", detail: "Gestion du consentement / confidentialité (bannières de type RGPD)." },
    ],
    commands: [
      { label: "Tester le commerce public", command: "python parks/hkdl/tools/verify_endpoints.py --json" },
      { label: "Ouvrir le contrat OpenAPI", command: "code parks/hkdl/openapi.yaml" },
    ],
    howItWorks:
      "Au lancement, l'app sélectionne l'environnement production (default_config.json, timeout 30 s) puis déchiffre ses fichiers d'environnement (AES/GCM) pour obtenir les URLs de services. HKDLRetrofitManager construit un client Retrofit par domaine ; chaque requête passe par NetworkClient (conversationId, no-cache, User-Agent, Akamai optionnel) et l'AuthorizationInterceptor injecte le BEARER OneID. Le commerce (catalogue, stock) est servi par UDS sur www.hongkongdisneyland.com et répond en GET anonyme ; l'identité passe par OneID (GraphQL bamgrid + JGC v8) ; l'AR (Unity/Vuforia/ARCore) et les cartes Baidu complètent l'expérience régionale.",
    implementation: [
      { title: "Récupérer l'APK v8.26", body: "Télécharger hkdl.apk (versionCode 82603) et vérifier son SHA-256 (d0c958…f86621) avant toute analyse — on n'analyse que ce qu'on a authentifié.", command: "sha256sum hkdl.apk" },
      { title: "Charger dans JADX / REA", body: "Décompiler les 18 DEX (~38 451 classes) et repérer les interfaces Retrofit sous com.disney.commerce (ProductService, BasketService…) et com.disney.id (OneID).", command: "jadx -d out hkdl.apk" },
      { title: "Vérifier le commerce public", body: "Rejouer les 2 endpoints UDS vérifiés (catalogue + stock) sans compte. Le vérificateur borne chaque réponse à 8 Mo et chaque appel à 15 s, deux requêtes par exécution.", command: "python parks/hkdl/tools/verify_endpoints.py --json" },
      { title: "Lire les requêtes reproductibles", body: "Les requêtes HTTP prêtes à rejouer (catalogue, inventaire, appels négatifs) sont dans requests/public.http.", command: "code parks/hkdl/requests/public.http" },
      { title: "Mapper lieux ↔ produits", body: "La table embarquée _webc_store_hkdl_mobile_facility.json relie 40 facilityId (23 attractions, 15 spectacles, 2 POI) à des productId du catalogue — utile pour relier commerce et lieux." },
      { title: "Routes protégées (OneID, panier, profil)", body: "Les routes d'auth, de panier, d'achats et de profil sont extraites du code mais non testées : elles exigent une session / un compte propre. Aucun jeton réel n'est fourni — apportez le vôtre et ne réutilisez jamais une clé embarquée." },
    ],
    externalApis: [
      { name: "Baidu Maps", purpose: "Cartographie pour le build régional chinois.", usage: "SDK com.baidu.mapapi. Nécessite votre propre clé Baidu — ne jamais réutiliser la clé embarquée de l'app.", keyless: false },
      { name: "New Relic Mobile", purpose: "Observabilité : performances, erreurs, traces réseau.", usage: "Agent com.newrelic.agent. Fournissez votre propre jeton d'ingestion ; la clé embarquée ne doit pas être réutilisée.", keyless: false },
      { name: "Unity + Vuforia + ARCore", purpose: "Réalité augmentée (chasses, effets).", usage: "Moteur AR Unity/Vuforia ; assets servis par /ar-assets (base AR distincte, non-JSON). HKDLARConstants.API_KEY_NAME est un NOM d'en-tête, pas un secret.", keyless: true },
      { name: "Akamai", purpose: "Durcissement anti-bot et distribution (CDN) des requêtes.", usage: "Activé optionnellement par NetworkClient (traitement Akamai + en-têtes). Transparent côté client.", keyless: true },
      { name: "OneTrust", purpose: "Consentement et confidentialité (bannières).", usage: "SDK com.onetrust.otpublishers pour la gestion du consentement de type RGPD.", keyless: true },
    ],
    apks: [{ version: "8.26", indexed: true, note: "Dernière version analysée · 18 DEX conservés" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/hkdl/HKDL_API_SPEC.md` },
      { label: "Internals (DLP)", href: `${REPO}/pull/1` },
      { label: "Source décompilée", href: `${REPO}/tree/main/parks/hkdl/app/src/main/java` },
    ],
  },

  // ───────────────────────────── SHDR ─────────────────────────────
  {
    id: "shdr",
    shortName: "SHDR",
    name: "Shanghai Disney Resort",
    location: "Pudong, Shanghai",
    country: "Chine",
    lat: 31.1443,
    lng: 121.6577,
    version: "14.1",
    packageId: "com.disney.shanghaidisneyland_goo",
    accent: "#ff6f6f",
    stack: "WDPR natif · packé SecNeo/Bangcle",
    status: "indexed",
    description:
      "La plus singulière : packer SecNeo/Bangcle, signature de requête maison, anti-bot TigerTally, UI serveur Tangram/Glimmer, entrée FacialPass. Client de référence fourni.",
    evidence: "APK déballé statiquement (SecNeo). Seules ~4,5 k classes sont hors du conteneur chiffré : le reste reste packé (visible dans le graphe source).",
    counts: { java: 4485, dex: 0, endpoints: 5 },
    arch: {
      nodes: [
        { id: "app", label: "SHDR App", kind: "client", detail: "com.disney.shanghaidisneyland_goo (packé SecNeo)" },
        { id: "pack", label: "SecNeo / Bangcle", kind: "platform", detail: "Packer : la majorité du code reste chiffré à froid" },
        { id: "sign", label: "Signature SHDR_R/SHDR_V", kind: "platform", detail: "Signature de requête maison (sha256) + x-disney-ctoken" },
        { id: "tiger", label: "TigerTally", kind: "platform", detail: "Anti-bot / attestation d'appareil" },
        { id: "wdpr", label: "WDPR core", kind: "service", detail: "com.disney.wdpro — socle plateforme" },
        { id: "sdui", label: "Tangram / Glimmer", kind: "service", detail: "UI pilotée serveur (Server-Driven UI)" },
        { id: "face", label: "FacialPass (刷脸)", kind: "native", detail: "Entrée par reconnaissance faciale" },
        { id: "push", label: "JPush / Huawei", kind: "sdk", detail: "Notifications (fournisseurs chinois)" },
        { id: "baidu", label: "Baidu Maps", kind: "sdk", detail: "Cartographie" },
      ],
      links: [
        { from: "app", to: "pack" }, { from: "app", to: "sign" }, { from: "sign", to: "tiger" },
        { from: "sign", to: "wdpr", label: "x-disney-ctoken" }, { from: "wdpr", to: "sdui" },
        { from: "app", to: "face" }, { from: "app", to: "push" }, { from: "app", to: "baidu" },
      ],
    },
    endpoints: [
      { group: "Commerce", method: "POST", path: "/commerce/... (signé)", host: "api (Shanghai)", status: "extracted", responds: "Requêtes signées SHDR_R/SHDR_V + x-disney-ctoken" },
      { group: "SDUI", method: "GET", path: "/tangram/config", host: "api (Shanghai)", status: "extracted", responds: "Définition d'écran Server-Driven UI" },
      { group: "Attestation", method: "POST", path: "/tigertally/attest", host: "anti-bot", status: "extracted", responds: "Jeton d'attestation d'appareil" },
      { group: "OneID", method: "POST", path: "/guest/login", host: "registerdisney.go.com", status: "protected", responds: "Identité Disney" },
      { group: "Entry", method: "POST", path: "/facialpass/...", host: "entrée parc", status: "protected", responds: "Validation d'entrée faciale (protégé)" },
    ],
    source: [
      { path: "com/disney/wdpro", count: 4461, role: "Socle WDPR (seule partie hors conteneur packé)" },
      { path: "com/disney/shdr", count: 22, role: "Spécifique Shanghai (reste packé SecNeo)" },
      { path: "com/disney/shanghaidisneyland_goo", count: 2, role: "Point d'entrée applicatif" },
    ],
    commands: [
      { label: "Lire les internals (niveau DLP)", command: "code parks/shdr/SHDR_APP_INTERNALS.md" },
      { label: "Client de référence", command: "code parks/shdr/tools" },
    ],
    apks: [{ version: "14.1", indexed: true, note: "Déballé statiquement · majorité du code encore packé SecNeo" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/shdr/SHDR_API_SPEC.md` },
      { label: "Internals (DLP)", href: `${REPO}/blob/main/parks/shdr/SHDR_APP_INTERNALS.md` },
      { label: "Source déballée", href: `${REPO}/tree/main/parks/shdr/app/src/main/java` },
    ],
  },

  // ───────────────────────────── Aulani ─────────────────────────────
  {
    id: "aulani",
    shortName: "AUL",
    name: "Aulani Resort",
    location: "Ko Olina, Hawaï",
    country: "États-Unis",
    lat: 21.3399,
    lng: -158.123,
    version: "2.4.0",
    packageId: "com.disney.myaulanimobile_goo",
    accent: "#43d6b5",
    stack: "Flutter (Dart AOT) + Compose natif",
    status: "indexed",
    description:
      "Application de séjour hybride : UI native Jetpack Compose + modules Flutter (métier en libapp.so), clé de chambre BLE Assa Abloy/Seos, MagicBand NFC self-encode. 10 GET publics vérifiés.",
    evidence: "APK décompilé (côté Android/Compose) + snapshot Flutter AOT conservé. 73 routes Flutter extraites. Limites Dart documentées honnêtement.",
    counts: { java: 37580, dex: 8, endpoints: 10 },
    arch: {
      nodes: [
        { id: "app", label: "Aulani App", kind: "client", detail: "com.disney.myaulanimobile_goo" },
        { id: "compose", label: "UI Jetpack Compose", kind: "client", detail: "~15 k classes Compose (UI native)" },
        { id: "flutter", label: "Moteur Flutter", kind: "platform", detail: "libapp.so Dart AOT — logique métier" },
        { id: "ore", label: "ORE API", kind: "service", detail: "ore-m.wdprapps — resort + mobile order (vérifié)" },
        { id: "order", label: "Mobile Order", kind: "service", detail: "Config et points de vente (vérifié)" },
        { id: "oneid", label: "OneID", kind: "platform", detail: "Connexion et migration de compte" },
        { id: "seos", label: "Assa Abloy / Seos", kind: "native", detail: "Clé de chambre BLE (machine à états)" },
        { id: "nfc", label: "MagicBand NFC", kind: "native", detail: "Self-encode NFC" },
        { id: "adobe", label: "Adobe + FCM", kind: "sdk", detail: "Analytics Adobe + notifications" },
      ],
      links: [
        { from: "app", to: "compose" }, { from: "app", to: "flutter" }, { from: "flutter", to: "ore" },
        { from: "ore", to: "order" }, { from: "app", to: "oneid" }, { from: "app", to: "seos" },
        { from: "app", to: "nfc" }, { from: "app", to: "adobe" },
      ],
    },
    endpoints: [
      { group: "Resort", method: "GET", path: "/api/v1/resort/aulani/activities", host: "ore-m.wdprapps.disney.com", status: "verified", responds: "Activités et installations (vérifié)" },
      { group: "Resort", method: "GET", path: "/api/v1/resort/aulani/dashboard", host: "ore-m.wdprapps.disney.com", status: "verified", responds: "Dashboard séjour (vérifié)" },
      { group: "Resort", method: "GET", path: "/api/v1/resort/aulani/spa", host: "ore-m.wdprapps.disney.com", status: "verified", responds: "Spa (vérifié)" },
      { group: "Mobile Order", method: "GET", path: "/api/v1/mobileorder/config", host: "ore-m.wdprapps.disney.com", status: "verified", responds: "Configuration mobile order (vérifié)" },
      { group: "Mobile Order", method: "GET", path: "/api/v1/mobileorder/venues", host: "ore-m.wdprapps.disney.com", status: "verified", responds: "Points de vente (vérifié)" },
      { group: "OneID", method: "POST", path: "/guest/login", host: "registerdisney.go.com", status: "protected", responds: "Connexion / migration de compte" },
    ],
    source: [
      { path: "androidx/compose/material", count: 11711, role: "UI native Jetpack Compose (material)" },
      { path: "com/google/android", count: 3487, role: "Google Play Services" },
      { path: "androidx/compose/ui", count: 1508, role: "Primitives Compose UI" },
      { path: "com/disney/wdpro", count: 1392, role: "Socle WDPR (réduit)" },
      { path: "androidx/compose/foundation", count: 1240, role: "Compose foundation" },
      { path: "com/google/crypto", count: 904, role: "Tink — chiffrement" },
      { path: "com/adobe/marketing", count: 824, role: "Adobe Experience / Analytics" },
      { path: "org/bouncycastle", count: 1149, role: "Crypto (BLE / clés)" },
    ],
    commands: [
      { label: "Vérifier les 10 GET publics", command: "python parks/aulani/tools/verify_endpoints.py --json" },
      { label: "Inspecter les routes Flutter AOT", command: "code parks/aulani/decompiled/flutter_aot_routes.txt" },
    ],
    apks: [{ version: "2.4.0", indexed: true, note: "Côté Compose décompilé · snapshot Flutter AOT conservé" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/aulani/AULANI_API_SPEC.md` },
      { label: "Internals (DLP)", href: `${REPO}/pull/2` },
      { label: "Source décompilée", href: `${REPO}/tree/main/parks/aulani/app/src/main/java` },
    ],
  },

  // ───────────────────────────── DCL ─────────────────────────────
  {
    id: "dcl",
    shortName: "DCL",
    name: "Disney Cruise Line",
    location: "Flotte — port d'attache Port Canaveral",
    country: "En mer",
    lat: 28.4058,
    lng: -80.6111,
    version: "5.51.0",
    packageId: "com.disney.cruise.sept_goo",
    accent: "#4fb0e0",
    stack: "Multi-runtime : Kotlin + Flutter + Unity",
    status: "indexed",
    description:
      "Navigator multi-runtime : résolution d'hôtes à l'exécution via Vendomatic, passerelle à bord Megalodon, chat XMPP/Openfire, 15 bases Room SQLCipher, court-circuit réseau navire (HTTP 499).",
    evidence: "APK décompilé (27 158 classes). Le « Couchbase » supposé était un artefact d'aliasing jadx : le chat est Room + XMPP/Openfire. 37 endpoints Retrofit annotés réels.",
    counts: { java: 27158, dex: 0, endpoints: 9 },
    arch: {
      nodes: [
        { id: "app", label: "DCL Navigator", kind: "client", detail: "com.disney.cruise.sept_goo — Kotlin + Flutter + Unity" },
        { id: "vendo", label: "Vendomatic", kind: "platform", detail: "Résout les hôtes de microservices à l'exécution (/lists-service)" },
        { id: "oneid", label: "OneID", kind: "platform", detail: "registerdisney.go.com — identité" },
        { id: "mega", label: "Megalodon (dclm-*)", kind: "service", detail: "Passerelle à bord — hôtes résolus runtime" },
        { id: "folio", label: "Folio", kind: "service", detail: "Compte de bord (dépenses)" },
        { id: "vq", label: "Virtual Queue", kind: "service", detail: "Files de débarquement" },
        { id: "chat", label: "Chat XMPP", kind: "service", detail: "Smack + Openfire (pas Couchbase)" },
        { id: "rooms", label: "15 bases Room", kind: "store", detail: "SQLCipher — données chiffrées à bord" },
        { id: "ship", label: "ShipValidationInterceptor", kind: "native", detail: "HTTP 499 synthétique hors réseau navire" },
        { id: "unity", label: "Unity Quest Engine", kind: "native", detail: "AR / jeux de bord" },
        { id: "ujet", label: "UJET", kind: "sdk", detail: "Support client" },
      ],
      links: [
        { from: "app", to: "vendo", label: "bootstrap" }, { from: "app", to: "oneid" },
        { from: "vendo", to: "mega" }, { from: "mega", to: "folio" }, { from: "mega", to: "vq" }, { from: "mega", to: "chat" },
        { from: "chat", to: "rooms" }, { from: "folio", to: "rooms" }, { from: "mega", to: "ship" },
        { from: "app", to: "unity" }, { from: "app", to: "ujet" },
      ],
    },
    endpoints: [
      { group: "Vendomatic", method: "POST", path: "/token", host: "authorization.go.com", status: "extracted", responds: "Jeton de service (grant_type=assertion)" },
      { group: "Vendomatic", method: "GET", path: "/lists-service/configurations/{tpl}/{cfg}", host: "api.wdpro", status: "extracted", responds: "Hôtes/flags de microservices (runtime)" },
      { group: "OneID", method: "GET", path: "/guest/{swid}", host: "registerdisney.go.com", status: "protected", responds: "Profil invité" },
      { group: "OneID", method: "POST", path: "/guest/refresh-auth", host: "registerdisney.go.com", status: "protected", responds: "Renouvellement de session" },
      { group: "Onboard", method: "POST", path: "/authenticate", host: "Megalodon (dclm-*)", status: "protected", responds: "Login à bord → jetons + openfireToken + chatNumber" },
      { group: "Onboard", method: "GET", path: "/folio/orders", host: "Megalodon (dclm-*)", status: "protected", responds: "Compte de bord — 499 si hors réseau navire" },
      { group: "Onboard", method: "GET", path: "/virtual-queue/{queueName}", host: "Megalodon (dclm-*)", status: "protected", responds: "File virtuelle de débarquement" },
      { group: "Onboard", method: "GET", path: "/voyage/status", host: "Megalodon (dclm-*)", status: "extracted", responds: "Statut navire / heure de bord" },
      { group: "AR", method: "POST", path: "/events", host: "Unity Quest Engine", status: "protected", responds: "Événement AR" },
    ],
    source: [
      { path: "com/go/disney", count: 3197, role: "Namespace DCL (onboard / Navigator)" },
      { path: "com/google/android", count: 2464, role: "Google Play Services" },
      { path: "com/disney/wdpro", count: 1828, role: "Socle WDPR" },
      { path: "androidx/compose/ui", count: 1027, role: "UI Compose" },
      { path: "co/ujet/android", count: 873, role: "UJET — support client" },
      { path: "com/disney/cruise", count: 780, role: "Spécifique croisière" },
      { path: "org/jivesoftware/smackx", count: 721, role: "XMPP (Smack) — chat" },
      { path: "com/adobe/marketing", count: 670, role: "Adobe Analytics" },
      { path: "org/bouncycastle", count: 1017, role: "Crypto (SQLCipher / TLS)" },
    ],
    commands: [
      { label: "Lire les internals (niveau DLP)", command: "code parks/dcl/DCL_APP_INTERNALS.md" },
      { label: "Ouvrir le contrat OpenAPI", command: "code parks/dcl/openapi.yaml" },
    ],
    apks: [{ version: "5.51.0", code: "141000", indexed: true, note: "versionCode 141000 · 27 158 classes reconstruites" }],
    docs: [
      { label: "API spec", href: `${REPO}/blob/main/parks/dcl/DCL_API_SPEC.md` },
      { label: "Internals (DLP)", href: `${REPO}/pull/6` },
      { label: "OpenAPI", href: `${REPO}/blob/main/parks/dcl/openapi.yaml` },
    ],
  },
];

export const views: Array<{ id: ViewId; label: string; eyebrow: string; blurb: string }> = [
  { id: "architecture", label: "Fonctionnement", eyebrow: "01", blurb: "La carte vivante de l'app : chaque service relié aux autres." },
  { id: "apis", label: "API internes", eyebrow: "02", blurb: "Comment les endpoints communiquent et ce qu'ils répondent." },
  { id: "source", label: "Code source", eyebrow: "03", blurb: "Le code décompilé exploré par packages, à l'échelle réelle." },
  { id: "implementation", label: "Implémentation", eyebrow: "04", blurb: "Rejouer les preuves chez soi : scripts et clients." },
];
