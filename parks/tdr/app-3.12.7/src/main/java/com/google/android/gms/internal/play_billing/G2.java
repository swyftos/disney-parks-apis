package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class G2 extends H2 {
    G2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final double a(Object obj, long j10) {
        return Double.longBitsToDouble(this.f28785a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final float b(Object obj, long j10) {
        return Float.intBitsToFloat(this.f28785a.getInt(obj, j10));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.I2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.I2.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z10' boolean)' in method call: com.google.android.gms.internal.play_billing.I2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z10' boolean)' in method call: com.google.android.gms.internal.play_billing.I2.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.play_billing.H2
    public final void c(Object obj, long j10, boolean z10) {
        if (I2.f28794h) {
            I2.n(obj, j10, z10);
        } else {
            I2.o(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final void d(Object obj, long j10, byte b10) {
        if (I2.f28794h) {
            I2.d(obj, j10, b10);
        } else {
            I2.e(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final void e(Object obj, long j10, double d10) {
        this.f28785a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final void f(Object obj, long j10, float f10) {
        this.f28785a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final boolean g(Object obj, long j10) {
        return I2.f28794h ? I2.y(obj, j10) : I2.z(obj, j10);
    }
}
