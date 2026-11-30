package com.snap.camerakit.internal;

import android.graphics.PointF;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o9 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final PointF e;
    public final PointF f;
    public final PointF g;
    public final PointF h;
    public final PointF i;

    public o9(float f, float f2, float f3, float f4, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = pointF;
        this.f = pointF2;
        this.g = pointF3;
        this.h = pointF4;
        this.i = pointF5;
        if (f3 < 0.0f || f4 < 0.0f) {
            throw new IllegalArgumentException(("Bad face bounding box. Origin: [" + f + ' ' + f2 + "], size: [" + f3 + ' ' + f4 + ']').toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o9)) {
            return false;
        }
        o9 o9Var = (o9) obj;
        return Float.compare(this.a, o9Var.a) == 0 && Float.compare(this.b, o9Var.b) == 0 && Float.compare(this.c, o9Var.c) == 0 && Float.compare(this.d, o9Var.d) == 0 && vc0.f(this.e, o9Var.e) && vc0.f(this.f, o9Var.f) && vc0.f(this.g, o9Var.g) && vc0.f(this.h, o9Var.h) && vc0.f(this.i, o9Var.i);
    }

    public final int hashCode() {
        int iA = bx1.a(bx1.a(bx1.a(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
        PointF pointF = this.e;
        int iHashCode = (iA + (pointF == null ? 0 : pointF.hashCode())) * 31;
        PointF pointF2 = this.f;
        int iHashCode2 = (iHashCode + (pointF2 == null ? 0 : pointF2.hashCode())) * 31;
        PointF pointF3 = this.g;
        int iHashCode3 = (iHashCode2 + (pointF3 == null ? 0 : pointF3.hashCode())) * 31;
        PointF pointF4 = this.h;
        int iHashCode4 = (iHashCode3 + (pointF4 == null ? 0 : pointF4.hashCode())) * 31;
        PointF pointF5 = this.i;
        return iHashCode4 + (pointF5 != null ? pointF5.hashCode() : 0);
    }

    public final String toString() {
        return "Face(x=" + this.a + ", y=" + this.b + ", width=" + this.c + ", height=" + this.d + ", leftEye=" + this.e + ", rightEye=" + this.f + ", nose=" + this.g + ", leftMouthCorner=" + this.h + ", rightMouthCorner=" + this.i + ')';
    }
}
