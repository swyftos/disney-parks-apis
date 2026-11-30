package com.adobe.marketing.mobile.lifecycle;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class u {
    private String a;
    private String b;
    private String c;
    private int d;
    private int e;
    private v f;

    u() {
    }

    Map<String, Object> a() {
        HashMap map = new HashMap();
        String str = this.a;
        if (str != null) {
            map.put("manufacturer", str);
        }
        String str2 = this.c;
        if (str2 != null) {
            map.put("model", str2);
        }
        String str3 = this.b;
        if (str3 != null) {
            map.put("modelNumber", str3);
        }
        int i = this.d;
        if (i > 0) {
            map.put("screenHeight", Integer.valueOf(i));
        }
        int i2 = this.e;
        if (i2 > 0) {
            map.put("screenWidth", Integer.valueOf(i2));
        }
        v vVar = this.f;
        if (vVar != null) {
            map.put("type", vVar.toString());
        }
        return map;
    }

    void b(String str) {
        this.a = str;
    }

    void c(String str) {
        this.c = str;
    }

    void d(String str) {
        this.b = str;
    }

    void e(int i) {
        this.d = i;
    }

    void f(int i) {
        this.e = i;
    }

    void g(v vVar) {
        this.f = vVar;
    }
}
