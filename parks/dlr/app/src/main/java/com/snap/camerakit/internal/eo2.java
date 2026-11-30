package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eo2 {
    public final tb0 a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final ks0 f;
    public final double g;

    public eo2(tb0 tb0Var, String str, long j, long j2, long j3, ks0 ks0Var, double d) {
        vc0.j(tb0Var, "lensId");
        vc0.j(str, "lensGroupId");
        vc0.j(ks0Var, "processingStatistic");
        this.a = tb0Var;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = ks0Var;
        this.g = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo2)) {
            return false;
        }
        eo2 eo2Var = (eo2) obj;
        return vc0.f(this.a, eo2Var.a) && vc0.f(this.b, eo2Var.b) && this.c == eo2Var.c && this.d == eo2Var.d && this.e == eo2Var.e && vc0.f(this.f, eo2Var.f) && Double.compare(this.g, eo2Var.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + ((this.f.hashCode() + zj1.a(this.e, zj1.a(this.d, zj1.a(this.c, c21.a(this.b, this.a.a.hashCode() * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "AppliedLensTimings(lensId=" + this.a + ", lensGroupId=" + this.b + ", loadingLatencyMillis=" + this.c + ", applyDurationMillis=" + this.d + ", videoRecordingDurationMillis=" + this.e + ", processingStatistic=" + this.f + ", cameraFpsAverage=" + this.g + ')';
    }
}
