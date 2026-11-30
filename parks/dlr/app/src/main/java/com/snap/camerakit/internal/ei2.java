package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ei2 implements b53 {
    public final yj3 a;

    public ei2(yj3 yj3Var) {
        vc0.j(yj3Var, "cookieJar");
        this.a = yj3Var;
    }

    @Override // com.snap.camerakit.internal.b53
    public final z20 a(b94 b94Var) {
        Map mapUnmodifiableMap;
        fn0 fn0Var;
        w43 w43Var = b94Var.e;
        new LinkedHashMap();
        g43 g43Var = w43Var.a;
        String str = w43Var.b;
        sp3 sp3Var = w43Var.d;
        LinkedHashMap linkedHashMap = w43Var.e.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(w43Var.e);
        qo5 qo5VarA = w43Var.c.a();
        sp3 sp3Var2 = w43Var.d;
        if (sp3Var2 != null) {
            long j = sp3Var2.a;
            if (j != -1) {
                String strValueOf = String.valueOf(j);
                vc0.j(strValueOf, "value");
                qo5VarA.c("Content-Length", strValueOf);
                qo5VarA.b("Transfer-Encoding");
            } else {
                qo5VarA.c("Transfer-Encoding", "chunked");
                qo5VarA.b("Content-Length");
            }
        }
        boolean z = false;
        if (w43Var.c.d("Host") == null) {
            String strJ = bf3.j(w43Var.a, false);
            vc0.j(strJ, "value");
            qo5VarA.c("Host", strJ);
        }
        if (w43Var.c.d("Connection") == null) {
            qo5VarA.c("Connection", "Keep-Alive");
        }
        if (w43Var.c.d("Accept-Encoding") == null && w43Var.c.d("Range") == null) {
            qo5VarA.c("Accept-Encoding", "gzip");
            z = true;
        }
        yj3 yj3Var = this.a;
        g43 g43Var2 = w43Var.a;
        yj3Var.getClass();
        vc0.j(g43Var2, "url");
        if (w43Var.c.d("User-Agent") == null) {
            qo5VarA.c("User-Agent", "okhttp/4.12.0");
        }
        if (g43Var == null) {
            throw new IllegalStateException("url == null");
        }
        ff ffVarA = qo5VarA.a();
        byte[] bArr = bf3.a;
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = bi.a;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            vc0.i(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        z20 z20VarA = b94Var.a(new w43(g43Var, str, ffVarA, sp3Var, mapUnmodifiableMap));
        r92.a(this.a, w43Var.a, z20VarA.f);
        qj0 qj0Var = z20VarA.b;
        int i = z20VarA.d;
        String str2 = z20VarA.c;
        qo1 qo1Var = z20VarA.e;
        qo5 qo5VarA2 = z20VarA.f.a();
        fn0 fn0Var2 = z20VarA.g;
        z20 z20Var = z20VarA.h;
        z20 z20Var2 = z20VarA.i;
        z20 z20Var3 = z20VarA.j;
        long j2 = z20VarA.k;
        long j3 = z20VarA.l;
        ki5 ki5Var = z20VarA.m;
        if (z && "gzip".equalsIgnoreCase(z20.a(z20VarA, "Content-Encoding")) && r92.b(z20VarA) && (fn0Var = z20VarA.g) != null) {
            ye yeVar = new ye(fn0Var.q());
            qo5 qo5VarA3 = z20VarA.f.a().b("Content-Encoding").b("Content-Length").a().a();
            z20.a(z20VarA, "Content-Type");
            hl4 hl4Var = new hl4(-1L, new t41(yeVar));
            qo5VarA2 = qo5VarA3;
            fn0Var2 = hl4Var;
        }
        if (i < 0) {
            throw new IllegalStateException(ue5.a(i, "code < 0: ").toString());
        }
        if (qj0Var == null) {
            throw new IllegalStateException("protocol == null");
        }
        if (str2 != null) {
            return new z20(w43Var, qj0Var, str2, i, qo1Var, qo5VarA2.a(), fn0Var2, z20Var, z20Var2, z20Var3, j2, j3, ki5Var);
        }
        throw new IllegalStateException("message == null");
    }
}
