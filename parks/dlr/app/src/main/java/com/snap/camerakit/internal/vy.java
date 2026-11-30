package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vy extends cj0 {
    public final gr a;
    public final int b;
    public final int c;
    public final br3 d;

    public vy(gr grVar, int i, int i2, br3 br3Var) {
        vc0.j(br3Var, "rotation");
        this.a = grVar;
        this.b = i;
        this.c = i2;
        this.d = br3Var;
    }

    @Override // com.snap.camerakit.internal.cj0
    public final br3 a() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.cj0
    public final gr b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy)) {
            return false;
        }
        vy vyVar = (vy) obj;
        return vc0.f(this.a, vyVar.a) && this.b == vyVar.b && this.c == vyVar.c && this.d == vyVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + xn2.a(this.c, xn2.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Original(uri=" + this.a + ", height=" + this.b + ", width=" + this.c + ", rotation=" + this.d + ')';
    }
}
