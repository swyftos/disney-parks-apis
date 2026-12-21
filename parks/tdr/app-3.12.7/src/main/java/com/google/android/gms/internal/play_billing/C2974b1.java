package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C2974b1 extends AbstractC2969a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f29077c;

    C2974b1(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f29077c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    public byte a(int i10) {
        return this.f29077c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    byte d(int i10) {
        return this.f29077c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2984d1) || g() != ((AbstractC2984d1) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof C2974b1)) {
            return obj.equals(this);
        }
        C2974b1 c2974b1 = (C2974b1) obj;
        int iN = n();
        int iN2 = c2974b1.n();
        if (iN != 0 && iN2 != 0 && iN != iN2) {
            return false;
        }
        int iG = g();
        if (iG > c2974b1.g()) {
            throw new IllegalArgumentException("Length too large: " + iG + g());
        }
        if (iG > c2974b1.g()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iG + ", " + c2974b1.g());
        }
        byte[] bArr = this.f29077c;
        byte[] bArr2 = c2974b1.f29077c;
        c2974b1.s();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iG) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    public int g() {
        return this.f29077c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    protected final int h(int i10, int i11, int i12) {
        return J1.b(i10, this.f29077c, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    public final AbstractC2984d1 i(int i10, int i11) {
        int iK = AbstractC2984d1.k(0, i11, g());
        return iK == 0 ? AbstractC2984d1.f29088b : new X0(this.f29077c, 0, iK);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2984d1
    final void j(T0 t10) throws IOException {
        ((C3004h1) t10).D(this.f29077c, 0, g());
    }

    protected int s() {
        return 0;
    }
}
