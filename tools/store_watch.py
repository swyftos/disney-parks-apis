"""Surveille Google Play et signale les nouvelles versions des apps des parcs.

Pour chaque app de tools/store_watch.json, lit la version publiée sur Google Play
et la compare à `known_version` (la version analysée dans le dépôt). Si la version
du store est plus récente, ouvre une issue GitHub (une seule par version).

Usage :
    python tools/store_watch.py            # vérifie et affiche (aucune issue)
    python tools/store_watch.py --issues   # ouvre aussi les issues (GITHUB_TOKEN + GITHUB_REPOSITORY requis)

Dépendance : google-play-scraper.
"""

from __future__ import annotations

import argparse
import json
import os
import re
import sys
import urllib.request
from datetime import datetime, timezone
from pathlib import Path

from google_play_scraper import app as play_app

CONFIG = Path(__file__).with_name("store_watch.json")
LABEL = "app-update"


def parse_version(v: str) -> tuple[int, ...] | None:
    nums = re.findall(r"\d+", v or "")
    return tuple(int(n) for n in nums) if nums else None


def is_newer(store: str, known: str) -> bool:
    s, k = parse_version(store), parse_version(known)
    if s is None or k is None:
        return False
    width = max(len(s), len(k))
    return s + (0,) * (width - len(s)) > k + (0,) * (width - len(k))


def fetch_store(package: str, country: str) -> dict:
    last_error = None
    for cc in dict.fromkeys([country, "us"]):
        try:
            info = play_app(package, lang="en", country=cc)
            return {"version": info.get("version") or "", "updated": info.get("updated"), "country": cc, "url": info.get("url")}
        except Exception as exc:  # app absente du store de ce pays, page modifiée…
            last_error = exc
    raise RuntimeError(f"{type(last_error).__name__}: {last_error}")


def github(method: str, path: str, body: dict | None = None):
    req = urllib.request.Request(
        f"https://api.github.com{path}",
        data=json.dumps(body).encode() if body is not None else None,
        method=method,
        headers={
            "Authorization": f"Bearer {os.environ['GITHUB_TOKEN']}",
            "Accept": "application/vnd.github+json",
            "X-GitHub-Api-Version": "2022-11-28",
            "User-Agent": "store-watch",
        },
    )
    with urllib.request.urlopen(req, timeout=30) as resp:
        return json.loads(resp.read() or b"null")


def existing_titles(repo: str) -> set[str]:
    titles, page = set(), 1
    while True:
        batch = github("GET", f"/repos/{repo}/issues?state=all&labels={LABEL}&per_page=100&page={page}")
        titles.update(i["title"] for i in batch)
        if len(batch) < 100:
            return titles
        page += 1


def issue_body(a: dict, store: dict) -> str:
    updated = ""
    if store.get("updated"):
        updated = datetime.fromtimestamp(store["updated"], tz=timezone.utc).strftime("%Y-%m-%d")
    return f"""Une nouvelle version de **{a['name']}** est publiée sur Google Play.

| | |
| --- | --- |
| Package | `{a['package']}` |
| Version analysée dans le dépôt | `{a['known_version']}` |
| Version sur Google Play ({store['country']}) | **`{store['version']}`** |
| Mise à jour du store | {updated or "inconnue"} |
| Fiche | https://play.google.com/store/apps/details?id={a['package']} |

## À faire
- [ ] Récupérer le XAPK de la nouvelle version (local `parks/{a['park']}/apk/`, et Releases)
- [ ] Décompiler DEX par DEX (`parks/{a['park']}/app/run_export.ps1`) et extraire les ressources (`tools/export_xapk_resources.py`)
- [ ] Contrôler les secrets avant de publier (pas de DEX, de `resources.arsc` ni de valeurs de clés)
- [ ] Mettre à jour la spec, les internals, `openapi.yaml`, le portail (`portal/src/data*.ts`)
- [ ] Mettre `known_version` à `{store['version']}` dans `tools/store_watch.json`

_Issue ouverte automatiquement par `.github/workflows/store-watch.yml`._
"""


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("--issues", action="store_true", help="ouvrir une issue GitHub par nouvelle version")
    args = ap.parse_args()
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")  # consoles Windows (cp1252)

    apps = json.loads(CONFIG.read_text(encoding="utf-8"))["apps"]
    rows, updates, failures = [], [], 0
    for a in apps:
        try:
            s = fetch_store(a["package"], a["country"])
        except Exception as exc:
            failures += 1
            rows.append(f"| {a['name']} | `{a['known_version']}` | — | ⚠️ lecture impossible ({exc}) |")
            continue
        if not parse_version(s["version"]):
            state = f"ℹ️ version non publiée par le store (« {s['version'] or 'vide'} »)"
        elif is_newer(s["version"], a["known_version"]):
            state = "🆕 **mise à jour disponible**"
            updates.append((a, s))
        else:
            state = "✅ à jour"
        rows.append(f"| {a['name']} | `{a['known_version']}` | `{s['version']}` ({s['country']}) | {state} |")

    report = "## Versions Google Play\n\n| App | Dépôt | Store | État |\n| --- | --- | --- | --- |\n" + "\n".join(rows) + "\n"
    print(report)
    if os.environ.get("GITHUB_STEP_SUMMARY"):
        with open(os.environ["GITHUB_STEP_SUMMARY"], "a", encoding="utf-8") as fh:
            fh.write(report)

    if args.issues and updates:
        repo = os.environ["GITHUB_REPOSITORY"]
        known = existing_titles(repo)
        for a, s in updates:
            title = f"Mise à jour : {a['name']} {s['version']} (dépôt : {a['known_version']})"
            if title in known:
                print(f"Issue déjà ouverte : {title}")
                continue
            issue = github("POST", f"/repos/{repo}/issues", {"title": title, "body": issue_body(a, s), "labels": [LABEL]})
            print(f"Issue créée : {issue['html_url']}")

    # Échec seulement si aucune app n'a pu être lue (scraper cassé, page Google modifiée…).
    return 1 if failures == len(apps) else 0


if __name__ == "__main__":
    sys.exit(main())
