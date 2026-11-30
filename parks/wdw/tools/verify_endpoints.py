#!/usr/bin/env python3
"""Verify the confirmed WDW public calendar views and one CDN resource.

Usage: python parks/wdw/tools/verify_endpoints.py [--json]
No external packages, account, or token are required.
"""

import argparse
import json
import sys
import urllib.error
import urllib.request
from datetime import date, datetime, timezone

URL = (
    "https://cdn1.parksmedia.wdprapps.disney.com/dam/wdpro-assets/avatars/"
    "avatar-mobile-square/RetAvatar_125x125_Anna.png?1623779601738"
)
CALENDAR_BASE = (
    "https://disneyworld.disney.go.com/finder/api/v1/explorer-service/"
    "calendar/wdw/80007798;entityType=destination"
)
PARK_IDS = {
    "80007944;entityType=theme-park",  # Magic Kingdom
    "80007838;entityType=theme-park",  # EPCOT
    "80007998;entityType=theme-park",  # Hollywood Studios
    "80007823;entityType=theme-park",  # Animal Kingdom
}


def verify_avatar():
    request = urllib.request.Request(URL, headers={"Accept": "image/*"})
    try:
        with urllib.request.urlopen(request, timeout=12) as response:
            status = response.status
            content_type = response.headers.get_content_type()
            prefix = response.read(3)
    except urllib.error.HTTPError as exc:
        return {"endpoint": "public.avatar", "http": exc.code, "ok": False,
                "problem": f"HTTP {exc.code}"}
    except (urllib.error.URLError, TimeoutError, OSError) as exc:
        return {"endpoint": "public.avatar", "http": None, "ok": False,
                "problem": str(exc)}

    problem = None
    if status != 200:
        problem = f"HTTP {status}"
    elif content_type != "image/jpeg":
        problem = f"unexpected content type: {content_type}"
    elif prefix != b"\xff\xd8\xff":
        problem = "response lacks JPEG signature"
    return {"endpoint": "public.avatar", "http": status, "content_type": content_type,
            "ok": problem is None,
            "problem": problem}


def verify_calendar(view: str, target_date: date) -> dict:
    url = f"{CALENDAR_BASE}/{target_date.isoformat()}/{view}/"
    result = {"endpoint": f"web.calendar.{view}", "http": None, "ok": False,
              "problem": None}
    request = urllib.request.Request(
        url, headers={"Accept": "application/json", "User-Agent": "Mozilla/5.0"})
    try:
        with urllib.request.urlopen(request, timeout=12) as response:
            result["http"] = response.status
            content_type = response.headers.get_content_type()
            body = response.read(2_000_001)
    except urllib.error.HTTPError as exc:
        result["http"] = exc.code
        result["problem"] = f"HTTP {exc.code}"
        return result
    except (urllib.error.URLError, TimeoutError, OSError) as exc:
        result["problem"] = str(exc)
        return result
    if len(body) > 2_000_000:
        result["problem"] = "response exceeds 2 MB"
        return result
    if result["http"] != 200 or content_type != "application/json":
        result["problem"] = f"HTTP {result['http']} / {content_type}"
        return result
    try:
        payload = json.loads(body)
    except (ValueError, UnicodeDecodeError) as exc:
        result["problem"] = f"invalid JSON: {exc}"
        return result
    if not isinstance(payload, dict) or payload.get("viewType") != view:
        result["problem"] = "unexpected calendar root or viewType"
        return result
    locations = payload.get("locations")
    if not isinstance(locations, list):
        result["problem"] = "locations is not an array"
        return result
    for item in locations:
        if not isinstance(item, dict):
            result["problem"] = "calendar location is not an object"
            return result
        if not isinstance(item.get("id"), str) or not isinstance(item.get("title"), str):
            result["problem"] = "calendar location lacks string id/title"
            return result
        if not isinstance(item.get("schedules"), list):
            result["problem"] = "calendar location schedules is not an array"
            return result
    found = {item.get("id") for item in locations if isinstance(item, dict)}
    if not PARK_IDS.issubset(found):
        result["problem"] = "one or more WDW theme parks missing"
        return result
    result["location_count"] = len(locations)
    result["content_type"] = content_type
    result["ok"] = True
    return result


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--json", action="store_true", help="print machine-readable report")
    parser.add_argument("--date", type=date.fromisoformat,
                        default=datetime.now(timezone.utc).date(),
                        help="calendar date (YYYY-MM-DD, default UTC today)")
    args = parser.parse_args()
    results = [verify_calendar(view, args.date) for view in ("day", "five-day")]
    results.append(verify_avatar())
    report = {"checked_at": datetime.now(timezone.utc).isoformat(timespec="seconds"),
              "date": args.date.isoformat(),
              "ok": all(result["ok"] for result in results), "results": results}
    if args.json:
        print(json.dumps(report))
    else:
        for result in results:
            print(f"{result['endpoint']}: {'OK' if result['ok'] else 'FAIL'} "
                  f"(HTTP {result['http']}, {result.get('content_type', 'unknown')})")
            if result["problem"]:
                print(result["problem"], file=sys.stderr)
    return 0 if report["ok"] else 1


if __name__ == "__main__":
    raise SystemExit(main())
