package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k50 extends hf0 {
    public final r36 b;
    public final long c;
    public final long d;

    public k50(r36 r36Var, long j, long j2) {
        super(r36Var.a);
        this.b = r36Var;
        this.c = j;
        this.d = j2;
    }

    @Override // com.snap.camerakit.internal.hf0
    public final long b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k50)) {
            return false;
        }
        k50 k50Var = (k50) obj;
        return vc0.f(this.b, k50Var.b) && this.c == k50Var.c && this.d == k50Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + zj1.a(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TurnedOn(filterInfo=");
        sb.append(this.b);
        sb.append(", elapsedRealTimeNanos=");
        sb.append(this.c);
        sb.append(", currentTimeMillis=");
        return w95.a(sb, this.d, ')');
    }
}
