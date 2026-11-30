package com.adobe.marketing.mobile.lifecycle;

import com.apptentive.android.sdk.Version;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class s {
    private final String a = "XDMLifecycleApplication";
    private t b;
    private String c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private r h;
    private String i;
    private int j;
    private String k;

    s() {
    }

    Map<String, Object> a() {
        HashMap map = new HashMap();
        String str = this.c;
        if (str != null) {
            map.put("id", str);
        }
        String str2 = this.i;
        if (str2 != null) {
            map.put("name", str2);
        }
        String str3 = this.k;
        if (str3 != null) {
            map.put(Version.TYPE, str3);
        }
        boolean z = this.d;
        if (z) {
            map.put("isClose", Boolean.valueOf(z));
        }
        boolean z2 = this.e;
        if (z2) {
            map.put("isInstall", Boolean.valueOf(z2));
        }
        boolean z3 = this.f;
        if (z3) {
            map.put("isLaunch", Boolean.valueOf(z3));
        }
        boolean z4 = this.g;
        if (z4) {
            map.put("isUpgrade", Boolean.valueOf(z4));
        }
        t tVar = this.b;
        if (tVar != null) {
            map.put("closeType", tVar.toString());
        }
        int i = this.j;
        if (i > 0) {
            map.put("sessionLength", Integer.valueOf(i));
        }
        r rVar = this.h;
        if (rVar != null) {
            map.put("_dc", rVar.b());
        }
        return map;
    }

    void b(t tVar) {
        this.b = tVar;
    }

    void c(String str) {
        this.c = str;
    }

    void d(boolean z) {
        this.d = z;
    }

    void e(boolean z) {
        this.e = z;
    }

    void f(boolean z) {
        this.f = z;
    }

    void g(boolean z) {
        this.g = z;
    }

    void h(String str) {
        try {
            this.h = new r(str);
        } catch (IllegalArgumentException unused) {
            ed.t.f("Lifecycle", "XDMLifecycleApplication", "Language tag '%s' failed validation and will be dropped. Values for XDM field 'application._dc.language' must conform to BCP 47.", str);
        }
    }

    void i(String str) {
        this.i = str;
    }

    void j(int i) {
        this.j = i;
    }

    void k(String str) {
        this.k = str;
    }
}
