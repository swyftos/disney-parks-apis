package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jx4 extends hr5 {
    public final gr a;
    public final xm0 b;

    public jx4(gr grVar, xm0 xm0Var) {
        vc0.j(grVar, "uri");
        vc0.j(xm0Var, "payload");
        this.a = grVar;
        this.b = xm0Var;
    }

    @Override // com.snap.camerakit.internal.hr5
    public final xm0 a() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.hr5
    public final gr b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx4)) {
            return false;
        }
        jx4 jx4Var = (jx4) obj;
        return vc0.f(this.a, jx4Var.a) && vc0.f(this.b, jx4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Available(uri=" + this.a + ", payload=" + this.b + ')';
    }
}
