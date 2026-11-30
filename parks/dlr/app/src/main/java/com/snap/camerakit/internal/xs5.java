package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xs5 extends t {
    public final boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public xs5(boolean z, float f, float f2, float f3, float f4) {
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xs5)) {
            return false;
        }
        xs5 xs5Var = (xs5) obj;
        return this.a == xs5Var.a && Float.compare(this.b, xs5Var.b) == 0 && Float.compare(this.c, xs5Var.c) == 0 && Float.compare(this.d, xs5Var.d) == 0 && Float.compare(this.e, xs5Var.e) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return Float.hashCode(this.e) + bx1.a(bx1.a(bx1.a(r0 * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        return "RoundButton(isEnabled=" + this.a + ", bottomLeftX=" + this.b + ", bottomLeftY=" + this.c + ", topRightX=" + this.d + ", topRightY=" + this.e + ')';
    }
}
