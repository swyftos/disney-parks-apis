package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jk2 extends su2 {
    public final tb0 a;
    public final String b;

    public jk2(tb0 tb0Var, String str) {
        vc0.j(tb0Var, "lensId");
        vc0.j(str, "tag");
        this.a = tb0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk2)) {
            return false;
        }
        jk2 jk2Var = (jk2) obj;
        return vc0.f(this.a, jk2Var.a) && vc0.f(this.b, jk2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithLens(lensId=");
        sb.append(this.a);
        sb.append(", tag=");
        return vd5.a(sb, this.b, ')');
    }
}
