#!/usr/bin/env python3
"""
Shared Disney OneID (JGC v8) Authentication Helper
==================================================
Reusable base client for Disney Parks & Resorts that use registerdisney.go.com
(Disneyland Paris, Walt Disney World, Disneyland Resort, Aulani, DCL).
"""

import json
import ssl
import time
import urllib.error
import urllib.request
from typing import Any, Dict, Optional


class DisneyOneIDClient:
    """Lightweight OneID JGC v8 REST client parameterized by client_id."""

    BASE_URL = "https://registerdisney.go.com/jgc/v8/client"

    def __init__(self, client_id: str = "TPR-DLP.WEB-PROD"):
        self.client_id = client_id
        self.ssl_ctx = ssl.create_default_context()

    def refresh_token(self, refresh_token: str) -> Optional[Dict[str, Any]]:
        """Silently exchanges a 180-day refresh_token for a new token object."""
        url = f"{self.BASE_URL}/{self.client_id}/guest/refresh-auth"
        headers = {
            "Content-Type": "application/json",
            "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36",
            "Accept": "application/json",
        }
        req = urllib.request.Request(
            url,
            data=json.dumps({"refreshToken": refresh_token}).encode("utf-8"),
            headers=headers,
            method="POST",
        )
        try:
            with urllib.request.urlopen(req, context=self.ssl_ctx, timeout=10) as res:
                if res.status == 200:
                    data = json.loads(res.read().decode("utf-8"))
                    return data.get("data", {}).get("token", {})
        except urllib.error.HTTPError as e:
            raise RuntimeError(f"OneID refresh HTTP {e.code}: {e.read().decode('utf-8', errors='ignore')[:200]}")
        return None

    def get_guest_profile(self, access_token: str, swid: str) -> Dict[str, Any]:
        """Fetches the guest profile from /guest/{swid} using an active Bearer token."""
        url = f"{self.BASE_URL}/{self.client_id}/guest/{swid}"
        headers = {
            "Authorization": f"BEARER {access_token}",
            "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36",
        }
        req = urllib.request.Request(url, headers=headers)
        with urllib.request.urlopen(req, context=self.ssl_ctx, timeout=10) as res:
            data = json.loads(res.read().decode("utf-8"))
            return data.get("data", {}).get("profile", {})

    @staticmethod
    def is_expired(exp: Optional[int], buffer_seconds: int = 60) -> bool:
        """Checks whether a millisecond or second epoch timestamp is expired."""
        if not exp:
            return True
        exp_ms = exp if exp > 10_000_000_000 else exp * 1000
        return exp_ms - (buffer_seconds * 1000) <= int(time.time() * 1000)
