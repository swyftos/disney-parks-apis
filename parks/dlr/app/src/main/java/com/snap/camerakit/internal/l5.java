package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l5 extends xp {
    public final tb0 a;
    public final boolean b;
    public final boolean c;

    public l5(tb0 tb0Var, boolean z) {
        vc0.j(tb0Var, "hintId");
        this.a = tb0Var;
        this.b = z;
        this.c = true;
    }

    @Override // com.snap.camerakit.internal.xp
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5)) {
            return false;
        }
        l5 l5Var = (l5) obj;
        return vc0.f(this.a, l5Var.a) && this.b == l5Var.b && this.c == l5Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.c;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NonTranslated(hintId=");
        sb.append(this.a);
        sb.append(", autoHide=");
        sb.append(this.b);
        sb.append(", animated=");
        return t42.a(sb, this.c, ')');
    }
}
