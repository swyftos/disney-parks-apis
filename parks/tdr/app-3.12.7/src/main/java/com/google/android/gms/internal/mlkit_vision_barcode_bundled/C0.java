package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C0 extends B0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f27744c;

    C0(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f27744c = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.B0
    final boolean K(D0 d10, int i10, int i11) {
        if (i11 > d10.h()) {
            throw new IllegalArgumentException("Length too large: " + i11 + h());
        }
        int i12 = i10 + i11;
        if (i12 > d10.h()) {
            throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + d10.h());
        }
        if (!(d10 instanceof C0)) {
            return d10.s(i10, i12).equals(s(0, i11));
        }
        C0 c10 = (C0) d10;
        byte[] bArr = this.f27744c;
        byte[] bArr2 = c10.f27744c;
        int iM = M() + i11;
        int iM2 = M();
        int iM3 = c10.M() + i10;
        while (iM2 < iM) {
            if (bArr[iM2] != bArr2[iM3]) {
                return false;
            }
            iM2++;
            iM3++;
        }
        return true;
    }

    protected int M() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public byte a(int i10) {
        return this.f27744c[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    byte d(int i10) {
        return this.f27744c[i10];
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
        C0 c10 = (C0) obj;
        int iX = x();
        int iX2 = c10.x();
        if (iX == 0 || iX2 == 0 || iX == iX2) {
            return K(c10, 0, h());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public int h() {
        return this.f27744c.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected void i(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f27744c, i10, bArr, i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int n(int i10, int i11, int i12) {
        return C2900m1.b(i10, this.f27744c, M() + i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int r(int i10, int i11, int i12) {
        int iM = M() + i11;
        return B2.f(i10, this.f27744c, iM, i12 + iM);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final D0 s(int i10, int i11) {
        int iW = D0.w(i10, i11, h());
        return iW == 0 ? D0.f27767b : new C2958y0(this.f27744c, M() + i10, iW);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final String t(Charset charset) {
        return new String(this.f27744c, M(), h(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final void u(C2938u0 c2938u0) throws IOException {
        ((I0) c2938u0).D(this.f27744c, M(), h());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean v() {
        int iM = M();
        return B2.g(this.f27744c, iM, h() + iM);
    }
}
