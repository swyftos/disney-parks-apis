package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ar5 extends b16 {
    public final tb0 a;
    public final tg b;

    public ar5(tb0 tb0Var, tg tgVar) {
        vc0.j(tb0Var, "lensId");
        vc0.j(tgVar, "uri");
        this.a = tb0Var;
        this.b = tgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar5)) {
            return false;
        }
        ar5 ar5Var = (ar5) obj;
        return vc0.f(this.a, ar5Var.a) && vc0.f(this.b, ar5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Icon(lensId=" + this.a + ", uri=" + this.b + ')';
    }
}
