package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ok2 {
    public g43 a;
    public String b;
    public final qo5 c;
    public sp3 d;
    public final LinkedHashMap e;

    public ok2() {
        this.e = new LinkedHashMap();
        this.b = HybridContentServer.WebRequestMethodType.GET;
        this.c = new qo5();
    }

    public final ok2 a(String str) {
        vc0.j(str, "url");
        if (rn.r(str, "ws:", true)) {
            String strSubstring = str.substring(3);
            vc0.i(strSubstring, "this as java.lang.String).substring(startIndex)");
            str = "http:".concat(strSubstring);
        } else if (rn.r(str, "wss:", true)) {
            String strSubstring2 = str.substring(4);
            vc0.i(strSubstring2, "this as java.lang.String).substring(startIndex)");
            str = "https:".concat(strSubstring2);
        }
        vc0.j(str, "<this>");
        this.a = new y92().a(null, str).b();
        return this;
    }

    public final ok2 b(String str, sp3 sp3Var) {
        vc0.j(str, "method");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (sp3Var == null) {
            if (str.equals(HybridContentServer.WebRequestMethodType.POST) || str.equals(HybridContentServer.WebRequestMethodType.PUT) || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                throw new IllegalArgumentException(t74.a("method ", str, " must have a request body.").toString());
            }
        } else if (!rj2.a(str)) {
            throw new IllegalArgumentException(t74.a("method ", str, " must not have a request body.").toString());
        }
        this.b = str;
        this.d = sp3Var;
        return this;
    }

    public final w43 c() {
        Map mapUnmodifiableMap;
        g43 g43Var = this.a;
        if (g43Var == null) {
            throw new IllegalStateException("url == null");
        }
        String str = this.b;
        ff ffVarA = this.c.a();
        sp3 sp3Var = this.d;
        LinkedHashMap linkedHashMap = this.e;
        byte[] bArr = bf3.a;
        vc0.j(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = bi.a;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            vc0.i(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new w43(g43Var, str, ffVarA, sp3Var, mapUnmodifiableMap);
    }

    public ok2(w43 w43Var) {
        LinkedHashMap linkedHashMap;
        vc0.j(w43Var, "request");
        this.e = new LinkedHashMap();
        this.a = w43Var.a;
        this.b = w43Var.b;
        this.d = w43Var.d;
        if (w43Var.e.isEmpty()) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = new LinkedHashMap(w43Var.e);
        }
        this.e = linkedHashMap;
        this.c = w43Var.c.a();
    }
}
