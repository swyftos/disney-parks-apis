package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ai0 implements hc {
    public long a;
    public double b;
    public double c;
    public double d;
    public double e;

    public final void c(double d) {
        long j = this.a;
        long j2 = j + 1;
        this.a = j2;
        if (j == 1) {
            this.d = d;
            this.e = d;
            this.b = d;
            this.c = 0.0d;
            return;
        }
        if (d < this.d) {
            this.d = d;
        }
        if (d > this.e) {
            this.e = d;
        }
        double d2 = this.b;
        double d3 = this.c;
        double d4 = d - d2;
        double d5 = (d4 / j2) + d2;
        this.b = d5;
        this.c = ((d - d5) * d4) + d3;
    }

    @Override // com.snap.camerakit.internal.hc
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ks0 a() {
        long j = this.a;
        double dSqrt = Math.sqrt(j > 1 ? this.c / (j - 1) : 0.0d);
        double d = this.d;
        double d2 = this.e;
        long j2 = this.a;
        return new ks0(d, d2, j2 > 0 ? this.b : 0.0d, dSqrt, j2);
    }
}
