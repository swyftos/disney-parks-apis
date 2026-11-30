package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ug {
    public final vz2 a;
    public final vz2 b;

    public ug(vz2 vz2Var, vz2 vz2Var2) {
        vc0.j(vz2Var, "inputSize");
        vc0.j(vz2Var2, "previewSize");
        this.a = vz2Var;
        this.b = vz2Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug)) {
            return false;
        }
        ug ugVar = (ug) obj;
        return vc0.f(this.a, ugVar.a) && vc0.f(this.b, ugVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CameraSizeProperties(inputSize=" + this.a + ", previewSize=" + this.b + ')';
    }
}
