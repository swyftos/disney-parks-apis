package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gk2 implements Closeable {
    public ax2 a;
    public int b;
    public final hc1 c;
    public final fz5 d;
    public ic2 e;
    public ha2 f;
    public int g;
    public boolean h;
    public p36 i;
    public p36 j;
    public long k;
    public boolean l;
    public boolean m;
    public volatile boolean n;

    public gk2(ax2 ax2Var, int i, hc1 hc1Var, fz5 fz5Var) {
        k22 k22Var = k22.a;
        this.f = ha2.HEADER;
        this.g = 5;
        this.j = new p36();
        this.l = false;
        this.m = false;
        this.n = false;
        this.a = ax2Var;
        this.e = k22Var;
        this.b = i;
        this.c = hc1Var;
        this.d = (fz5) gt0.a(fz5Var, "transportTracer");
    }

    public final void b() {
        if (this.l) {
            return;
        }
        this.l = true;
        while (!this.n && this.k > 0 && w()) {
            try {
                int i = cg1.a[this.f.ordinal()];
                if (i == 1) {
                    u();
                } else {
                    if (i != 2) {
                        throw new AssertionError("Invalid state: " + this.f);
                    }
                    q();
                    this.k--;
                }
            } catch (Throwable th) {
                this.l = false;
                throw th;
            }
        }
        if (this.n) {
            close();
            this.l = false;
        } else {
            if (this.m && this.j.c == 0) {
                close();
            }
            this.l = false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (n()) {
            return;
        }
        p36 p36Var = this.i;
        boolean z = p36Var != null && p36Var.c > 0;
        try {
            p36 p36Var2 = this.j;
            if (p36Var2 != null) {
                p36Var2.close();
            }
            p36 p36Var3 = this.i;
            if (p36Var3 != null) {
                p36Var3.close();
            }
            this.j = null;
            this.i = null;
            this.a.e(z);
        } catch (Throwable th) {
            this.j = null;
            this.i = null;
            throw th;
        }
    }

    public final boolean n() {
        return this.j == null;
    }

    public final void q() {
        InputStream spVar;
        for (d24 d24Var : this.c.a) {
            d24Var.getClass();
        }
        if (this.h) {
            ic2 ic2Var = this.e;
            if (ic2Var == k22.a) {
                throw lg2.n.e("Can't decode compressed gRPC message as compression not configured").d();
            }
            try {
                p36 p36Var = this.i;
                h00 h00Var = la0.a;
                spVar = new e02(ic2Var.b(new sp(p36Var)), this.b, this.c);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            hc1 hc1Var = this.c;
            int i = this.i.c;
            for (d24 d24Var2 : hc1Var.a) {
                d24Var2.getClass();
            }
            p36 p36Var2 = this.i;
            h00 h00Var2 = la0.a;
            spVar = new sp(p36Var2);
        }
        this.i.getClass();
        this.i = null;
        ax2 ax2Var = this.a;
        fq1 fq1Var = new fq1(spVar);
        ax2Var.getClass();
        ax2Var.k.c(fq1Var);
        this.f = ha2.HEADER;
        this.g = 5;
    }

    public final void u() {
        int iD = this.i.D();
        if ((iD & n36.LENSSTUDIO_MATERIALNODE_FAVORITE_FIELD_NUMBER) != 0) {
            throw lg2.n.e("gRPC frame header malformed: reserved bits not zero").d();
        }
        this.h = (iD & 1) != 0;
        p36 p36Var = this.i;
        p36Var.a(4);
        int iD2 = p36Var.D() | (p36Var.D() << 24) | (p36Var.D() << 16) | (p36Var.D() << 8);
        this.g = iD2;
        if (iD2 < 0 || iD2 > this.b) {
            lg2 lg2Var = lg2.l;
            Locale locale = Locale.US;
            throw lg2Var.e("gRPC message exceeds maximum size " + this.b + ": " + iD2).d();
        }
        for (d24 d24Var : this.c.a) {
            d24Var.getClass();
        }
        fz5 fz5Var = this.d;
        fz5Var.b.a();
        fz5Var.a.getClass();
        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.f = ha2.BODY;
    }

    public final boolean w() throws Throwable {
        Throwable th;
        int i = 0;
        try {
            if (this.i == null) {
                this.i = new p36();
            }
            int i2 = 0;
            while (true) {
                try {
                    int i3 = this.g - this.i.c;
                    if (i3 <= 0) {
                        if (i2 > 0) {
                            this.a.a(i2);
                            if (this.f == ha2.BODY) {
                                this.c.a();
                            }
                        }
                        return true;
                    }
                    int i4 = this.j.c;
                    if (i4 == 0) {
                        if (i2 > 0) {
                            this.a.a(i2);
                            if (this.f == ha2.BODY) {
                                this.c.a();
                            }
                        }
                        return false;
                    }
                    int iMin = Math.min(i3, i4);
                    i2 += iMin;
                    try {
                        this.i.P(this.j.n(iMin));
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    int i5 = i2;
                    th = th3;
                    i = i5;
                    Throwable th4 = th;
                    i2 = i;
                    th = th4;
                }
                if (i2 > 0) {
                    this.a.a(i2);
                    if (this.f == ha2.BODY) {
                        this.c.a();
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
