package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C1185b1 extends AbstractC1180a1 {
    protected final byte[] c;

    C1185b1(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    public byte a(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    byte d(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1195d1) || g() != ((AbstractC1195d1) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof C1185b1)) {
            return obj.equals(this);
        }
        C1185b1 c1185b1 = (C1185b1) obj;
        int iN = n();
        int iN2 = c1185b1.n();
        if (iN != 0 && iN2 != 0 && iN != iN2) {
            return false;
        }
        int iG = g();
        if (iG > c1185b1.g()) {
            throw new IllegalArgumentException("Length too large: " + iG + g());
        }
        if (iG > c1185b1.g()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iG + ", " + c1185b1.g());
        }
        byte[] bArr = this.c;
        byte[] bArr2 = c1185b1.c;
        c1185b1.s();
        int i = 0;
        int i2 = 0;
        while (i < iG) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    public int g() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    protected final int h(int i, int i2, int i3) {
        return J1.b(i, this.c, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    public final AbstractC1195d1 i(int i, int i2) {
        int iK = AbstractC1195d1.k(0, i2, g());
        return iK == 0 ? AbstractC1195d1.b : new X0(this.c, 0, iK);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1195d1
    final void j(T0 t0) throws IOException {
        ((C1215h1) t0).D(this.c, 0, g());
    }

    protected int s() {
        return 0;
    }
}
