package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q10 extends sb0 {
    public final String a;
    public final long b;
    public final long c;
    public final long d;

    public q10(String str, long j, long j2, long j3) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q10)) {
            return false;
        }
        q10 q10Var = (q10) obj;
        return vc0.f(this.a, q10Var.a) && this.b == q10Var.b && this.c == q10Var.c && this.d == q10Var.d;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + zj1.a(this.c, zj1.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorageInfo(tag=");
        sb.append(this.a);
        sb.append(", totalBytes=");
        sb.append(this.b);
        sb.append(", availableBytes=");
        sb.append(this.c);
        sb.append(", timestamp=");
        return w95.a(sb, this.d, ')');
    }
}
