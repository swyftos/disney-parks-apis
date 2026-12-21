package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X0 extends C2974b1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28910d;

    X0(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC2984d1.k(0, i11, bArr.length);
        this.f28910d = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.C2974b1, com.google.android.gms.internal.play_billing.AbstractC2984d1
    public final byte a(int i10) {
        int i11 = this.f28910d;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f29077c[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // com.google.android.gms.internal.play_billing.C2974b1, com.google.android.gms.internal.play_billing.AbstractC2984d1
    final byte d(int i10) {
        return this.f29077c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.C2974b1, com.google.android.gms.internal.play_billing.AbstractC2984d1
    public final int g() {
        return this.f28910d;
    }

    @Override // com.google.android.gms.internal.play_billing.C2974b1
    protected final int s() {
        return 0;
    }
}
