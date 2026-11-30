package com.snap.camerakit.internal;

import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e23 {
    public final Uri a;
    public final h21 b;
    public final ve c;
    public final a84 d;
    public final ff0 e;
    public volatile boolean g;
    public long i;
    public fi4 j;
    public m63 l;
    public boolean m;
    public final /* synthetic */ a84 n;
    public final rd f = new rd();
    public boolean h = true;
    public long k = -1;

    public e23(a84 a84Var, Uri uri, dv3 dv3Var, ve veVar, a84 a84Var2, ff0 ff0Var) {
        this.n = a84Var;
        this.a = uri;
        this.b = new h21(dv3Var);
        this.c = veVar;
        this.d = a84Var2;
        this.e = ff0Var;
        t66.a.getAndIncrement();
        this.j = a(0L);
    }

    public final fi4 a(long j) {
        Uri uri = this.a;
        this.n.getClass();
        Map map = a84.L;
        if (uri != null) {
            return new fi4(uri, 1, null, map, j, -1L, 6);
        }
        throw new IllegalStateException("The uri must be set.");
    }

    public final void b() {
        nq2 yp5Var;
        int i;
        int iA = 0;
        while (iA == 0 && !this.g) {
            try {
                long j = this.f.a;
                fi4 fi4VarA = a(j);
                this.j = fi4VarA;
                long jB = this.b.b(fi4VarA);
                this.k = jB;
                if (jB != -1) {
                    this.k = jB + j;
                }
                this.n.q = yr2.a(this.b.a.b());
                h21 h21Var = this.b;
                yr2 yr2Var = this.n.q;
                if (yr2Var == null || (i = yr2Var.f) == -1) {
                    yp5Var = h21Var;
                } else {
                    yp5Var = new yp5(h21Var, i, this);
                    a84 a84Var = this.n;
                    a84Var.getClass();
                    m63 m63VarE = a84Var.e(new an3(0, true));
                    this.l = m63VarE;
                    m63VarE.a(a84.M);
                }
                this.c.d(yp5Var, this.a, this.b.a.b(), j, this.k, this.d);
                if (this.n.q != null) {
                    this.c.b();
                }
                if (this.h) {
                    this.c.c(j, this.i);
                    this.h = false;
                }
                while (iA == 0 && !this.g) {
                    try {
                        this.e.a();
                        iA = this.c.a(this.f);
                        long jE = this.c.e();
                        if (jE > this.n.i + j) {
                            ff0 ff0Var = this.e;
                            synchronized (ff0Var) {
                                ff0Var.a = false;
                            }
                            a84 a84Var2 = this.n;
                            a84Var2.o.post(a84Var2.n);
                            j = jE;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iA == 1) {
                    iA = 0;
                } else if (this.c.e() != -1) {
                    this.f.a = this.c.e();
                }
                h21 h21Var2 = this.b;
                if (h21Var2 != null) {
                    try {
                        h21Var2.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Throwable th) {
                if (iA != 1 && this.c.e() != -1) {
                    this.f.a = this.c.e();
                }
                h21 h21Var3 = this.b;
                if (h21Var3 != null) {
                    try {
                        h21Var3.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        }
    }
}
