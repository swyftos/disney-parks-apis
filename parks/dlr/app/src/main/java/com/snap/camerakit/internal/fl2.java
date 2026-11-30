package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fl2 {
    public final xm0 a;
    public final db2 b;
    public final boolean c;

    public fl2(xm0 xm0Var, db2 db2Var, boolean z) {
        vc0.j(xm0Var, "payload");
        this.a = xm0Var;
        this.b = db2Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fl2)) {
            return false;
        }
        fl2 fl2Var = (fl2) obj;
        return vc0.f(this.a, fl2Var.a) && vc0.f(this.b, fl2Var.b) && this.c == fl2Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceRequest(payload=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", openContent=");
        return t42.a(sb, this.c, ')');
    }
}
