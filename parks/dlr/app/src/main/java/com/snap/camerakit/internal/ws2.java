package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ws2 extends c5 {
    public final String a;
    public final boolean b;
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
    public final double t;
    public final long u;

    public ws2(String str, boolean z, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, long j) {
        vc0.j(str, "lensId");
        this.a = str;
        this.b = z;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = d5;
        this.h = d6;
        this.i = d7;
        this.j = d8;
        this.k = d9;
        this.l = d10;
        this.m = d11;
        this.n = d12;
        this.o = d13;
        this.p = d14;
        this.q = d15;
        this.r = d16;
        this.s = d17;
        this.t = d18;
        this.u = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws2)) {
            return false;
        }
        ws2 ws2Var = (ws2) obj;
        return vc0.f(this.a, ws2Var.a) && this.b == ws2Var.b && Double.compare(this.c, ws2Var.c) == 0 && Double.compare(this.d, ws2Var.d) == 0 && Double.compare(this.e, ws2Var.e) == 0 && Double.compare(this.f, ws2Var.f) == 0 && Double.compare(this.g, ws2Var.g) == 0 && Double.compare(this.h, ws2Var.h) == 0 && Double.compare(this.i, ws2Var.i) == 0 && Double.compare(this.j, ws2Var.j) == 0 && Double.compare(this.k, ws2Var.k) == 0 && Double.compare(this.l, ws2Var.l) == 0 && Double.compare(this.m, ws2Var.m) == 0 && Double.compare(this.n, ws2Var.n) == 0 && Double.compare(this.o, ws2Var.o) == 0 && Double.compare(this.p, ws2Var.p) == 0 && Double.compare(this.q, ws2Var.q) == 0 && Double.compare(this.r, ws2Var.r) == 0 && Double.compare(this.s, ws2Var.s) == 0 && Double.compare(this.t, ws2Var.t) == 0 && this.u == ws2Var.u;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Long.hashCode(this.u) + c80.a(this.t, c80.a(this.s, c80.a(this.r, c80.a(this.q, c80.a(this.p, c80.a(this.o, c80.a(this.n, c80.a(this.m, c80.a(this.l, c80.a(this.k, c80.a(this.j, c80.a(this.i, c80.a(this.h, c80.a(this.g, c80.a(this.f, c80.a(this.e, c80.a(this.d, c80.a(this.c, (iHashCode + r2) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "LensProfile(lensId=" + this.a + ", recording=" + this.b + ", frameTimeMillis=" + this.c + ", frameTimeStandardDeviation=" + this.d + ", frameTimeWarmMillis=" + this.e + ", frameTimeWarmStandardDeviation=" + this.f + ", trackingTimeMillis=" + this.g + ", engineTimeMillis=" + this.h + ", scriptTimeMillis=" + this.i + ", badFrames=" + this.j + ", firstFrameMillis=" + this.k + ", startFrameRatio=" + this.l + ", loadTimeMillis=" + this.m + ", loadTimeAndFiveFramesMillis=" + this.n + ", loadTimeAndTwentyFramesMillis=" + this.o + ", unloadTimeMillis=" + this.p + ", gpuTimeMillis=" + this.q + ", gpuTimeWarmMillis=" + this.r + ", fps=" + this.s + ", fpsWarm=" + this.t + ", timestamp=" + this.u + ')';
    }
}
