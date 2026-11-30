package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q74 extends xj4 {
    public final tb0 a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;
    public final double j;
    public final double k;
    public final double l;
    public final double m;
    public final double n;
    public final double o;
    public final double p;
    public final double q;
    public final double r;
    public final double s;
    public final boolean t;
    public final double u;
    public final double v;
    public final double w;

    public q74(tb0 tb0Var, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, boolean z, double d19, double d20, double d21) {
        this.a = tb0Var;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
        this.f = d5;
        this.g = d6;
        this.h = d7;
        this.i = d8;
        this.j = d9;
        this.k = d10;
        this.l = d11;
        this.m = d12;
        this.n = d13;
        this.o = d14;
        this.p = d15;
        this.q = d16;
        this.r = d17;
        this.s = d18;
        this.t = z;
        this.u = d19;
        this.v = d20;
        this.w = d21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q74)) {
            return false;
        }
        q74 q74Var = (q74) obj;
        return vc0.f(this.a, q74Var.a) && Double.compare(this.b, q74Var.b) == 0 && Double.compare(this.c, q74Var.c) == 0 && Double.compare(this.d, q74Var.d) == 0 && Double.compare(this.e, q74Var.e) == 0 && Double.compare(this.f, q74Var.f) == 0 && Double.compare(this.g, q74Var.g) == 0 && Double.compare(this.h, q74Var.h) == 0 && Double.compare(this.i, q74Var.i) == 0 && Double.compare(this.j, q74Var.j) == 0 && Double.compare(this.k, q74Var.k) == 0 && Double.compare(this.l, q74Var.l) == 0 && Double.compare(this.m, q74Var.m) == 0 && Double.compare(this.n, q74Var.n) == 0 && Double.compare(this.o, q74Var.o) == 0 && Double.compare(this.p, q74Var.p) == 0 && Double.compare(this.q, q74Var.q) == 0 && Double.compare(this.r, q74Var.r) == 0 && Double.compare(this.s, q74Var.s) == 0 && this.t == q74Var.t && Double.compare(this.u, q74Var.u) == 0 && Double.compare(this.v, q74Var.v) == 0 && Double.compare(this.w, q74Var.w) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    public final int hashCode() {
        int iA = c80.a(this.s, c80.a(this.r, c80.a(this.q, c80.a(this.p, c80.a(this.o, c80.a(this.n, c80.a(this.m, c80.a(this.l, c80.a(this.k, c80.a(this.j, c80.a(this.i, c80.a(this.h, c80.a(this.g, c80.a(this.f, c80.a(this.e, c80.a(this.d, c80.a(this.c, c80.a(this.b, this.a.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        boolean z = this.t;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Double.hashCode(this.w) + c80.a(this.v, c80.a(this.u, (iA + r2) * 31, 31), 31);
    }

    public final String toString() {
        return "Lens(lensId=" + this.a + ", lensFrame=" + this.b + ", lensFrameWarm=" + this.c + ", lensFrameStartup=" + this.d + ", lensGpuFrame=" + this.e + ", lensGpuFrameWarm=" + this.f + ", lensTrackingTime=" + this.g + ", lensEngineTime=" + this.h + ", lensScriptTime=" + this.i + ", ratioSlowFrames=" + this.j + ", lensLoadTime=" + this.k + ", lensLoadTimeAndFiveFrames=" + this.l + ", lensLoadTimeAndTwentyFrames=" + this.m + ", lensUnloadTime=" + this.n + ", lensFps=" + this.o + ", lensFpsWarm=" + this.p + ", lensFrameStdDev=" + this.q + ", lensFrameStdDevWarm=" + this.r + ", lensFirstFrame=" + this.s + ", recording=" + this.t + ", fastdnnLibdnnInferenceTimeMs=" + this.u + ", fastdnnGpuInferenceTimeMs=" + this.v + ", fastdnnOtherAcceleratorInferenceTimeMs=" + this.w + ')';
    }
}
