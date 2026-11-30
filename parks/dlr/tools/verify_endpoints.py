#!/usr/bin/env python3
"""Vérifie les deux vues publiques du calendrier Web DLR, sans compte ni dépendance tierce.

Usage : python parks/dlr/tools/verify_endpoints.py [--json] [--date YYYY-MM-DD]
Une requête GET par vue ; délai de 12 secondes et réponse plafonnée à 2 MiB.
Code de sortie 0 si les deux réponses ont le schéma attendu, 1 sinon.
"""

import argparse
import json
import sys
import urllib.error
import urllib.request
from datetime import date, datetime, timezone

BASE = (
    "https://disneyland.disney.go.com/finder/api/v1/"
    "explorer-service/calendar/dlr/80008297;entityType=destination"
)
PARK_IDS = {
    "330339;entityType=theme-park",
    "336894;entityType=theme-park",
}
MAX_BYTES = 2_000_000


def check(view: str, target_date: date) -> dict:
    url = f"{BASE}/{target_date.isoformat()}/{view}/"
    result = {"view": view, "url": url, "http": None, "ok": False, "problems": []}
    request = urllib.request.Request(
        url,
        headers={"Accept": "application/json", "User-Agent": "Mozilla/5.0"},
        method="GET",
    )
    try:
        with urllib.request.urlopen(request, timeout=12) as response:
            result["http"] = response.status
            content_type = response.headers.get("Content-Type", "")
            result["content_type"] = content_type
            body = response.read(MAX_BYTES + 1)
    except urllib.error.HTTPError as error:
        result["http"] = error.code
        result["problems"].append(f"HTTP {error.code}")
        return result
    except Exception as error:
        result["problems"].append(f"{type(error).__name__}: {error}")
        return result

    if result["http"] != 200:
        result["problems"].append(f"HTTP {result['http']}")
    if not content_type.lower().startswith("application/json"):
        result["problems"].append(f"Content-Type inattendu : {content_type}")
    if len(body) > MAX_BYTES:
        result["problems"].append("Réponse supérieure à 2 MiB")
        return result
    try:
        payload = json.loads(body)
    except (UnicodeDecodeError, json.JSONDecodeError) as error:
        result["problems"].append(f"JSON invalide : {error}")
        return result
    if not isinstance(payload, dict):
        result["problems"].append("Racine JSON non objet")
        return result
    if payload.get("viewType") != view:
        result["problems"].append(f"viewType inattendu : {payload.get('viewType')!r}")
    locations = payload.get("locations")
    if not isinstance(locations, list):
        result["problems"].append("locations absent ou non tableau")
        return result
    result["location_count"] = len(locations)
    parks = {item.get("id") for item in locations if isinstance(item, dict)}
    missing = sorted(PARK_IDS - parks)
    if missing:
        result["problems"].append(f"Parcs absents : {missing}")
    for item in locations:
        if not isinstance(item, dict) or not isinstance(item.get("id"), str) or not isinstance(item.get("title"), str):
            result["problems"].append("Lieu sans id/title valide")
            break
        if not isinstance(item.get("schedules"), list):
            result["problems"].append(f"schedules non tableau pour {item['id']}")
            break
    result["ok"] = not result["problems"]
    return result


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--json", action="store_true", help="rapport JSON pour CI")
    parser.add_argument("--date", type=date.fromisoformat, default=datetime.now(timezone.utc).date(),
                        metavar="YYYY-MM-DD", help="date à vérifier (défaut : date UTC courante)")
    args = parser.parse_args()
    results = [check(view, args.date) for view in ("day", "five-day")]
    report = {
        "checked_at": datetime.now(timezone.utc).isoformat(timespec="seconds"),
        "date": args.date.isoformat(),
        "ok": all(item["ok"] for item in results),
        "results": results,
    }
    if args.json:
        print(json.dumps(report, ensure_ascii=False, indent=2))
    else:
        for item in results:
            print(f"[{'OK' if item['ok'] else 'FAIL'}] {item['view']}: "
                  f"HTTP {item['http']}, lieux={item.get('location_count', '?')}")
            for problem in item["problems"]:
                print(f"  - {problem}")
    return 0 if report["ok"] else 1


if __name__ == "__main__":
    sys.exit(main())
