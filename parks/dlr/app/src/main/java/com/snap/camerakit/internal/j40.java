package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j40 extends so0 {
    public final st1 b;
    public final y83 c;

    public j40(st1 st1Var, y83 y83Var) {
        super(st1Var.a);
        this.b = st1Var;
        this.c = y83Var;
    }

    @Override // com.snap.camerakit.internal.so0
    public final st1 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j40)) {
            return false;
        }
        j40 j40Var = (j40) obj;
        return vc0.f(this.b, j40Var.b) && vc0.f(this.c, j40Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Layer(request=" + this.b + ", renderPosition=" + this.c + ')';
    }
}
