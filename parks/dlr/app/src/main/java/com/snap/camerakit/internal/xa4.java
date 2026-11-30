package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xa4 extends xm0 {
    public final tb0 a;
    public final tb0 b;
    public final j04 c;

    public xa4(tb0 tb0Var, tb0 tb0Var2, j04 j04Var) {
        vc0.j(j04Var, "assetType");
        this.a = tb0Var;
        this.b = tb0Var2;
        this.c = j04Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa4)) {
            return false;
        }
        xa4 xa4Var = (xa4) obj;
        return vc0.f(this.a, xa4Var.a) && vc0.f(this.b, xa4Var.b) && this.c == xa4Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + c21.a(this.b.a, this.a.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GlbAsset(assetId=" + this.a + ", avatarId=" + this.b + ", assetType=" + this.c + ')';
    }
}
