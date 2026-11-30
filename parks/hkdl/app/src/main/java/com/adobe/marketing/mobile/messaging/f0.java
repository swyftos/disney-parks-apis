package com.adobe.marketing.mobile.messaging;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class f0 implements Serializable {
    final String a;
    final String b;
    final Map<String, Object> c;
    final String d;
    final String e;

    private f0(String str, String str2, Map<String, Object> map) {
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = td.b.q(map, "correlationID", "");
        Map mapV = td.b.v(Object.class, map, "activity", null);
        if (td.h.a(mapV)) {
            this.e = "";
        } else {
            this.e = td.b.q(mapV, "id", "");
        }
    }

    static f0 a(d0 d0Var) {
        if (d0Var == null) {
            return null;
        }
        try {
            return new f0(d0Var.h(), d0Var.f(), d0Var.g());
        } catch (Exception unused) {
            return null;
        }
    }
}
