package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u46 {
    public final tb0 a;
    public final long b;

    public u46(tb0 tb0Var, long j) {
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u46)) {
            return false;
        }
        u46 u46Var = (u46) obj;
        return vc0.f(this.a, u46Var.a) && this.b == u46Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensLoadingLatency(lensId=");
        sb.append(this.a);
        sb.append(", latencyMillis=");
        return w95.a(sb, this.b, ')');
    }
}
