package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vq1 extends x02 {
    public final tb0 a;

    public vq1(tb0 tb0Var) {
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vq1) && vc0.f(this.a, ((vq1) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "SelectLens(lensId=" + this.a + ')';
    }
}
