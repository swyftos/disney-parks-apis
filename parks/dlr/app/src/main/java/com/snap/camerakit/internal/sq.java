package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sq extends ib0 {
    public final t6 a;

    public sq(t6 t6Var) {
        this.a = t6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sq) && vc0.f(this.a, ((sq) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "ByUri(uri=" + this.a + ')';
    }
}
