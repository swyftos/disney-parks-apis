package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class st {
    public final Object a;
    public final fj b;

    public st(Object obj, fj fjVar) {
        vc0.j(obj, "key");
        this.a = obj;
        this.b = fjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st)) {
            return false;
        }
        st stVar = (st) obj;
        return vc0.f(this.a, stVar.a) && vc0.f(this.b, stVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        fj fjVar = this.b;
        return iHashCode + (fjVar == null ? 0 : fjVar.hashCode());
    }

    public final String toString() {
        return "LayerFilterApplicatorHolder(key=" + this.a + ", filterApplicator=" + this.b + ')';
    }
}
