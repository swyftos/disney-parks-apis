package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h02 extends ka2 {
    public final tb0 a;
    public final String b;

    public h02(tb0 tb0Var, String str) {
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h02)) {
            return false;
        }
        h02 h02Var = (h02) obj;
        return vc0.f(this.a, h02Var.a) && vc0.f(this.b, h02Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensById(lensId=");
        sb.append(this.a);
        sb.append(", tag=");
        return vd5.a(sb, this.b, ')');
    }
}
