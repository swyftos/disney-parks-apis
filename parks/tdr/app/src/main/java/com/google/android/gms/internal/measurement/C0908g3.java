package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C0908g3 extends AbstractC0892e3 {
    protected final byte[] e;

    C0908g3(byte[] bArr) {
        bArr.getClass();
        this.e = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    public byte a(int i) {
        return this.e[i];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    byte d(int i) {
        return this.e[i];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0932j3) || g() != ((AbstractC0932j3) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof C0908g3)) {
            return obj.equals(this);
        }
        C0908g3 c0908g3 = (C0908g3) obj;
        int iS = s();
        int iS2 = c0908g3.s();
        if (iS != 0 && iS2 != 0 && iS != iS2) {
            return false;
        }
        int iG = g();
        if (iG > c0908g3.g()) {
            throw new IllegalArgumentException("Length too large: " + iG + g());
        }
        if (iG > c0908g3.g()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iG + ", " + c0908g3.g());
        }
        byte[] bArr = this.e;
        byte[] bArr2 = c0908g3.e;
        c0908g3.w();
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

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    public int g() {
        return this.e.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    protected final int h(int i, int i2, int i3) {
        return Q3.d(i, this.e, 0, i3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    public final AbstractC0932j3 i(int i, int i2) {
        int iR = AbstractC0932j3.r(0, i2, g());
        return iR == 0 ? AbstractC0932j3.b : new C0876c3(this.e, 0, iR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    protected final String j(Charset charset) {
        return new String(this.e, 0, g(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    final void k(Y2 y2) throws IOException {
        ((C0970o3) y2).E(this.e, 0, g());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0932j3
    public final boolean n() {
        return C0902f5.f(this.e, 0, g());
    }

    protected int w() {
        return 0;
    }
}
