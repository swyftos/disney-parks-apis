package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n82 extends c5 {
    public final String a;
    public final double b;
    public final long c;
    public final boolean d;
    public final long e;

    public n82(String str, double d, long j, boolean z, long j2) {
        vc0.j(str, "lensId");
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
        if (!(obj instanceof n82)) {
            return false;
        }
        n82 n82Var = (n82) obj;
        return vc0.f(this.a, n82Var.a) && Double.compare(this.b, n82Var.b) == 0 && this.c == n82Var.c && this.d == n82Var.d && this.e == n82Var.e;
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
        StringBuilder sb = new StringBuilder("LensContentDownload(lensId=");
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
