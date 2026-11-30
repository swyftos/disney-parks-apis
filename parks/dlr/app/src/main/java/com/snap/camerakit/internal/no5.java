package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class no5 implements q82 {
    public final c5 a;
    public final pf4 b;

    public no5(c5 c5Var, pf4 pf4Var) {
        this.a = c5Var;
        this.b = pf4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no5)) {
            return false;
        }
        no5 no5Var = (no5) obj;
        return vc0.f(this.a, no5Var.a) && vc0.f(this.b, no5Var.b);
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.a.getTimestamp();
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Wrapper(businessMetric=" + this.a + ", serverEvent=" + this.b + ')';
    }
}
