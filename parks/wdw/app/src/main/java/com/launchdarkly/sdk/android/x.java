package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDValue;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class x extends vf0.l implements xf0.g {
    x() {
    }

    @Override // xf0.g
    public LDValue a(xf0.c cVar) {
        return LDValue.c().b("connectTimeoutMillis", this.a).f("useReport", this.b).a();
    }

    @Override // xf0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public xf0.j b(xf0.c cVar) {
        cVar.a();
        HashMap map = new HashMap();
        map.put("Authorization", "api_key " + cVar.h());
        map.put("User-Agent", "AndroidClient/5.11.1");
        String strA = i1.a(cVar.e().a(), cVar.a());
        if (!strA.isEmpty()) {
            map.put("X-LaunchDarkly-Tags", strA);
        }
        String str = this.c;
        if (str != null) {
            if (this.d != null) {
                str = this.c + "/" + this.d;
            }
            map.put("X-LaunchDarkly-Wrapper", str);
        }
        return new xf0.j(this.a, map, null, this.b);
    }
}
