#!/usr/bin/env python3
"""Verify Aulani's observed public JSON GET endpoints once each.

No account, token, mutation or raw response storage is involved.
Run sparingly: python tools/verify_endpoints.py [--json].
Exit 0 when all checked schemas pass, 1 otherwise.
"""

import argparse
import json
import sys
import urllib.error
import urllib.request
from datetime import datetime, timezone

BASE = "https://ore-m.wdprapps.disney.com"
HEADERS = {"Accept": "application/json", "User-Agent": "AulaniApp/2.4.0"}
CHECKS = (
    ("/api/v1/appconfig", dict, ("ConfigSettings",)),
    ("/api/v1/resort/aulani/activities", list, ()),
    ("/api/v1/resort/aulani/facilities", list, ()),
    ("/api/v1/resort/aulani/categories", dict, ("resortCategories",)),
    ("/api/v1/resort/aulani/dashboard", dict, ("dashboardWidgets",)),
    ("/api/v1/resort/aulani/feature-gate/app-permissions", list, ()),
    ("/api/v1/resort/aulani/prefs-disclosures", dict, ("tiles", "listItemSections")),
    ("/api/v1/resort/aulani/bookables/spa/landing", dict, ("title", "widgets")),
    ("/api/v1/mobileorder/config/aul", dict, ("mobileOrderEnabled", "configOverrides")),
    ("/api/v1/mobileorder/locations/aul", dict, ("siteCode", "locations")),
)
MAX_RESPONSE_BYTES = 10_000_000
FIELD_TYPES = {
    "/api/v1/appconfig": {"ConfigSettings": dict},
    "/api/v1/resort/aulani/categories": {"resortCategories": list},
    "/api/v1/resort/aulani/dashboard": {"dashboardWidgets": list},
    "/api/v1/resort/aulani/prefs-disclosures": {"tiles": list, "listItemSections": list},
    "/api/v1/resort/aulani/bookables/spa/landing": {"title": str, "widgets": list},
    "/api/v1/mobileorder/config/aul": {"mobileOrderEnabled": bool, "configOverrides": dict},
    "/api/v1/mobileorder/locations/aul": {"siteCode": str, "locations": list},
}


def check(path, expected_type, required_keys, timeout):
    request = urllib.request.Request(BASE + path, headers=HEADERS)
    try:
        with urllib.request.urlopen(request, timeout=timeout) as response:
            status = response.status
            content_type = response.headers.get("Content-Type", "")
            payload = response.read(MAX_RESPONSE_BYTES + 1)
    except urllib.error.HTTPError as error:
        return {"path": path, "status": error.code, "ok": False, "problem": "HTTP error"}
    except Exception as error:
        return {"path": path, "status": None, "ok": False,
                "problem": f"{type(error).__name__}: {error}"}

    problems = []
    if status != 200:
        problems.append(f"HTTP {status}")
    if "application/json" not in content_type.lower():
        problems.append(f"Content-Type {content_type!r}")
    if len(payload) > MAX_RESPONSE_BYTES:
        problems.append("response exceeds 10 MB")
        data = None
    else:
        try:
            data = json.loads(payload)
        except (ValueError, UnicodeDecodeError) as error:
            problems.append(f"invalid JSON: {error}")
            data = None
    if data is not None and not isinstance(data, expected_type):
        problems.append(f"expected {expected_type.__name__}, got {type(data).__name__}")
    if isinstance(data, dict):
        missing = [key for key in required_keys if key not in data]
        if missing:
            problems.append(f"missing keys: {missing}")
        for key, kind in FIELD_TYPES.get(path, {}).items():
            if key in data and not isinstance(data[key], kind):
                problems.append(f"{key} expected {kind.__name__}, got {type(data[key]).__name__}")
        for key in ("resortCategories", "dashboardWidgets", "tiles", "listItemSections",
                    "widgets", "locations"):
            value = data.get(key)
            if isinstance(value, list) and any(not isinstance(item, dict) for item in value):
                problems.append(f"{key} contains a non-object item")
    if isinstance(data, list) and any(not isinstance(item, dict) for item in data):
        problems.append("array contains a non-object item")
    return {"path": path, "status": status, "ok": not problems,
            "shape": type(data).__name__, "problem": "; ".join(problems) or None}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--json", action="store_true", help="Print machine-readable report")
    parser.add_argument("--timeout", type=float, default=15, help="Seconds per request")
    args = parser.parse_args()
    results = [check(path, kind, keys, args.timeout) for path, kind, keys in CHECKS]
    report = {"checked_at": datetime.now(timezone.utc).isoformat(timespec="seconds"),
              "ok": all(result["ok"] for result in results), "results": results}
    if args.json:
        print(json.dumps(report, ensure_ascii=False, indent=2))
    else:
        for result in results:
            print(f"{'OK' if result['ok'] else 'FAIL':4} {result['status']!s:>4} "
                  f"{result['path']} {result['problem'] or result.get('shape', '')}")
    return 0 if report["ok"] else 1


if __name__ == "__main__":
    sys.exit(main())
