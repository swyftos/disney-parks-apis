package com.snap.camerakit.internal;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xf1 extends zz1 {
    public xf1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void d(Object obj, long j, byte b) {
        if (ca2.g) {
            ca2.e(obj, j, b);
        } else {
            ca2.o(obj, j, b);
        }
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void e(Object obj, long j, double d) {
        h(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void f(Object obj, long j, float f) {
        g(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void i(Object obj, long j, boolean z) {
        if (ca2.g) {
            ca2.e(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            ca2.o(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.snap.camerakit.internal.zz1
    public final boolean k(Object obj, long j) {
        if (ca2.g) {
            return ca2.a(obj, j) != 0;
        }
        return ca2.l(obj, j) != 0;
    }

    @Override // com.snap.camerakit.internal.zz1
    public final byte l(Object obj, long j) {
        return ca2.g ? ca2.a(obj, j) : ca2.l(obj, j);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final boolean n() {
        return false;
    }

    @Override // com.snap.camerakit.internal.zz1
    public final double o(Object obj, long j) {
        return Double.longBitsToDouble(r(obj, j));
    }

    @Override // com.snap.camerakit.internal.zz1
    public final float p(Object obj, long j) {
        return Float.intBitsToFloat(q(obj, j));
    }
}
