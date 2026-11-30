package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cw4 extends sb0 {
    public final String a;
    public final float b;
    public final vz2 c;
    public final int d;
    public final int e;
    public final long f;

    public cw4(String str, float f, vz2 vz2Var, int i, int i2, long j) {
        this.a = str;
        this.b = f;
        this.c = vz2Var;
        this.d = i;
        this.e = i2;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw4)) {
            return false;
        }
        cw4 cw4Var = (cw4) obj;
        return vc0.f(this.a, cw4Var.a) && Float.compare(this.b, cw4Var.b) == 0 && vc0.f(this.c, cw4Var.c) && this.d == cw4Var.d && this.e == cw4Var.e && this.f == cw4Var.f;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + xn2.a(this.e, xn2.a(this.d, (this.c.hashCode() + bx1.a(this.a.hashCode() * 31, this.b, 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayInfo(tag=");
        sb.append(this.a);
        sb.append(", sizeInches=");
        sb.append(this.b);
        sb.append(", resolution=");
        sb.append(this.c);
        sb.append(", densityDpi=");
        sb.append(this.d);
        sb.append(", rotationDegrees=");
        sb.append(this.e);
        sb.append(", timestamp=");
        return w95.a(sb, this.f, ')');
    }
}
