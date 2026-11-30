package com.snap.camerakit.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z20 implements Closeable {
    public final w43 a;
    public final qj0 b;
    public final String c;
    public final int d;
    public final qo1 e;
    public final ff f;
    public final fn0 g;
    public final z20 h;
    public final z20 i;
    public final z20 j;
    public final long k;
    public final long l;
    public final ki5 m;

    public z20(w43 w43Var, qj0 qj0Var, String str, int i, qo1 qo1Var, ff ffVar, fn0 fn0Var, z20 z20Var, z20 z20Var2, z20 z20Var3, long j, long j2, ki5 ki5Var) {
        vc0.j(w43Var, "request");
        vc0.j(qj0Var, "protocol");
        vc0.j(str, "message");
        this.a = w43Var;
        this.b = qj0Var;
        this.c = str;
        this.d = i;
        this.e = qo1Var;
        this.f = ffVar;
        this.g = fn0Var;
        this.h = z20Var;
        this.i = z20Var2;
        this.j = z20Var3;
        this.k = j;
        this.l = j2;
        this.m = ki5Var;
    }

    public static String a(z20 z20Var, String str) {
        z20Var.getClass();
        String strD = z20Var.f.d(str);
        if (strD == null) {
            return null;
        }
        return strD;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        fn0 fn0Var = this.g;
        if (fn0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        bf3.o(fn0Var.q());
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.a + '}';
    }
}
