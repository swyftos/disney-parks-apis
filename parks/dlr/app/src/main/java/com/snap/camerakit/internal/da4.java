package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class da4 {
    public final int a;
    public final int b;
    public final f23 c;

    public da4(int i, int i2, f23 f23Var) {
        vc0.j(f23Var, "textureType");
        this.a = i;
        this.b = i2;
        this.c = f23Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da4)) {
            return false;
        }
        da4 da4Var = (da4) obj;
        return this.a == da4Var.a && this.b == da4Var.b && this.c == da4Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + xn2.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "InputParams(width=" + this.a + ", height=" + this.b + ", textureType=" + this.c + ')';
    }
}
