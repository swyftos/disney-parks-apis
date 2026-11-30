package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v10 extends xb0 {
    public final tb0 a;
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;

    public v10(tb0 tb0Var, boolean z, String str, int i) {
        z = (i & 2) != 0 ? false : z;
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
        this.b = z;
        this.c = 0;
        this.d = 0;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v10)) {
            return false;
        }
        v10 v10Var = (v10) obj;
        return vc0.f(this.a, v10Var.a) && this.b == v10Var.b && this.c == v10Var.c && this.d == v10Var.d && vc0.f(this.e, v10Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        boolean z = this.b;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return this.e.hashCode() + xn2.a(this.d, xn2.a(this.c, (iHashCode + r2) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithLens(lensId=");
        sb.append(this.a);
        sb.append(", reapply=");
        sb.append(this.b);
        sb.append(", x=");
        sb.append(this.c);
        sb.append(", y=");
        sb.append(this.d);
        sb.append(", tag=");
        return vd5.a(sb, this.e, ')');
    }
}
