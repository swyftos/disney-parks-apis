package com.snap.camerakit.internal;

import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nk1 implements cc4 {
    public final wf1 a;
    public final zp1 b;
    public final long c;
    public final TimeUnit d;
    public final Set e;
    public final Set f;
    public final Set g;
    public final Set h;
    public final Set i;
    public final ba2 j;
    public final f64 k;
    public final et4 l = new et4(new rv(this));

    public nk1(wf1 wf1Var, zp1 zp1Var, long j, TimeUnit timeUnit, Set set, Set set2, Set set3, Set set4, Set set5, ba2 ba2Var, f64 f64Var) {
        this.a = wf1Var;
        this.b = zp1Var;
        this.c = j;
        this.d = timeUnit;
        this.e = set;
        this.f = set2;
        this.g = set3;
        this.h = set4;
        this.i = set5;
        this.j = ba2Var;
        this.k = f64Var;
    }

    public static final String b(nk1 nk1Var, rp3 rp3Var, Object obj, jg1 jg1Var) {
        nk1Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String str = rp3Var.b;
        vc0.i(str, "fullMethodName");
        byte[] bytes = str.getBytes(hn0.a);
        vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        byteArrayOutputStream.write(bytes);
        byteArrayOutputStream.write(o41.b(rp3Var.d.a(obj)));
        Iterator it = nk1Var.i.iterator();
        while (it.hasNext()) {
            String str2 = (String) jg1Var.d((hm0) it.next());
            if (str2 != null) {
                byte[] bytes2 = str2.getBytes(hn0.a);
                vc0.i(bytes2, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
            }
        }
        int i = un3.a;
        tb4 tb4Var = tb4.b;
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        tb4Var.getClass();
        int length = byteArray.length;
        gt0.d(0, length, byteArray.length);
        if (!(length >= 0)) {
            throw new IllegalArgumentException(yv3.a("expectedInputSize must be >= 0 but was %s", Integer.valueOf(length)));
        }
        String string = ((n14) tb4Var.a()).a(byteArray, 0, length).a().toString();
        vc0.i(string, "murmur3_128()\n          …)\n            .toString()");
        return string;
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        if (!this.f.contains(rp3Var) && ((rp3Var.a == xe3.UNARY && rp3Var.g) || this.e.contains(rp3Var))) {
            return new yf0(this, rp3Var, new ha1(this, rp3Var, m53Var.e(rp3Var, v41Var)));
        }
        nd0 nd0VarE = m53Var.e(rp3Var, v41Var);
        vc0.i(nd0VarE, "next.newCall(method, callOptions)");
        return nd0VarE;
    }
}
