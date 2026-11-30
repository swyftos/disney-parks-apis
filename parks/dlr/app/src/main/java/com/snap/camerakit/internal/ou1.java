package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ou1 extends qe2 {
    public final tb0 a;
    public final y83 b;

    public ou1(tb0 tb0Var, y83 y83Var) {
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
        this.b = y83Var;
    }

    @Override // com.snap.camerakit.internal.qe2
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou1)) {
            return false;
        }
        ou1 ou1Var = (ou1) obj;
        return vc0.f(this.a, ou1Var.a) && vc0.f(this.b, ou1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Apply(lensId=" + this.a + ", renderPosition=" + this.b + ')';
    }
}
