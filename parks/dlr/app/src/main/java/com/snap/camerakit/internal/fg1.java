package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fg1 extends su2 {
    public final boolean a;
    public final String b;

    public /* synthetic */ fg1(int i, boolean z) {
        this("Anonymous", (i & 1) != 0 ? true : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg1)) {
            return false;
        }
        fg1 fg1Var = (fg1) obj;
        return this.a == fg1Var.a && vc0.f(this.b, fg1Var.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return this.b.hashCode() + (r0 * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Idle(isOriginalLens=");
        sb.append(this.a);
        sb.append(", tag=");
        return vd5.a(sb, this.b, ')');
    }

    public fg1(String str, boolean z) {
        vc0.j(str, "tag");
        this.a = z;
        this.b = str;
    }
}
