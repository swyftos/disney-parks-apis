package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ym4 {
    public final xm0 a;
    public final boolean b;
    public final int c;

    public ym4(xm0 xm0Var, boolean z, int i) {
        vc0.j(xm0Var, "payload");
        this.a = xm0Var;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym4)) {
            return false;
        }
        ym4 ym4Var = (ym4) obj;
        return vc0.f(this.a, ym4Var.a) && this.b == ym4Var.b && this.c == ym4Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return Integer.hashCode(this.c) + ((iHashCode + r1) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RequestDescriptor(payload=");
        sb.append(this.a);
        sb.append(", userVisible=");
        sb.append(this.b);
        sb.append(", normalizeBy=");
        return uh0.a(sb, this.c, ')');
    }
}
