package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i03 {
    public boolean Y;
    public boolean Z;
    public long s;
    public float w;
    public int y;
    public final double[] a = new double[16];
    public final ha3 b = new ha3();
    public final t4 c = new t4();
    public final t4 d = new t4();
    public final t4 e = new t4();
    public final t4 f = new t4();
    public final t4 g = new t4();
    public final t4 h = new t4();
    public final t4 i = new t4();
    public final t4 j = new t4();
    public final t4 k = new t4();
    public final xg5 l = new xg5();
    public final xg5 m = new xg5();
    public final xg5 n = new xg5();
    public final xg5 o = new xg5();
    public final xg5 p = new xg5();
    public final xg5 q = new xg5();
    public final xg5 r = new xg5();
    public final xg5 t = new xg5();
    public double u = 0.0d;
    public double v = 0.0d;
    public boolean x = false;
    public boolean z = true;
    public final t4 A = new t4();
    public final t4 B = new t4();
    public final t4 C = new t4();
    public final t4 D = new t4();
    public final t4 E = new t4();
    public final t4 F = new t4();
    public final t4 G = new t4();
    public final xg5 H = new xg5();
    public final xg5 I = new xg5();
    public final xg5 J = new xg5();
    public final xg5 K = new xg5();
    public final xg5 L = new xg5();
    public final xg5 M = new xg5();
    public final xg5 N = new xg5();
    public final xg5 O = new xg5();
    public final t4 P = new t4();
    public final t4 Q = new t4();
    public final t4 R = new t4();
    public final t4 S = new t4();
    public final t4 T = new t4();
    public final t4 U = new t4();
    public final t4 V = new t4();
    public final t4 W = new t4();
    public final t4 X = new t4();

    public i03() {
        g();
    }

    public final synchronized void a(xg5 xg5Var) {
        try {
            this.m.c(xg5Var);
            double dA = this.m.a();
            double dAbs = Math.abs(dA - this.u);
            this.u = dA;
            double d = (this.v * 0.5d) + (dAbs * 0.5d);
            this.v = d;
            double dMin = Math.min(7.0d, ((d / 0.15d) * 6.25d) + 0.75d);
            double d2 = dMin * dMin;
            double[] dArr = this.h.a;
            dArr[8] = d2;
            dArr[4] = d2;
            dArr[0] = d2;
            if (this.Y) {
                t4 t4Var = this.c;
                xg5 xg5Var2 = this.l;
                t4.g(t4Var, this.q, this.n);
                this.b.b(this.W, this.n, this.m);
                this.b.a(this.W, xg5Var2);
                for (int i = 0; i < 3; i++) {
                    xg5 xg5Var3 = this.J;
                    xg5Var3.c = 0.0d;
                    xg5Var3.b = 0.0d;
                    xg5Var3.a = 0.0d;
                    if (i == 0) {
                        xg5Var3.a = 1.0E-7d;
                    } else if (i == 1) {
                        xg5Var3.b = 1.0E-7d;
                    } else {
                        xg5Var3.c = 1.0E-7d;
                    }
                    ha3.d(this.C, xg5Var3);
                    t4.j(this.C, this.c, this.D);
                    t4 t4Var2 = this.D;
                    xg5 xg5Var4 = this.H;
                    t4.g(t4Var2, this.q, this.n);
                    this.b.b(this.W, this.n, this.m);
                    this.b.a(this.W, xg5Var4);
                    xg5.f(this.l, this.H, this.I);
                    this.I.b(1.0E7d);
                    this.j.d(i, this.I);
                }
                this.j.l(this.E);
                t4.j(this.e, this.E, this.F);
                t4.j(this.j, this.F, this.G);
                t4.f(this.G, this.h, this.i);
                this.i.e(this.E);
                this.j.l(this.F);
                t4.j(this.F, this.E, this.G);
                t4.j(this.e, this.G, this.k);
                t4.g(this.k, this.l, this.p);
                t4.j(this.k, this.j, this.E);
                this.F.b();
                this.F.i(this.E);
                t4.j(this.F, this.e, this.E);
                this.e.k(this.E);
                ha3.d(this.d, this.p);
                t4 t4Var3 = this.d;
                t4 t4Var4 = this.c;
                t4.j(t4Var3, t4Var4, t4Var4);
                h();
            } else {
                this.b.b(this.c, this.q, this.m);
                this.Y = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(xg5 xg5Var, long j) {
        try {
            long j2 = this.s;
            if (j2 != 0) {
                float f = (j - j2) * 1.0E-9f;
                if (f > 0.04f) {
                    f = this.z ? this.w : 0.01f;
                } else if (this.x) {
                    this.w = (0.050000012f * f) + (this.w * 0.95f);
                    int i = this.y + 1;
                    this.y = i;
                    if (i > 10.0f) {
                        this.z = true;
                    }
                } else {
                    this.w = f;
                    this.y = 1;
                    this.x = true;
                }
                this.o.c(xg5Var);
                this.o.b(-f);
                ha3.d(this.d, this.o);
                this.A.k(this.c);
                t4.j(this.d, this.c, this.A);
                this.c.k(this.A);
                h();
                this.B.k(this.f);
                double d = f * f;
                double[] dArr = this.B.a;
                double d2 = dArr[0] * d;
                dArr[0] = d2;
                double d3 = dArr[1] * d;
                dArr[1] = d3;
                double d4 = dArr[2] * d;
                dArr[2] = d4;
                double d5 = dArr[3] * d;
                dArr[3] = d5;
                double d6 = dArr[4] * d;
                dArr[4] = d6;
                double d7 = dArr[5] * d;
                dArr[5] = d7;
                double d8 = dArr[6] * d;
                dArr[6] = d8;
                double d9 = dArr[7] * d;
                dArr[7] = d9;
                double d10 = dArr[8] * d;
                dArr[8] = d10;
                double[] dArr2 = this.e.a;
                dArr2[0] = dArr2[0] + d2;
                dArr2[1] = dArr2[1] + d3;
                dArr2[2] = dArr2[2] + d4;
                dArr2[3] = dArr2[3] + d5;
                dArr2[4] = dArr2[4] + d6;
                dArr2[5] = dArr2[5] + d7;
                dArr2[6] = dArr2[6] + d8;
                dArr2[7] = dArr2[7] + d9;
                dArr2[8] = dArr2[8] + d10;
            }
            this.s = j;
            this.t.c(xg5Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(float[] fArr) {
        try {
            if (this.Y) {
                xg5 xg5Var = this.m;
                double d = fArr[0];
                double d2 = fArr[1];
                double d3 = fArr[2];
                xg5Var.a = d;
                xg5Var.b = d2;
                xg5Var.c = d3;
                xg5Var.e();
                double[] dArr = this.c.a;
                double d4 = dArr[2];
                double d5 = dArr[5];
                double d6 = dArr[8];
                xg5 xg5Var2 = this.m;
                xg5 xg5Var3 = this.K;
                double d7 = xg5Var2.b;
                double d8 = xg5Var2.c;
                double d9 = xg5Var2.a;
                xg5Var3.a = (d7 * d6) - (d8 * d5);
                xg5Var3.b = (d8 * d4) - (d9 * d6);
                xg5Var3.c = (d9 * d5) - (d7 * d4);
                xg5Var3.e();
                xg5 xg5Var4 = this.L;
                double d10 = xg5Var3.c;
                double d11 = xg5Var3.b;
                double d12 = xg5Var3.a;
                xg5Var4.a = (d5 * d10) - (d6 * d11);
                xg5Var4.b = (d6 * d12) - (d10 * d4);
                xg5Var4.c = (d4 * d11) - (d5 * d12);
                xg5Var4.e();
                xg5 xg5Var5 = this.m;
                xg5Var5.getClass();
                xg5Var5.a = xg5Var4.a;
                xg5Var5.b = xg5Var4.b;
                xg5Var5.c = xg5Var4.c;
                if (this.Z) {
                    t4 t4Var = this.c;
                    xg5 xg5Var6 = this.l;
                    t4.g(t4Var, this.r, this.n);
                    this.b.b(this.X, this.n, this.m);
                    this.b.a(this.X, xg5Var6);
                    for (int i = 0; i < 3; i++) {
                        xg5 xg5Var7 = this.M;
                        xg5Var7.c = 0.0d;
                        xg5Var7.b = 0.0d;
                        xg5Var7.a = 0.0d;
                        if (i == 0) {
                            xg5Var7.a = 1.0E-7d;
                        } else if (i == 1) {
                            xg5Var7.b = 1.0E-7d;
                        } else {
                            xg5Var7.c = 1.0E-7d;
                        }
                        ha3.d(this.P, xg5Var7);
                        t4.j(this.P, this.c, this.Q);
                        t4 t4Var2 = this.Q;
                        xg5 xg5Var8 = this.N;
                        t4.g(t4Var2, this.r, this.n);
                        this.b.b(this.X, this.n, this.m);
                        this.b.a(this.X, xg5Var8);
                        xg5.f(this.l, this.N, this.O);
                        this.O.b(1.0E7d);
                        this.j.d(i, this.O);
                    }
                    this.j.l(this.R);
                    t4.j(this.e, this.R, this.S);
                    t4.j(this.j, this.S, this.T);
                    t4.f(this.T, this.g, this.i);
                    this.i.e(this.R);
                    this.j.l(this.S);
                    t4.j(this.S, this.R, this.T);
                    t4.j(this.e, this.T, this.k);
                    t4.g(this.k, this.l, this.p);
                    t4.j(this.k, this.j, this.R);
                    this.S.b();
                    this.S.i(this.R);
                    t4.j(this.S, this.e, this.R);
                    this.e.k(this.R);
                    ha3.d(this.d, this.p);
                    t4.j(this.d, this.c, this.R);
                    this.c.k(this.R);
                    h();
                } else {
                    t4 t4Var3 = this.c;
                    xg5 xg5Var9 = this.l;
                    t4.g(t4Var3, this.r, this.n);
                    this.b.b(this.X, this.n, this.m);
                    this.b.a(this.X, xg5Var9);
                    ha3.d(this.d, this.l);
                    t4.j(this.d, this.c, this.R);
                    this.c.k(this.R);
                    h();
                    this.Z = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized double[] d() {
        double[] dArr;
        try {
            t4 t4Var = this.c;
            for (int i = 0; i < 3; i++) {
                for (int i2 = 0; i2 < 3; i2++) {
                    this.a[(i2 * 4) + i] = t4Var.a(i, i2);
                }
            }
            dArr = this.a;
            dArr[11] = 0.0d;
            dArr[7] = 0.0d;
            dArr[3] = 0.0d;
            dArr[14] = 0.0d;
            dArr[13] = 0.0d;
            dArr[12] = 0.0d;
            dArr[15] = 1.0d;
        } catch (Throwable th) {
            throw th;
        }
        return dArr;
    }

    public final synchronized t4 e() {
        return this.c;
    }

    public final synchronized boolean f() {
        return this.Y;
    }

    public final synchronized void g() {
        this.s = 0L;
        this.c.b();
        this.d.b();
        this.e.h();
        double[] dArr = this.e.a;
        dArr[8] = 25.0d;
        dArr[4] = 25.0d;
        dArr[0] = 25.0d;
        this.f.h();
        double[] dArr2 = this.f.a;
        dArr2[8] = 1.0d;
        dArr2[4] = 1.0d;
        dArr2[0] = 1.0d;
        this.g.h();
        double[] dArr3 = this.g.a;
        dArr3[8] = 0.0625d;
        dArr3[4] = 0.0625d;
        dArr3[0] = 0.0625d;
        this.h.h();
        double[] dArr4 = this.h.a;
        dArr4[8] = 0.5625d;
        dArr4[4] = 0.5625d;
        dArr4[0] = 0.5625d;
        this.i.h();
        this.j.h();
        this.k.h();
        xg5 xg5Var = this.l;
        xg5Var.c = 0.0d;
        xg5Var.b = 0.0d;
        xg5Var.a = 0.0d;
        xg5 xg5Var2 = this.m;
        xg5Var2.c = 0.0d;
        xg5Var2.b = 0.0d;
        xg5Var2.a = 0.0d;
        xg5 xg5Var3 = this.n;
        xg5Var3.c = 0.0d;
        xg5Var3.b = 0.0d;
        xg5Var3.a = 0.0d;
        xg5 xg5Var4 = this.o;
        xg5Var4.c = 0.0d;
        xg5Var4.b = 0.0d;
        xg5Var4.a = 0.0d;
        xg5 xg5Var5 = this.p;
        xg5Var5.c = 0.0d;
        xg5Var5.b = 0.0d;
        xg5Var5.a = 0.0d;
        xg5 xg5Var6 = this.q;
        xg5Var6.a = 0.0d;
        xg5Var6.b = 0.0d;
        xg5Var6.c = 9.81d;
        xg5 xg5Var7 = this.r;
        xg5Var7.a = 0.0d;
        xg5Var7.b = 1.0d;
        xg5Var7.c = 0.0d;
        this.Y = false;
        this.Z = false;
    }

    public final void h() {
        this.d.l(this.U);
        t4.j(this.e, this.U, this.V);
        t4.j(this.d, this.V, this.e);
        this.d.b();
    }
}
