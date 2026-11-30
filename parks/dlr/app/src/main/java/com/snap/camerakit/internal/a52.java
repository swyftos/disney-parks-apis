package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a52 extends qe2 {
    public final tb0 a;
    public final Object b;

    public a52(tb0 tb0Var, Object obj) {
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.qe2
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a52)) {
            return false;
        }
        a52 a52Var = (a52) obj;
        return vc0.f(this.a, a52Var.a) && vc0.f(this.b, a52Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Remove(lensId=" + this.a + ", tag=" + this.b + ')';
    }
}
