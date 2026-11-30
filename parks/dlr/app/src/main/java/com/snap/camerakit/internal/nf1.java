package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nf1 extends pz1 {
    public final tb0 a;
    public final gr b;
    public final gr c;
    public final int d;

    public nf1(tb0 tb0Var, gr grVar, int i) {
        ea4 ea4Var = ea4.a;
        vc0.j(grVar, "thumbnailUri");
        this.a = tb0Var;
        this.b = ea4Var;
        this.c = grVar;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.pz1
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf1)) {
            return false;
        }
        nf1 nf1Var = (nf1) obj;
        return vc0.f(this.a, nf1Var.a) && vc0.f(this.b, nf1Var.b) && vc0.f(this.c, nf1Var.c) && this.d == nf1Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresetImage(id=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", thumbnailUri=");
        sb.append(this.c);
        sb.append(", index=");
        return uh0.a(sb, this.d, ')');
    }
}
