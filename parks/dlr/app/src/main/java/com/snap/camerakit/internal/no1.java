package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class no1 extends c5 {
    public final String a;
    public final double b;
    public final long c;
    public final boolean d;
    public final long e;

    public no1(String str, double d, long j, boolean z, long j2) {
        vc0.j(str, "assetId");
        this.a = str;
        this.b = d;
        this.c = j;
        this.d = z;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no1)) {
            return false;
        }
        no1 no1Var = (no1) obj;
        return vc0.f(this.a, no1Var.a) && Double.compare(this.b, no1Var.b) == 0 && this.c == no1Var.c && this.d == no1Var.d && this.e == no1Var.e;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        int iA = zj1.a(this.c, c80.a(this.b, this.a.hashCode() * 31, 31), 31);
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Long.hashCode(this.e) + ((iA + r2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensAssetDownload(assetId=");
        sb.append(this.a);
        sb.append(", latencySeconds=");
        sb.append(this.b);
        sb.append(", sizeBytes=");
        sb.append(this.c);
        sb.append(", automatic=");
        sb.append(this.d);
        sb.append(", timestamp=");
        return w95.a(sb, this.e, ')');
    }
}
