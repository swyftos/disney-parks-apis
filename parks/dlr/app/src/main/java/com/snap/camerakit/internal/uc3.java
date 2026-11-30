package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uc3 extends c5 {
    public final String a;
    public final String b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final double h;
    public final boolean i;
    public final boolean j;
    public final long k;

    public uc3(String str, String str2, double d, double d2, double d3, double d4, double d5, double d6, boolean z, boolean z2, long j) {
        vc0.j(str, "lensId");
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = d5;
        this.h = d6;
        this.i = z;
        this.j = z2;
        this.k = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc3)) {
            return false;
        }
        uc3 uc3Var = (uc3) obj;
        return vc0.f(this.a, uc3Var.a) && vc0.f(this.b, uc3Var.b) && Double.compare(this.c, uc3Var.c) == 0 && Double.compare(this.d, uc3Var.d) == 0 && Double.compare(this.e, uc3Var.e) == 0 && Double.compare(this.f, uc3Var.f) == 0 && Double.compare(this.g, uc3Var.g) == 0 && Double.compare(this.h, uc3Var.h) == 0 && this.i == uc3Var.i && this.j == uc3Var.j && this.k == uc3Var.k;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iA = c80.a(this.h, c80.a(this.g, c80.a(this.f, c80.a(this.e, c80.a(this.d, c80.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31), 31);
        boolean z = this.i;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iA + r2) * 31;
        boolean z2 = this.j;
        return Long.hashCode(this.k) + ((i + (z2 ? 1 : z2)) * 31);
    }

    public final String toString() {
        return "LensSwipe(lensId=" + this.a + ", lensGroupId=" + this.b + ", frameProcessingTimeMillisAverage=" + this.c + ", frameProcessingTimeMillisStandardDeviation=" + this.d + ", cameraFpsAverage=" + this.e + ", viewTimeSeconds=" + this.f + ", recordingTimeSeconds=" + this.g + ", applyDelaySeconds=" + this.h + ", isFirstWithinDay=" + this.i + ", isFirstWithinMonth=" + this.j + ", timestamp=" + this.k + ')';
    }
}
