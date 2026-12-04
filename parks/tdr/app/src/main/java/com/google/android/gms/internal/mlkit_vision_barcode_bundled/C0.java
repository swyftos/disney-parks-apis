package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C0 extends B0 {
    protected final byte[] c;

    C0(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.B0
    final boolean K(D0 d0, int i, int i2) {
        if (i2 > d0.h()) {
            throw new IllegalArgumentException("Length too large: " + i2 + h());
        }
        int i3 = i + i2;
        if (i3 > d0.h()) {
            throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + d0.h());
        }
        if (!(d0 instanceof C0)) {
            return d0.s(i, i3).equals(s(0, i2));
        }
        C0 c0 = (C0) d0;
        byte[] bArr = this.c;
        byte[] bArr2 = c0.c;
        int iL = L() + i2;
        int iL2 = L();
        int iL3 = c0.L() + i;
        while (iL2 < iL) {
            if (bArr[iL2] != bArr2[iL3]) {
                return false;
            }
            iL2++;
            iL3++;
        }
        return true;
    }

    protected int L() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public byte a(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    byte d(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D0) || h() != ((D0) obj).h()) {
            return false;
        }
        if (h() == 0) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return obj.equals(this);
        }
        C0 c0 = (C0) obj;
        int iX = x();
        int iX2 = c0.x();
        if (iX == 0 || iX2 == 0 || iX == iX2) {
            return K(c0, 0, h());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public int h() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected void i(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.c, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int n(int i, int i2, int i3) {
        return C1111m1.b(i, this.c, L() + i2, i3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int r(int i, int i2, int i3) {
        int iL = L() + i2;
        return B2.f(i, this.c, iL, i3 + iL);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final D0 s(int i, int i2) {
        int iW = D0.w(i, i2, h());
        return iW == 0 ? D0.b : new C1169y0(this.c, L() + i, iW);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final String t(Charset charset) {
        return new String(this.c, L(), h(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final void u(C1149u0 c1149u0) throws IOException {
        ((I0) c1149u0).D(this.c, L(), h());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean v() {
        int iL = L();
        return B2.g(this.c, iL, h() + iL);
    }
}
