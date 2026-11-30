package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sj {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj)) {
            return false;
        }
        sj sjVar = (sj) obj;
        return Float.compare(this.a, sjVar.a) == 0 && Float.compare(this.b, sjVar.b) == 0 && Float.compare(this.c, sjVar.c) == 0 && Float.compare(this.d, sjVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + bx1.a(bx1.a(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "Face(x=" + this.a + ", y=" + this.b + ", width=" + this.c + ", height=" + this.d + ')';
    }
}
