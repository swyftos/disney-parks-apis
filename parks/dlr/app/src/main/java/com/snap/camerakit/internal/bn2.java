package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bn2 extends di3 {
    public final o00 a;

    public bn2(o00 o00Var) {
        vc0.j(o00Var, "boundaries");
        this.a = o00Var;
    }

    @Override // com.snap.camerakit.internal.di3
    public final o00 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bn2) && vc0.f(this.a, ((bn2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Keyboard(boundaries=" + this.a + ')';
    }
}
