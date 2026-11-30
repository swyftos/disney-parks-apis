package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tg4 {
    public final tb0 a;
    public final gl0 b;
    public final kw0 c;

    public tg4(tb0 tb0Var, gl0 gl0Var, kw0 kw0Var) {
        this.a = tb0Var;
        this.b = gl0Var;
        this.c = kw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg4)) {
            return false;
        }
        tg4 tg4Var = (tg4) obj;
        return vc0.f(this.a, tg4Var.a) && vc0.f(this.b, tg4Var.b) && vc0.f(this.c, tg4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AssetCacheKey(assetId=" + this.a + ", type=" + this.b + ", avatarId=" + this.c + ')';
    }
}
