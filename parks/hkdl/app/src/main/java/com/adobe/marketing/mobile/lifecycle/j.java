package com.adobe.marketing.mobile.lifecycle;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class j {
    static v a(ed.j.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar == ed.j.a.TABLET ? v.TABLET : v.MOBILE;
    }

    static x b(String str) {
        if (td.m.a(str) || !"application".equalsIgnoreCase(str)) {
            return null;
        }
        return x.APPLICATION;
    }
}
