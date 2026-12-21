package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C2697g3 extends AbstractC2681e3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final byte[] f27425e;

    C2697g3(byte[] bArr) {
        bArr.getClass();
        this.f27425e = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    public byte a(int i10) {
        return this.f27425e[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    byte d(int i10) {
        return this.f27425e[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2721j3) || g() != ((AbstractC2721j3) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof C2697g3)) {
            return obj.equals(this);
        }
        C2697g3 c2697g3 = (C2697g3) obj;
        int iS = s();
        int iS2 = c2697g3.s();
        if (iS != 0 && iS2 != 0 && iS != iS2) {
            return false;
        }
        int iG = g();
        if (iG > c2697g3.g()) {
            throw new IllegalArgumentException("Length too large: " + iG + g());
        }
        if (iG > c2697g3.g()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iG + ", " + c2697g3.g());
        }
        byte[] bArr = this.f27425e;
        byte[] bArr2 = c2697g3.f27425e;
        c2697g3.w();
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

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    public int g() {
        return this.f27425e.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    protected final int h(int i10, int i11, int i12) {
        return Q3.d(i10, this.f27425e, 0, i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    public final AbstractC2721j3 i(int i10, int i11) {
        int iR = AbstractC2721j3.r(0, i11, g());
        return iR == 0 ? AbstractC2721j3.f27483b : new C2665c3(this.f27425e, 0, iR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    protected final String j(Charset charset) {
        return new String(this.f27425e, 0, g(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    final void k(Y2 y10) throws IOException {
        ((C2759o3) y10).E(this.f27425e, 0, g());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2721j3
    public final boolean n() {
        return C2691f5.f(this.f27425e, 0, g());
    }

    protected int w() {
        return 0;
    }
}
