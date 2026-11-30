package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bm4 extends wv4 {
    public final be3 a;

    public bm4(be3 be3Var) {
        vc0.j(be3Var, "resolvable");
        this.a = be3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bm4) && vc0.f(this.a, ((bm4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object objA;
        StringBuilder sb = new StringBuilder("Cache.Miss(\n\turi=");
        gr grVar = this.a.b;
        i06 i06Var = grVar instanceof i06 ? (i06) grVar : null;
        if (i06Var == null || (objA = i06Var.a()) == null) {
            objA = this.a.b;
        }
        sb.append(objA);
        sb.append(", \n\tkey=");
        return ej1.a(sb, this.a.d, "\n)");
    }
}
