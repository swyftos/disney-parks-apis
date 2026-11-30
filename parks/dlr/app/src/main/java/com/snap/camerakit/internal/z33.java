package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z33 {
    public final t6 a;
    public final String b;
    public final tb0 c;
    public final fx1 d;

    public z33(t6 t6Var, String str, tb0 tb0Var, fx1 fx1Var) {
        this.a = t6Var;
        this.b = str;
        this.c = tb0Var;
        this.d = fx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z33)) {
            return false;
        }
        z33 z33Var = (z33) obj;
        return vc0.f(this.a, z33Var.a) && vc0.f(this.b, z33Var.b) && vc0.f(this.c, z33Var.c) && vc0.f(this.d, z33Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        String str = this.b;
        int iA = c21.a(this.c.a, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        fx1 fx1Var = this.d;
        return iA + (fx1Var != null ? fx1Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(uri=" + this.a + ", sha256=" + this.b + ", originId=" + this.c + ", encryptionAlgorithm=" + this.d + ')';
    }
}
