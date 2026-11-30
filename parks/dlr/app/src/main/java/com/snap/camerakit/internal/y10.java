package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y10 extends gm0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public y10(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y10)) {
            return false;
        }
        y10 y10Var = (y10) obj;
        return Float.compare(this.a, y10Var.a) == 0 && Float.compare(this.b, y10Var.b) == 0 && Float.compare(this.c, y10Var.c) == 0 && Float.compare(this.d, y10Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + bx1.a(bx1.a(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "Frame(left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ')';
    }
}
