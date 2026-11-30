package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b95 extends t {
    public final boolean a;
    public final float b;
    public final float c;

    public b95(boolean z, float f, float f2) {
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b95)) {
            return false;
        }
        b95 b95Var = (b95) obj;
        return this.a == b95Var.a && Float.compare(-1.0f, -1.0f) == 0 && Float.compare(this.b, b95Var.b) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(this.c, b95Var.c) == 0;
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
        return Float.hashCode(this.c) + bx1.a(bx1.a(bx1.a(r0 * 31, -1.0f, 31), this.b, 31), 1.0f, 31);
    }

    public final String toString() {
        return "Keyboard(isEnabled=" + this.a + ", bottomLeftX=-1.0, bottomLeftY=" + this.b + ", topRightX=1.0, topRightY=" + this.c + ')';
    }
}
