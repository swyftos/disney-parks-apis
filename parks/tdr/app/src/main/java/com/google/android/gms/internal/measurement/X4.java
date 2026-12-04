package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X4 extends Y4 {
    X4(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.Z4.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.Z4.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.measurement.Z4.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.measurement.Z4.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.Y4
    public final void c(Object obj, long j, boolean z) {
        if (Z4.h) {
            Z4.n(obj, j, z);
        } else {
            Z4.o(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final void d(Object obj, long j, byte b) {
        if (Z4.h) {
            Z4.d(obj, j, b);
        } else {
            Z4.e(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final void e(Object obj, long j, double d) {
        o(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final void f(Object obj, long j, float f) {
        n(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final boolean g(Object obj, long j) {
        return Z4.h ? Z4.y(obj, j) : Z4.z(obj, j);
    }
}
