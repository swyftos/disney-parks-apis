package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class a {
    private final String a;
    private final MobilePrivacyStatus b;
    private final String c;

    a(Map<String, Object> map) {
        this.a = td.b.q(map, "experienceCloud.org", null);
        String strQ = td.b.q(map, "experienceCloud.server", "dpm.demdex.net");
        this.c = td.m.a(strQ) ? "dpm.demdex.net" : strQ;
        this.b = MobilePrivacyStatus.fromString(td.b.q(map, "global.privacy", b.a.getValue()));
    }

    boolean a() {
        return (td.m.a(this.a) || this.b == MobilePrivacyStatus.OPT_OUT) ? false : true;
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
