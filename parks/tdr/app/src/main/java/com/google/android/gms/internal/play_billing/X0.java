package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X0 extends C1185b1 {
    private final int d;

    X0(byte[] bArr, int i, int i2) {
        super(bArr);
        AbstractC1195d1.k(0, i2, bArr.length);
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.C1185b1, com.google.android.gms.internal.play_billing.AbstractC1195d1
    public final byte a(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.play_billing.C1185b1, com.google.android.gms.internal.play_billing.AbstractC1195d1
    final byte d(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.play_billing.C1185b1, com.google.android.gms.internal.play_billing.AbstractC1195d1
    public final int g() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.play_billing.C1185b1
    protected final int s() {
        return 0;
    }
}
