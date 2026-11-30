package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nf extends xp {
    public final tb0 a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public nf(tb0 tb0Var, String str, boolean z) {
        vc0.j(tb0Var, "hintId");
        vc0.j(str, "hintTranslation");
        this.a = tb0Var;
        this.b = str;
        this.c = z;
        this.d = true;
    }

    @Override // com.snap.camerakit.internal.xp
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf)) {
            return false;
        }
        nf nfVar = (nf) obj;
        return vc0.f(this.a, nfVar.a) && vc0.f(this.b, nfVar.b) && this.c == nfVar.c && this.d == nfVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iA = c21.a(this.b, this.a.a.hashCode() * 31, 31);
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iA + r2) * 31;
        boolean z2 = this.d;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Translated(hintId=");
        sb.append(this.a);
        sb.append(", hintTranslation=");
        sb.append(this.b);
        sb.append(", autoHide=");
        sb.append(this.c);
        sb.append(", animated=");
        return t42.a(sb, this.d, ')');
    }
}
