package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
final class a {
    private final String a;
    private final MobilePrivacyStatus b;
    private final String c;

    a(Map<String, Object> map) {
        this.a = ae.b.q(map, "experienceCloud.org", null);
        String strQ = ae.b.q(map, "experienceCloud.server", "dpm.demdex.net");
        this.c = ae.m.a(strQ) ? "dpm.demdex.net" : strQ;
        this.b = MobilePrivacyStatus.fromString(ae.b.q(map, "global.privacy", b.a.getValue()));
    }

    boolean a() {
        return (ae.m.a(this.a) || this.b == MobilePrivacyStatus.OPT_OUT) ? false : true;
    }

    String b() {
        return this.c;
    }

    String c() {
        return this.a;
    }

    MobilePrivacyStatus d() {
        return this.b;
    }
}
