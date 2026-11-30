#!/usr/bin/env python3
"""
SHDR — client de référence (protocole de signature de requête).

Reproduit EXACTEMENT la signature posée par
`com.disney.wdpro.httpclient.AuthenticationInterceptor` (code décompilé, v14.1) :

    timestamp = System.currentTimeMillis()
    SHDR_R    = random string, length 43..128, charset [A-Za-z0-9-._~]
    SHDR_V    = sha256hex("path=" + url.path + "&codeVerifier=" + SHDR_R + "&timestamp=" + timestamp)
    x-disney-ctoken = base64(guestAccessToken + "&SHDR_APP_Android&API_GW")   # requêtes invité seules

But : **documentation / référence** (comme le client Python de la spec DLP §7). Par défaut il
n'émet RIEN — il construit et imprime la requête signée (dry-run). N'émettre une requête réelle
(`--send`) que dans le respect des règles du programme (asset en scope, hors fenêtre de
maintenance, requête unique identifiée, pas de scan/automatisation). Aucun secret n'est embarqué :
le jeton invité et le chemin sont des paramètres.

Stdlib uniquement. Exécuter de préférence isolé :  python -I shdr_reference_client.py ...
"""
from __future__ import annotations

import argparse
import base64
import hashlib
import json
import secrets
import time
from urllib.parse import urlsplit

PROD_GATEWAY = "https://app.apigw.shanghaidisneyresort.com"
CHANNEL_CODE = "SHDR_APP_Android"
BUSINESS_CODE = "API_GW"
# charset du code verifier (chars "unreserved" d'une URL), cf. CodeVerifyUtil
_VERIFIER_CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~"


def random_code_verifier(min_len: int = 43, max_len: int = 128) -> str:
    """SHDR_R : chaîne aléatoire de longueur [min_len, max_len], charset unreserved."""
    length = secrets.randbelow(max_len - min_len + 1) + min_len
    return "".join(secrets.choice(_VERIFIER_CHARSET) for _ in range(length))


def verifier_string(path: str, code_verifier: str, timestamp: int) -> str:
    return f"path={path}&codeVerifier={code_verifier}&timestamp={timestamp}"


def sha256_hex(text: str) -> str:
    return hashlib.sha256(text.encode("utf-8")).hexdigest()


def ctoken(guest_access_token: str) -> str:
    """x-disney-ctoken = base64(token + '&SHDR_APP_Android&API_GW')."""
    raw = f"{guest_access_token}&{CHANNEL_CODE}&{BUSINESS_CODE}".encode("utf-8")
    return base64.b64encode(raw).decode("ascii")


def sign_headers(url: str, guest_access_token: str | None = None,
                 timestamp: int | None = None) -> dict[str, str]:
    """
    Calcule les headers de signature pour `url`.
    - guest_access_token=None  -> requête PUBLIQUE (withPublicAuthentication) : pas de ctoken.
    - guest_access_token=...    -> requête INVITÉ (withGuestAuthentication)  : + x-disney-ctoken.
    """
    path = urlsplit(url).path
    ts = timestamp if timestamp is not None else int(time.time() * 1000)
    shdr_r = random_code_verifier()
    shdr_v = sha256_hex(verifier_string(path, shdr_r, ts))
    headers = {
        "timestamp": str(ts),
        "SHDR_R": shdr_r,
        "SHDR_V": shdr_v,
        # headers WDPR constants usuels (SHDRDDPInterceptor / SHDRTokenDirectionInterceptor) :
        "x-ddp-version": "d",
        "X-Disney-Internal-SHDR-APIM": "true",
    }
    if guest_access_token:
        headers["x-disney-ctoken"] = ctoken(guest_access_token)
    return headers


def build_request(method: str, url: str, guest_access_token: str | None = None,
                  body: str | None = None) -> dict:
    headers = sign_headers(url, guest_access_token)
    if body is not None:
        headers["Content-Type"] = "application/json"
    return {"method": method.upper(), "url": url, "headers": headers, "body": body}


def _send(req: dict, bug_bounty_tag: str | None = None) -> None:
    """Émet réellement la requête (opt-in). Requête UNIQUE, pas de retry/scan."""
    import urllib.request  # import local : rien de réseau en dry-run

    url = req["url"]
    if not url.startswith("https://") or "shanghaidisneyresort.com" not in urlsplit(url).netloc:
        raise SystemExit("refus : --send limité à https://*.shanghaidisneyresort.com")
    headers = dict(req["headers"])
    if bug_bounty_tag:
        headers["X-Bug-Bounty"] = bug_bounty_tag
    data = req["body"].encode("utf-8") if req["body"] is not None else None
    r = urllib.request.Request(url, data=data, headers=headers, method=req["method"])
    with urllib.request.urlopen(r, timeout=30) as resp:  # noqa: S310 (https imposé ci-dessus)
        print(f"HTTP {resp.status}")
        print(resp.read(2000).decode("utf-8", "replace"))


def main() -> None:
    ap = argparse.ArgumentParser(description="SHDR request-signing reference client (dry-run par défaut).")
    ap.add_argument("url", help="URL complète (ex. https://app.apigw.shanghaidisneyresort.com/...).")
    ap.add_argument("-X", "--method", default="GET")
    ap.add_argument("--token", help="jeton d'accès invité (optionnel ; sinon requête publique).")
    ap.add_argument("--body", help="corps JSON brut (optionnel).")
    ap.add_argument("--send", action="store_true",
                    help="émettre réellement UNE requête (défaut: dry-run). À n'utiliser que selon les règles du programme.")
    ap.add_argument("--bug-bounty", help="valeur du header X-Bug-Bounty (identification) si --send.")
    args = ap.parse_args()

    req = build_request(args.method, args.url, args.token, args.body)
    print(json.dumps(req, indent=2, ensure_ascii=False))
    if args.send:
        print("--- envoi (requête unique) ---")
        _send(req, args.bug_bounty)
    else:
        print("--- dry-run : aucune requête émise (ajouter --send pour émettre) ---")


if __name__ == "__main__":
    main()
