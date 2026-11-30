package com.adobe.marketing.mobile.lifecycle;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class j {
    static v a(ld.j.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar == ld.j.a.TABLET ? v.TABLET : v.MOBILE;
    }

    static x b(String str) {
        if (ae.m.a(str) || !"application".equalsIgnoreCase(str)) {
            return null;
        }
        return x.APPLICATION;
    }
}
