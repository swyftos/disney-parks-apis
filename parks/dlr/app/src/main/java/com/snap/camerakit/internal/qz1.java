package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qz1 {
    public final gl0 a;
    public final tb0 b;
    public final kw0 c;
    public final kw0 d;
    public final gr e;

    public qz1(gl0 gl0Var, tb0 tb0Var, kw0 kw0Var, kw0 kw0Var2, gr grVar) {
        vc0.j(grVar, "assetUri");
        this.a = gl0Var;
        this.b = tb0Var;
        this.c = kw0Var;
        this.d = kw0Var2;
        this.e = grVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz1)) {
            return false;
        }
        qz1 qz1Var = (qz1) obj;
        return vc0.f(this.a, qz1Var.a) && vc0.f(this.b, qz1Var.b) && vc0.f(this.c, qz1Var.c) && vc0.f(this.d, qz1Var.d) && vc0.f(this.e, qz1Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + c21.a(this.b.a, this.a.hashCode() * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RemoteAssetDescriptor(assetSource=" + this.a + ", assetId=" + this.b + ", avatarId=" + this.c + ", lensId=" + this.d + ", assetUri=" + this.e + ')';
    }
}
