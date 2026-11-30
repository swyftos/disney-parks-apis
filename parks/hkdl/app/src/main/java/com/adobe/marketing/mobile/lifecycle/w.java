package com.adobe.marketing.mobile.lifecycle;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class w {
    private final String a = "XDMLifecycleEnvironment";
    private String b;
    private r c;
    private String d;
    private String e;
    private x f;

    w() {
    }

    Map<String, Object> a() {
        HashMap map = new HashMap();
        String str = this.b;
        if (str != null) {
            map.put("carrier", str);
        }
        r rVar = this.c;
        if (rVar != null) {
            map.put("_dc", rVar.b());
        }
        String str2 = this.d;
        if (str2 != null) {
            map.put("operatingSystem", str2);
        }
        String str3 = this.e;
        if (str3 != null) {
            map.put("operatingSystemVersion", str3);
        }
        x xVar = this.f;
        if (xVar != null) {
            map.put("type", xVar.toString());
        }
        return map;
    }

    void b(String str) {
        this.b = str;
    }

    void c(String str) {
        try {
            this.c = new r(str);
        } catch (IllegalArgumentException unused) {
            ed.t.f("Lifecycle", "XDMLifecycleEnvironment", "Language tag '%s' failed validation and will be dropped. Values for XDM field 'environment._dc.language' must conform to BCP 47.", str);
        }
    }

    void d(String str) {
        this.d = str;
    }

    void e(String str) {
        this.e = str;
    }

    void f(x xVar) {
        this.f = xVar;
    }
}
