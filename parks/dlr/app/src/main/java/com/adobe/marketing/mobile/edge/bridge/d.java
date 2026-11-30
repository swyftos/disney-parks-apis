package com.adobe.marketing.mobile.edge.bridge;

import ae.m;
import ld.j;
import ld.k0;
import ld.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class d {
    static String a() {
        j jVarE = k0.f().e();
        if (jVarE == null) {
            return null;
        }
        String strA = jVarE.a();
        String strE = jVarE.e();
        String strU = jVarE.u();
        return String.format("%s%s%s", strA, !m.a(strE) ? String.format(" %s", strE) : "", m.a(strU) ? "" : String.format(" (%s)", strU));
    }

    static String b() {
        if (k0.f().a() != null) {
            return k0.f().a().d() == ld.c.BACKGROUND ? "background" : "foreground";
        }
        t.e("EdgeBridge", "EdgeBridgeProperties", "getCustomerPerspective - Unable to access platform services to retrieve foreground/background state. Defaulting customer perspective to foreground.", new Object[0]);
        return "foreground";
    }
}
