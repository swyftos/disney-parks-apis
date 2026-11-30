package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j22 extends mm2 {
    public final tb0 a;
    public final f81 b;

    public j22(tb0 tb0Var, f81 f81Var) {
        this.a = tb0Var;
        this.b = f81Var;
    }

    @Override // com.snap.camerakit.internal.mm2
    public final f81 a() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.mm2
    public final tb0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j22)) {
            return false;
        }
        j22 j22Var = (j22) obj;
        return vc0.f(this.a, j22Var.a) && vc0.f(this.b, j22Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Show(lensId=" + this.a + ", interfaceControl=" + this.b + ')';
    }
}
