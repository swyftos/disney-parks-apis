package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cu2 extends b43 {
    public final tb0 a;
    public final kw0 b;

    public cu2(tb0 tb0Var, kw0 kw0Var) {
        this.a = tb0Var;
        this.b = kw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu2)) {
            return false;
        }
        cu2 cu2Var = (cu2) obj;
        return vc0.f(this.a, cu2Var.a) && vc0.f(this.b, cu2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Processed(assetId=" + this.a + ", lensId=" + this.b + ')';
    }
}
