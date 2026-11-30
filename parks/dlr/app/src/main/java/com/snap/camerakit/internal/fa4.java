package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fa4 extends hw4 {
    public final ly3 a;
    public final vz2 b;
    public final vz2 c;

    public fa4(ly3 ly3Var, vz2 vz2Var, vz2 vz2Var2) {
        vc0.j(ly3Var, "cameraFacing");
        vc0.j(vz2Var2, "previewSize");
        this.a = ly3Var;
        this.b = vz2Var;
        this.c = vz2Var2;
    }

    @Override // com.snap.camerakit.internal.i65
    public final ly3 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.hw4
    public final vz2 b() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.hw4
    public final vz2 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa4)) {
            return false;
        }
        fa4 fa4Var = (fa4) obj;
        return this.a == fa4Var.a && vc0.f(this.b, fa4Var.b) && vc0.f(this.c, fa4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Preview(cameraFacing=" + this.a + ", inputSize=" + this.b + ", previewSize=" + this.c + ')';
    }
}
