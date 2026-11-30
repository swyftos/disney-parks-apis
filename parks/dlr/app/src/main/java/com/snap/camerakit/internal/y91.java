package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y91 {
    public static final y91 d = new y91(0, -1, gj5.b);
    public final long a;
    public final long b;
    public final ju c;

    public y91(long j, long j2, ju juVar) {
        vc0.j(juVar, "resourceFormat");
        this.a = j;
        this.b = j2;
        this.c = juVar;
    }

    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y91)) {
            return false;
        }
        y91 y91Var = (y91) obj;
        return this.a == y91Var.a && this.b == y91Var.b && vc0.f(this.c, y91Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + zj1.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "LensContentInfo(size=" + this.a + ", updatedAtTimestamp=" + this.b + ", resourceFormat=" + this.c + ')';
    }
}
