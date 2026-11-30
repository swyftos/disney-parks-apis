package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a73 extends di3 {
    public final o00 a;

    public a73(o00 o00Var) {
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
        return (obj instanceof a73) && vc0.f(this.a, ((a73) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TopBar(boundaries=" + this.a + ')';
    }
}
