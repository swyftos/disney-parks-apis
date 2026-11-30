package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vx3 extends c5 {
    public final long a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;

    public vx3(long j, boolean z, int i, int i2, int i3, long j2) {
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
        if (!(obj instanceof vx3)) {
            return false;
        }
        vx3 vx3Var = (vx3) obj;
        return this.a == vx3Var.a && this.b == vx3Var.b && this.c == vx3Var.c && this.d == vx3Var.d && this.e == vx3Var.e && this.f == vx3Var.f;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.f;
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
        StringBuilder sb = new StringBuilder("Session(dailySessionCount=");
        sb.append(this.a);
        sb.append(", isFirstWithinMonth=");
        sb.append(this.b);
        sb.append(", day=");
        sb.append(this.c);
        sb.append(", month=");
        sb.append(this.d);
        sb.append(", year=");
        sb.append(this.e);
        sb.append(", timestamp=");
        return w95.a(sb, this.f, ')');
    }
}
