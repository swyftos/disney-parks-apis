package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tj2 extends b43 {
    public final tb0 a;
    public final kw0 b;

    public tj2(tb0 tb0Var, kw0 kw0Var) {
        this.a = tb0Var;
        this.b = kw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tj2)) {
            return false;
        }
        tj2 tj2Var = (tj2) obj;
        return vc0.f(this.a, tj2Var.a) && vc0.f(this.b, tj2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Failed(assetId=" + this.a + ", lensId=" + this.b + ')';
    }
}
