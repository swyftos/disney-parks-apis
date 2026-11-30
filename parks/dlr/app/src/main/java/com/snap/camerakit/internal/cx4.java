package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cx4 extends xm0 {
    public final bq5 a;

    public cx4(bq5 bq5Var) {
        vc0.j(bq5Var, "uri");
        this.a = bq5Var;
        rn.l(bq5Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cx4) && vc0.f(this.a, ((cx4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FromContentUri(uri=" + this.a + ')';
    }
}
