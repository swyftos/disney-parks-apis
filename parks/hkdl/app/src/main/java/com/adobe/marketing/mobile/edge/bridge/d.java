package com.adobe.marketing.mobile.edge.bridge;

import ed.j;
import ed.k0;
import ed.t;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class d {
    static String a() {
        j jVarE = k0.f().e();
        if (jVarE == null) {
            return null;
        }
        String strB = jVarE.b();
        String strE = jVarE.e();
        String strV = jVarE.v();
        return String.format("%s%s%s", strB, !m.a(strE) ? String.format(" %s", strE) : "", m.a(strV) ? "" : String.format(" (%s)", strV));
    }

    static String b() {
        if (k0.f().a() != null) {
            return k0.f().a().d() == ed.c.BACKGROUND ? "background" : "foreground";
        }
        t.e("EdgeBridge", "EdgeBridgeProperties", "getCustomerPerspective - Unable to access platform services to retrieve foreground/background state. Defaulting customer perspective to foreground.", new Object[0]);
        return "foreground";
    }
}
