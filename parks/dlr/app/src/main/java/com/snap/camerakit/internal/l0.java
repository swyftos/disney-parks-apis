package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l0 extends hf0 {
    public final r36 b;
    public final long c;
    public final long d;

    public l0(r36 r36Var, long j, long j2) {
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
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return vc0.f(this.b, l0Var.b) && this.c == l0Var.c && this.d == l0Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + zj1.a(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirstFrameReady(filterInfo=");
        sb.append(this.b);
        sb.append(", elapsedRealTimeNanos=");
        sb.append(this.c);
        sb.append(", currentTimeMillis=");
        return w95.a(sb, this.d, ')');
    }
}
