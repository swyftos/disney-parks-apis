package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ha3 {
    public final xg5 a = new xg5();
    public final xg5 b = new xg5();
    public final xg5 c = new xg5();
    public final xg5 d = new xg5();
    public final xg5 e = new xg5();
    public final t4 f = new t4();
    public final t4 g = new t4();
    public final xg5 h = new xg5();
    public final xg5 i = new xg5();

    public static void c(xg5 xg5Var, double d, double d2, t4 t4Var) {
        double d3 = xg5Var.a;
        double d4 = d3 * d3;
        double d5 = xg5Var.b;
        double d6 = d5 * d5;
        double d7 = xg5Var.c;
        double d8 = d7 * d7;
        t4Var.c(1.0d - ((d6 + d8) * d2), 0, 0);
        t4Var.c(1.0d - ((d8 + d4) * d2), 1, 1);
        t4Var.c(1.0d - ((d4 + d6) * d2), 2, 2);
        double d9 = xg5Var.c * d;
        double d10 = xg5Var.a * d2 * xg5Var.b;
        t4Var.c(d10 - d9, 0, 1);
        t4Var.c(d10 + d9, 1, 0);
        double d11 = xg5Var.b * d;
        double d12 = xg5Var.a * d2 * xg5Var.c;
        t4Var.c(d12 + d11, 0, 2);
        t4Var.c(d12 - d11, 2, 0);
        double d13 = d * xg5Var.a;
        double d14 = xg5Var.b * d2 * xg5Var.c;
        t4Var.c(d14 - d13, 1, 2);
        t4Var.c(d14 + d13, 2, 1);
    }

    public static void d(t4 t4Var, xg5 xg5Var) {
        double dCos;
        double d;
        double d2;
        double d3 = xg5Var.a;
        double d4 = xg5Var.b;
        double d5 = (d4 * d4) + (d3 * d3);
        double d6 = xg5Var.c;
        double d7 = (d6 * d6) + d5;
        double dSqrt = Math.sqrt(d7);
        double d8 = 0.5d;
        if (d7 >= 1.0E-8d) {
            if (d7 < 1.0E-6d) {
                d8 = 0.5d - (0.0416666679084301d * d7);
                double d9 = d7 * 0.1666666716337204d;
                d2 = 1.0d - ((1.0d - d9) * d9);
            } else {
                double d10 = 1.0d / dSqrt;
                double dSin = Math.sin(dSqrt) * d10;
                dCos = d10 * (1.0d - Math.cos(dSqrt)) * d10;
                d = dSin;
            }
            c(xg5Var, d, dCos, t4Var);
        }
        d2 = 1.0d - (d7 * 0.1666666716337204d);
        d = d2;
        dCos = d8;
        c(xg5Var, d, dCos, t4Var);
    }

    public final void a(t4 t4Var, xg5 xg5Var) {
        double dA = ((t4Var.a(2, 2) + (t4Var.a(1, 1) + t4Var.a(0, 0))) - 1.0d) * 0.5d;
        double dA2 = (t4Var.a(2, 1) - t4Var.a(1, 2)) / 2.0d;
        double dA3 = (t4Var.a(0, 2) - t4Var.a(2, 0)) / 2.0d;
        double dA4 = (t4Var.a(1, 0) - t4Var.a(0, 1)) / 2.0d;
        xg5Var.a = dA2;
        xg5Var.b = dA3;
        xg5Var.c = dA4;
        double dA5 = xg5Var.a();
        if (dA > 0.7071067811865476d) {
            if (dA5 > 0.0d) {
                xg5Var.b(Math.asin(dA5) / dA5);
                return;
            }
            return;
        }
        if (dA > -0.7071067811865476d) {
            xg5Var.b(Math.acos(dA) / dA5);
            return;
        }
        double dAsin = 3.141592653589793d - Math.asin(dA5);
        double dA6 = t4Var.a(0, 0) - dA;
        double dA7 = t4Var.a(1, 1) - dA;
        double dA8 = t4Var.a(2, 2) - dA;
        xg5 xg5Var2 = this.h;
        double d = dA6 * dA6;
        double d2 = dA7 * dA7;
        if (d > d2 && d > dA8 * dA8) {
            double dA9 = (t4Var.a(0, 1) + t4Var.a(1, 0)) / 2.0d;
            double dA10 = (t4Var.a(2, 0) + t4Var.a(0, 2)) / 2.0d;
            xg5Var2.a = dA6;
            xg5Var2.b = dA9;
            xg5Var2.c = dA10;
        } else if (d2 > dA8 * dA8) {
            double dA11 = (t4Var.a(0, 1) + t4Var.a(1, 0)) / 2.0d;
            double dA12 = (t4Var.a(1, 2) + t4Var.a(2, 1)) / 2.0d;
            xg5Var2.a = dA11;
            xg5Var2.b = dA7;
            xg5Var2.c = dA12;
        } else {
            double dA13 = (t4Var.a(2, 0) + t4Var.a(0, 2)) / 2.0d;
            double dA14 = (t4Var.a(1, 2) + t4Var.a(2, 1)) / 2.0d;
            xg5Var2.a = dA13;
            xg5Var2.b = dA14;
            xg5Var2.c = dA8;
        }
        if ((xg5Var2.c * xg5Var.c) + (xg5Var2.b * xg5Var.b) + (xg5Var2.a * xg5Var.a) < 0.0d) {
            xg5Var2.b(-1.0d);
        }
        xg5Var2.e();
        xg5Var2.b(dAsin);
        xg5Var.a = xg5Var2.a;
        xg5Var.b = xg5Var2.b;
        xg5Var.c = xg5Var2.c;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    public final void b(t4 t4Var, xg5 xg5Var, xg5 xg5Var2) {
        xg5.d(xg5Var, xg5Var2, this.b);
        int i = 0;
        if (this.b.a() != 0.0d) {
            xg5 xg5Var3 = this.c;
            xg5Var3.a = xg5Var.a;
            xg5Var3.b = xg5Var.b;
            xg5Var3.c = xg5Var.c;
            xg5 xg5Var4 = this.d;
            xg5Var4.a = xg5Var2.a;
            xg5Var4.b = xg5Var2.b;
            xg5Var4.c = xg5Var2.c;
            this.b.e();
            this.c.e();
            this.d.e();
            t4 t4Var2 = this.f;
            t4Var2.d(0, this.c);
            t4Var2.d(1, this.b);
            xg5.d(this.b, this.c, this.a);
            t4Var2.d(2, this.a);
            t4 t4Var3 = this.g;
            t4Var3.d(0, this.d);
            t4Var3.d(1, this.b);
            xg5.d(this.b, this.d, this.a);
            t4Var3.d(2, this.a);
            double[] dArr = t4Var2.a;
            double d = dArr[1];
            dArr[1] = dArr[3];
            dArr[3] = d;
            double d2 = dArr[2];
            dArr[2] = dArr[6];
            dArr[6] = d2;
            double d3 = dArr[5];
            dArr[5] = dArr[7];
            dArr[7] = d3;
            t4.j(t4Var3, t4Var2, t4Var);
            return;
        }
        double d4 = xg5Var.a;
        if ((xg5Var.c * xg5Var2.c) + (xg5Var.b * xg5Var2.b) + (xg5Var2.a * d4) >= 0.0d) {
            t4Var.b();
            return;
        }
        xg5 xg5Var5 = this.e;
        double dAbs = Math.abs(d4);
        double dAbs2 = Math.abs(xg5Var.b);
        double dAbs3 = Math.abs(xg5Var.c);
        if (dAbs > dAbs2) {
            if (dAbs <= dAbs3) {
                i = 2;
            }
        } else if (dAbs2 > dAbs3) {
            i = 1;
        } else {
            i = 2;
        }
        int i2 = i - 1;
        int i3 = i2 < 0 ? 2 : i2;
        xg5Var5.c = 0.0d;
        xg5Var5.b = 0.0d;
        xg5Var5.a = 0.0d;
        if (i3 == 0) {
            xg5Var5.a = 1.0d;
        } else if (i3 == 1) {
            xg5Var5.b = 1.0d;
        } else {
            xg5Var5.c = 1.0d;
        }
        xg5.d(xg5Var, xg5Var5, xg5Var5);
        xg5Var5.e();
        xg5 xg5Var6 = this.e;
        xg5 xg5Var7 = this.i;
        xg5Var7.a = xg5Var6.a;
        xg5Var7.b = xg5Var6.b;
        xg5Var7.c = xg5Var6.c;
        xg5Var7.b(3.141592653589793d / xg5Var7.a());
        c(this.i, 0.0d, 0.20264236728467558d, t4Var);
    }
}
