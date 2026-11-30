package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gs1 extends mm2 {
    public final tb0 a;
    public final f81 b;

    public gs1(tb0 tb0Var, f81 f81Var) {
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
        if (!(obj instanceof gs1)) {
            return false;
        }
        gs1 gs1Var = (gs1) obj;
        return vc0.f(this.a, gs1Var.a) && vc0.f(this.b, gs1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hide(lensId=" + this.a + ", interfaceControl=" + this.b + ')';
    }
}
