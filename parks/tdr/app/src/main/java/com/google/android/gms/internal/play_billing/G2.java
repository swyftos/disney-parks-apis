package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class G2 extends H2 {
    G2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.I2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.I2.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.play_billing.I2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.play_billing.I2.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.play_billing.H2
    public final void c(Object obj, long j, boolean z) {
        if (I2.h) {
            I2.n(obj, j, z);
        } else {
            I2.o(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final void d(Object obj, long j, byte b) {
        if (I2.h) {
            I2.d(obj, j, b);
        } else {
            I2.e(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final void e(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final void f(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.H2
    public final boolean g(Object obj, long j) {
        return I2.h ? I2.y(obj, j) : I2.z(obj, j);
    }
}
