package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X4 extends Y4 {
    X4(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final double a(Object obj, long j10) {
        return Double.longBitsToDouble(k(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final float b(Object obj, long j10) {
        return Float.intBitsToFloat(j(obj, j10));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.Z4.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.Z4.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z10' boolean)' in method call: com.google.android.gms.internal.measurement.Z4.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z10' boolean)' in method call: com.google.android.gms.internal.measurement.Z4.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.Y4
    public final void c(Object obj, long j10, boolean z10) {
        if (Z4.f27342h) {
            Z4.n(obj, j10, z10);
        } else {
            Z4.o(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final void d(Object obj, long j10, byte b10) {
        if (Z4.f27342h) {
            Z4.d(obj, j10, b10);
        } else {
            Z4.e(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final void e(Object obj, long j10, double d10) {
        o(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final void f(Object obj, long j10, float f10) {
        n(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final boolean g(Object obj, long j10) {
        return Z4.f27342h ? Z4.y(obj, j10) : Z4.z(obj, j10);
    }
}
