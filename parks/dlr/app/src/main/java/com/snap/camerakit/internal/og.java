package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class og extends sb0 {
    public final p6 a;
    public final long b;

    public og(p6 p6Var, long j) {
        vc0.j(p6Var, "connectivity");
        this.a = p6Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og)) {
            return false;
        }
        og ogVar = (og) obj;
        return this.a == ogVar.a && this.b == ogVar.b;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkInfo(connectivity=");
        sb.append(this.a);
        sb.append(", timestamp=");
        return w95.a(sb, this.b, ')');
    }
}
