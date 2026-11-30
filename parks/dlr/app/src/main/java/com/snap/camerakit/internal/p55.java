package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p55 implements zq4 {
    public final iy2 a;
    public final s72 b;

    public p55(iy2 iy2Var, s72 s72Var) {
        vc0.j(iy2Var, "filterApplicatorTransformer");
        vc0.j(s72Var, "presetProcessorTransformer");
        this.a = iy2Var;
        this.b = s72Var;
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        return bd4Var.q0(new ov4(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p55)) {
            return false;
        }
        p55 p55Var = (p55) obj;
        return vc0.f(this.a, p55Var.a) && vc0.f(this.b, p55Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DelegateLensCoreObservableTransformer(filterApplicatorTransformer=" + this.a + ", presetProcessorTransformer=" + this.b + ')';
    }
}
