package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k1 implements gc0 {
    public final gr a;
    public final boolean b;
    public final gc0 c;

    public k1(gr grVar, boolean z, gc0 gc0Var) {
        vc0.j(grVar, "uri");
        vc0.j(gc0Var, "disposable");
        this.a = grVar;
        this.b = z;
        this.c = gc0Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return vc0.f(this.a, k1Var.a) && this.b == k1Var.b && vc0.f(this.c, k1Var.c);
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
        return this.c.hashCode() + ((iHashCode + r1) * 31);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    public final String toString() {
        return "Response(uri=" + this.a + ", isSingleFile=" + this.b + ", disposable=" + this.c + ')';
    }
}
