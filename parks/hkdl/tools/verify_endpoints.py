#!/usr/bin/env python3
"""Check HKDL public, read-only commerce endpoints using the Python standard library.

Run at most once per day: python parks/hkdl/tools/verify_endpoints.py [--json]
The product catalog is about 3 MB. No account, token, or purchase is involved.
"""

import argparse
import json
import sys
import urllib.error
import urllib.parse
import urllib.request
from datetime import datetime, timezone


BASE = "https://www.hongkongdisneyland.com"
MAX_BYTES = 8_000_000
HEADERS = {"Accept": "application/json", "User-Agent": "HKDL-API-Research/1.0"}


def get_json(path):
    request = urllib.request.Request(BASE + path, headers=HEADERS)
    try:
        with urllib.request.urlopen(request, timeout=15) as response:
            body = response.read(MAX_BYTES + 1)
            status = response.status
            content_type = response.headers.get("Content-Type", "")
    except urllib.error.HTTPError as error:
        return error.code, None, ["HTTP error"], ""
    except (urllib.error.URLError, TimeoutError, OSError) as error:
        return None, None, [f"{type(error).__name__}: {error}"], ""
    if len(body) > MAX_BYTES:
        return status, None, ["response exceeds 8 MB limit"], content_type
    if "json" not in content_type.lower():
        return status, None, ["unexpected content type"], content_type
    try:
        return status, json.loads(body), [], content_type
    except (json.JSONDecodeError, UnicodeDecodeError):
        return status, None, ["invalid JSON"], content_type


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--json", action="store_true", help="print machine-readable report")
    args = parser.parse_args()
    checks = []

    catalog_path = "/uds/svc/v2/products/?productChannel=MOBILE_APP"
    status, catalog, errors, content_type = get_json(catalog_path)
    items = catalog.get("data") if isinstance(catalog, dict) else None
    if status != 200:
        errors.append("expected HTTP 200")
    if not isinstance(items, list):
        errors.append("data must be an array")
    elif items and not isinstance(items[0], dict):
        errors.append("data[0] must be an object")
    elif items and not isinstance(items[0].get("productId"), str):
        errors.append("data[0].productId must be a string")
    checks.append({"name": "product catalog", "http": status, "content_type": content_type,
                   "count": len(items) if isinstance(items, list) else None, "problems": errors})

    if isinstance(items, list) and items and isinstance(items[0], dict) and isinstance(items[0].get("productId"), str):
        product_id = urllib.parse.quote(items[0]["productId"], safe="")
        inventory_path = f"/uds/svc/products/{product_id}/inventory/?skipDetails=true"
        status, inventory, errors, content_type = get_json(inventory_path)
        data = inventory.get("data") if isinstance(inventory, dict) else None
        if status != 200:
            errors.append("expected HTTP 200")
        if not isinstance(data, dict):
            errors.append("data must be an object")
        else:
            if data.get("productId") != items[0]["productId"]:
                errors.append("data.productId does not match request")
            if not isinstance(data.get("available"), bool):
                errors.append("data.available must be a boolean")
        checks.append({"name": "product inventory", "http": status, "content_type": content_type,
                       "problems": errors})
    else:
        checks.append({"name": "product inventory", "http": None, "content_type": "",
                       "problems": ["skipped: catalog has no usable productId"]})

    report = {"checked_at_utc": datetime.now(timezone.utc).isoformat(timespec="seconds"),
              "ok": all(not check["problems"] for check in checks), "results": checks}
    if args.json:
        print(json.dumps(report, indent=2))
    else:
        for check in checks:
            print(f"{'OK' if not check['problems'] else 'FAIL'} {check['name']}: HTTP {check['http']}"
                  + (f", {check['count']} products" if check.get("count") is not None else ""))
            for problem in check["problems"]:
                print(f"  - {problem}")
    return 0 if report["ok"] else 1


if __name__ == "__main__":
    sys.exit(main())
