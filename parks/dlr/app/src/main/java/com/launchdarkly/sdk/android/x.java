package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.util.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class x extends ne0.l implements pe0.g {
    x() {
    }

    @Override // pe0.g
    public LDValue b(pe0.c cVar) {
        return LDValue.c().b("connectTimeoutMillis", this.a).f("useReport", this.b).a();
    }

    @Override // pe0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pe0.j a(pe0.c cVar) {
        cVar.a();
        HashMap map = new HashMap();
        map.put("Authorization", "api_key " + cVar.h());
        map.put(Constants.Network.USER_AGENT_HEADER, "AndroidClient/5.11.1");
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
        return new pe0.j(this.a, map, null, this.b);
    }
}
