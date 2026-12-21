package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I0 extends K0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f27785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f27786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27787f;

    I0(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f27785d = bArr;
        this.f27787f = 0;
        this.f27786e = i11;
    }

    public final void D(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, i10, this.f27785d, this.f27787f, i11);
            this.f27787f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27787f), Integer.valueOf(this.f27786e), Integer.valueOf(i11)), e10);
        }
    }

    public final void E(String str) throws IOException {
        int i10 = this.f27787f;
        try {
            int iA = K0.a(str.length() * 3);
            int iA2 = K0.a(str.length());
            if (iA2 != iA) {
                w(B2.e(str));
                byte[] bArr = this.f27785d;
                int i11 = this.f27787f;
                this.f27787f = B2.d(str, bArr, i11, this.f27786e - i11);
                return;
            }
            int i12 = i10 + iA2;
            this.f27787f = i12;
            int iD = B2.d(str, this.f27785d, i12, this.f27786e - i12);
            this.f27787f = i10;
            w((iD - i10) - iA2);
            this.f27787f = iD;
        } catch (A2 e10) {
            this.f27787f = i10;
            d(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new zzdl(e11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final int f() {
        return this.f27786e - this.f27787f;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void g(byte b10) throws IOException {
        try {
            byte[] bArr = this.f27785d;
            int i10 = this.f27787f;
            this.f27787f = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27787f), Integer.valueOf(this.f27786e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void h(int i10, boolean z10) throws IOException {
        w(i10 << 3);
        g(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void i(int i10, D0 d10) throws IOException {
        w((i10 << 3) | 2);
        w(d10.h());
        d10.u(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void j(int i10, int i11) throws IOException {
        w((i10 << 3) | 5);
        k(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void k(int i10) throws IOException {
        try {
            byte[] bArr = this.f27785d;
            int i11 = this.f27787f;
            int i12 = i11 + 1;
            this.f27787f = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f27787f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f27787f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f27787f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27787f), Integer.valueOf(this.f27786e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void l(int i10, long j10) throws IOException {
        w((i10 << 3) | 1);
        m(j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void m(long j10) throws IOException {
        try {
            byte[] bArr = this.f27785d;
            int i10 = this.f27787f;
            int i11 = i10 + 1;
            this.f27787f = i11;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i10 + 2;
            this.f27787f = i12;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i10 + 3;
            this.f27787f = i13;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i10 + 4;
            this.f27787f = i14;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i10 + 5;
            this.f27787f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f27787f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f27787f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f27787f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27787f), Integer.valueOf(this.f27786e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void n(int i10, int i11) throws IOException {
        w(i10 << 3);
        o(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void o(int i10) throws IOException {
        if (i10 >= 0) {
            w(i10);
        } else {
            y(i10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void p(byte[] bArr, int i10, int i11) throws IOException {
        D(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    final void q(int i10, I1 i11, InterfaceC2846b2 interfaceC2846b2) throws IOException {
        w((i10 << 3) | 2);
        w(((AbstractC2904n0) i11).a(interfaceC2846b2));
        interfaceC2846b2.h(i11, this.f27791a);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void r(int i10, I1 i11) throws IOException {
        w(11);
        v(2, i10);
        w(26);
        w(i11.p());
        i11.b(this);
        w(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void s(int i10, D0 d10) throws IOException {
        w(11);
        v(2, i10);
        i(3, d10);
        w(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void t(int i10, String str) throws IOException {
        w((i10 << 3) | 2);
        E(str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void u(int i10, int i11) throws IOException {
        w((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void v(int i10, int i11) throws IOException {
        w(i10 << 3);
        w(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void w(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            try {
                byte[] bArr = this.f27785d;
                int i11 = this.f27787f;
                this.f27787f = i11 + 1;
                bArr[i11] = (byte) ((i10 | 128) & 255);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27787f), Integer.valueOf(this.f27786e), 1), e10);
            }
        }
        byte[] bArr2 = this.f27785d;
        int i12 = this.f27787f;
        this.f27787f = i12 + 1;
        bArr2[i12] = (byte) i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void x(int i10, long j10) throws IOException {
        w(i10 << 3);
        y(j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void y(long j10) throws IOException {
        if (!K0.f27790c || this.f27786e - this.f27787f < 10) {
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f27785d;
                    int i10 = this.f27787f;
                    this.f27787f = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27787f), Integer.valueOf(this.f27786e), 1), e10);
                }
            }
            byte[] bArr2 = this.f27785d;
            int i11 = this.f27787f;
            this.f27787f = i11 + 1;
            bArr2[i11] = (byte) j10;
            return;
        }
        while (true) {
            int i12 = (int) j10;
            if ((j10 & (-128)) == 0) {
                byte[] bArr3 = this.f27785d;
                int i13 = this.f27787f;
                this.f27787f = i13 + 1;
                C2945v2.s(bArr3, i13, (byte) i12);
                return;
            }
            byte[] bArr4 = this.f27785d;
            int i14 = this.f27787f;
            this.f27787f = i14 + 1;
            C2945v2.s(bArr4, i14, (byte) ((i12 | 128) & 255));
            j10 >>>= 7;
        }
    }
}
