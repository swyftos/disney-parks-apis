package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nb3 {
    public static final double f = 1.0d / TimeUnit.NANOSECONDS.convert(1, TimeUnit.SECONDS);
    public final double a;
    public long c;
    public int d;
    public final xg5 b = new xg5();
    public final xg5 e = new xg5();

    public nb3(double d) {
        this.a = 1.0d / (d * 6.283185307179586d);
    }

    public final void a(xg5 xg5Var, long j, double d) {
        int i = this.d + 1;
        this.d = i;
        if (i == 1) {
            this.b.c(xg5Var);
            this.c = j;
            return;
        }
        double d2 = d * (j - this.c) * f;
        double d3 = d2 / (this.a + d2);
        this.b.b(1.0d - d3);
        this.e.c(xg5Var);
        this.e.b(d3);
        xg5 xg5Var2 = this.e;
        xg5 xg5Var3 = this.b;
        double d4 = xg5Var2.a + xg5Var3.a;
        double d5 = xg5Var2.b + xg5Var3.b;
        double d6 = xg5Var2.c + xg5Var3.c;
        xg5Var3.a = d4;
        xg5Var3.b = d5;
        xg5Var3.c = d6;
        this.c = j;
    }
}
