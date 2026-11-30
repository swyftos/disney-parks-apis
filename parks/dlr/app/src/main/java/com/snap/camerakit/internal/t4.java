package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t4 {
    public final double[] a = new double[9];

    public static void f(t4 t4Var, t4 t4Var2, t4 t4Var3) {
        double[] dArr = t4Var3.a;
        double[] dArr2 = t4Var.a;
        double d = dArr2[0];
        double[] dArr3 = t4Var2.a;
        dArr[0] = d + dArr3[0];
        dArr[1] = dArr2[1] + dArr3[1];
        dArr[2] = dArr2[2] + dArr3[2];
        dArr[3] = dArr2[3] + dArr3[3];
        dArr[4] = dArr2[4] + dArr3[4];
        dArr[5] = dArr2[5] + dArr3[5];
        dArr[6] = dArr2[6] + dArr3[6];
        dArr[7] = dArr2[7] + dArr3[7];
        dArr[8] = dArr2[8] + dArr3[8];
    }

    public static void g(t4 t4Var, xg5 xg5Var, xg5 xg5Var2) {
        double[] dArr = t4Var.a;
        double d = dArr[0];
        double d2 = xg5Var.a;
        double d3 = dArr[1];
        double d4 = xg5Var.b;
        double d5 = (d3 * d4) + (d * d2);
        double d6 = dArr[2];
        double d7 = xg5Var.c;
        double d8 = (d6 * d7) + d5;
        double d9 = (dArr[5] * d7) + (dArr[4] * d4) + (dArr[3] * d2);
        double d10 = (dArr[8] * d7) + (dArr[7] * d4) + (dArr[6] * d2);
        xg5Var2.a = d8;
        xg5Var2.b = d9;
        xg5Var2.c = d10;
    }

    public static void j(t4 t4Var, t4 t4Var2, t4 t4Var3) {
        double[] dArr = t4Var.a;
        double d = dArr[0];
        double[] dArr2 = t4Var2.a;
        double d2 = dArr2[0];
        double d3 = dArr[1];
        double d4 = dArr2[3];
        double d5 = dArr[2];
        double d6 = dArr2[6];
        double d7 = d5 * d6;
        double d8 = d7 + (d3 * d4) + (d * d2);
        double d9 = dArr2[1];
        double d10 = dArr2[4];
        double d11 = dArr2[7];
        double d12 = d5 * d11;
        double d13 = d12 + (d3 * d10) + (d * d9);
        double d14 = dArr2[2];
        double d15 = dArr2[5];
        double d16 = dArr2[8];
        double d17 = d5 * d16;
        double d18 = d17 + (d3 * d15) + (d * d14);
        double d19 = dArr[3];
        double d20 = dArr[4];
        double d21 = dArr[5];
        double d22 = (d21 * d6) + (d20 * d4) + (d19 * d2);
        double d23 = (d21 * d11) + (d20 * d10) + (d19 * d9);
        double d24 = d21 * d16;
        double d25 = d24 + (d20 * d15) + (d19 * d14);
        double d26 = dArr[6];
        double d27 = dArr[7];
        double d28 = (d4 * d27) + (d2 * d26);
        double d29 = dArr[8];
        double d30 = (d6 * d29) + d28;
        double d31 = d11 * d29;
        double d32 = d31 + (d10 * d27) + (d9 * d26);
        double d33 = d29 * d16;
        double[] dArr3 = t4Var3.a;
        dArr3[0] = d8;
        dArr3[1] = d13;
        dArr3[2] = d18;
        dArr3[3] = d22;
        dArr3[4] = d23;
        dArr3[5] = d25;
        dArr3[6] = d30;
        dArr3[7] = d32;
        dArr3[8] = d33 + (d27 * d15) + (d26 * d14);
    }

    public final double a(int i, int i2) {
        return this.a[(i * 3) + i2];
    }

    public final void b() {
        double[] dArr = this.a;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[5] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[8] = 1.0d;
        dArr[4] = 1.0d;
        dArr[0] = 1.0d;
    }

    public final void c(double d, int i, int i2) {
        this.a[(i * 3) + i2] = d;
    }

    public final void d(int i, xg5 xg5Var) {
        double[] dArr = this.a;
        dArr[i] = xg5Var.a;
        dArr[i + 3] = xg5Var.b;
        dArr[i + 6] = xg5Var.c;
    }

    public final void e(t4 t4Var) {
        double dA = (((a(2, 1) * a(1, 0)) - (a(2, 0) * a(1, 1))) * a(0, 2)) + ((((a(2, 2) * a(1, 1)) - (a(1, 2) * a(2, 1))) * a(0, 0)) - (((a(2, 2) * a(1, 0)) - (a(2, 0) * a(1, 2))) * a(0, 1)));
        if (dA == 0.0d) {
            return;
        }
        double d = 1.0d / dA;
        double[] dArr = this.a;
        double d2 = dArr[4];
        double d3 = dArr[8];
        double d4 = dArr[7];
        double d5 = dArr[5];
        double d6 = ((d2 * d3) - (d4 * d5)) * d;
        double d7 = dArr[1];
        double d8 = dArr[2];
        double d9 = (-((d7 * d3) - (d8 * d4))) * d;
        double d10 = ((d7 * d5) - (d8 * d2)) * d;
        double d11 = dArr[3];
        double d12 = dArr[6];
        double d13 = (-((d11 * d3) - (d5 * d12))) * d;
        double d14 = dArr[0];
        double d15 = ((d3 * d14) - (d8 * d12)) * d;
        double d16 = (-((d5 * d14) - (d8 * d11))) * d;
        double d17 = ((d11 * d4) - (d12 * d2)) * d;
        double d18 = (-((d4 * d14) - (d12 * d7))) * d;
        double d19 = ((d14 * d2) - (d11 * d7)) * d;
        double[] dArr2 = t4Var.a;
        dArr2[0] = d6;
        dArr2[1] = d9;
        dArr2[2] = d10;
        dArr2[3] = d13;
        dArr2[4] = d15;
        dArr2[5] = d16;
        dArr2[6] = d17;
        dArr2[7] = d18;
        dArr2[8] = d19;
    }

    public final void h() {
        double[] dArr = this.a;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[5] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[0] = 0.0d;
    }

    public final void i(t4 t4Var) {
        double[] dArr = this.a;
        double d = dArr[0];
        double[] dArr2 = t4Var.a;
        dArr[0] = d - dArr2[0];
        dArr[1] = dArr[1] - dArr2[1];
        dArr[2] = dArr[2] - dArr2[2];
        dArr[3] = dArr[3] - dArr2[3];
        dArr[4] = dArr[4] - dArr2[4];
        dArr[5] = dArr[5] - dArr2[5];
        dArr[6] = dArr[6] - dArr2[6];
        dArr[7] = dArr[7] - dArr2[7];
        dArr[8] = dArr[8] - dArr2[8];
    }

    public final void k(t4 t4Var) {
        double[] dArr = this.a;
        double[] dArr2 = t4Var.a;
        dArr[0] = dArr2[0];
        dArr[1] = dArr2[1];
        dArr[2] = dArr2[2];
        dArr[3] = dArr2[3];
        dArr[4] = dArr2[4];
        dArr[5] = dArr2[5];
        dArr[6] = dArr2[6];
        dArr[7] = dArr2[7];
        dArr[8] = dArr2[8];
    }

    public final void l(t4 t4Var) {
        double[] dArr = this.a;
        double d = dArr[1];
        double d2 = dArr[2];
        double d3 = dArr[5];
        double[] dArr2 = t4Var.a;
        dArr2[0] = dArr[0];
        dArr2[1] = dArr[3];
        dArr2[2] = dArr[6];
        dArr2[3] = d;
        dArr2[4] = dArr[4];
        dArr2[5] = dArr[7];
        dArr2[6] = d2;
        dArr2[7] = d3;
        dArr2[8] = dArr[8];
    }
}
