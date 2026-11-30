package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xg5 {
    public double a;
    public double b;
    public double c;

    public xg5() {
    }

    public static void d(xg5 xg5Var, xg5 xg5Var2, xg5 xg5Var3) {
        double d = xg5Var.b;
        double d2 = xg5Var2.c;
        double d3 = xg5Var.c;
        double d4 = xg5Var2.b;
        double d5 = (d * d2) - (d3 * d4);
        double d6 = xg5Var2.a;
        double d7 = xg5Var.a;
        xg5Var3.a = d5;
        xg5Var3.b = (d3 * d6) - (d2 * d7);
        xg5Var3.c = (d7 * d4) - (d * d6);
    }

    public static void f(xg5 xg5Var, xg5 xg5Var2, xg5 xg5Var3) {
        double d = xg5Var.a - xg5Var2.a;
        double d2 = xg5Var.b - xg5Var2.b;
        double d3 = xg5Var.c - xg5Var2.c;
        xg5Var3.a = d;
        xg5Var3.b = d2;
        xg5Var3.c = d3;
    }

    public final double a() {
        double d = this.a;
        double d2 = this.b;
        double d3 = (d2 * d2) + (d * d);
        double d4 = this.c;
        return Math.sqrt((d4 * d4) + d3);
    }

    public final void b(double d) {
        this.a *= d;
        this.b *= d;
        this.c *= d;
    }

    public final void c(xg5 xg5Var) {
        this.a = xg5Var.a;
        this.b = xg5Var.b;
        this.c = xg5Var.c;
    }

    public final void e() {
        double dA = a();
        if (dA != 0.0d) {
            b(1.0d / dA);
        }
    }

    public final String toString() {
        return String.format("%+05f %+05f %+05f", Double.valueOf(this.a), Double.valueOf(this.b), Double.valueOf(this.c));
    }

    public xg5(double d) {
        this.a = d;
        this.b = 0.0d;
        this.c = 0.0d;
    }
}
