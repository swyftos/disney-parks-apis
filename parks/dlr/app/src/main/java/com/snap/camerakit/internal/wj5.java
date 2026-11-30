package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wj5 {
    public final long a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;

    public wj5(long j, boolean z, int i, int i2, int i3, long j2) {
        this.a = j;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj5)) {
            return false;
        }
        wj5 wj5Var = (wj5) obj;
        return this.a == wj5Var.a && this.b == wj5Var.b && this.c == wj5Var.c && this.d == wj5Var.d && this.e == wj5Var.e && this.f == wj5Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        boolean z = this.b;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Long.hashCode(this.f) + xn2.a(this.e, xn2.a(this.d, xn2.a(this.c, (iHashCode + r2) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionDetails(count=");
        sb.append(this.a);
        sb.append(", firstWithinMonth=");
        sb.append(this.b);
        sb.append(", day=");
        sb.append(this.c);
        sb.append(", month=");
        sb.append(this.d);
        sb.append(", year=");
        sb.append(this.e);
        sb.append(", timestampMillis=");
        return w95.a(sb, this.f, ')');
    }
}
