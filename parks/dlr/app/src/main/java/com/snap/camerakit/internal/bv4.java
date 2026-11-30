package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bv4 extends c55 {
    public final tb0 a;
    public final tb0 b;

    public bv4(tb0 tb0Var, tb0 tb0Var2) {
        this.a = tb0Var;
        this.b = tb0Var2;
    }

    @Override // com.snap.camerakit.internal.c55
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv4)) {
            return false;
        }
        bv4 bv4Var = (bv4) obj;
        return vc0.f(this.a, bv4Var.a) && vc0.f(this.b, bv4Var.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowHint(filterId=" + this.a + ", hintId=" + this.b + ')';
    }
}
