package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class I0 extends K0 {
    private final byte[] d;
    private final int e;
    private int f;

    I0(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    public final void D(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    public final void E(String str) throws IOException {
        int i = this.f;
        try {
            int iA = K0.a(str.length() * 3);
            int iA2 = K0.a(str.length());
            if (iA2 != iA) {
                w(B2.e(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = B2.d(str, bArr, i2, this.e - i2);
                return;
            }
            int i3 = i + iA2;
            this.f = i3;
            int iD = B2.d(str, this.d, i3, this.e - i3);
            this.f = i;
            w((iD - i) - iA2);
            this.f = iD;
        } catch (A2 e) {
            this.f = i;
            d(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzdl(e2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final int f() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void g(byte b) throws IOException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void h(int i, boolean z) throws IOException {
        w(i << 3);
        g(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void i(int i, D0 d0) throws IOException {
        w((i << 3) | 2);
        w(d0.h());
        d0.u(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void j(int i, int i2) throws IOException {
        w((i << 3) | 5);
        k(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void k(int i) throws IOException {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i9 = i2 + 3;
            this.f = i9;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i9] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void l(int i, long j) throws IOException {
        w((i << 3) | 1);
        m(j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void m(long j) throws IOException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i9 = i + 4;
            this.f = i9;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i10 = i + 5;
            this.f = i10;
            bArr[i9] = (byte) (((int) (j >> 32)) & 255);
            int i11 = i + 6;
            this.f = i11;
            bArr[i10] = (byte) (((int) (j >> 40)) & 255);
            int i12 = i + 7;
            this.f = i12;
            bArr[i11] = (byte) (((int) (j >> 48)) & 255);
            this.f = i + 8;
            bArr[i12] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void n(int i, int i2) throws IOException {
        w(i << 3);
        o(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void o(int i) throws IOException {
        if (i >= 0) {
            w(i);
        } else {
            y(i);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void p(byte[] bArr, int i, int i2) throws IOException {
        D(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    final void q(int i, I1 i1, InterfaceC1057b2 interfaceC1057b2) throws IOException {
        w((i << 3) | 2);
        w(((AbstractC1115n0) i1).a(interfaceC1057b2));
        interfaceC1057b2.h(i1, this.a);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void r(int i, I1 i1) throws IOException {
        w(11);
        v(2, i);
        w(26);
        w(i1.p());
        i1.b(this);
        w(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void s(int i, D0 d0) throws IOException {
        w(11);
        v(2, i);
        i(3, d0);
        w(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void t(int i, String str) throws IOException {
        w((i << 3) | 2);
        E(str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void u(int i, int i2) throws IOException {
        w((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void v(int i, int i2) throws IOException {
        w(i << 3);
        w(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void w(int i) throws IOException {
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                bArr[i2] = (byte) ((i | 128) & 255);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr2 = this.d;
        int i3 = this.f;
        this.f = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void x(int i, long j) throws IOException {
        w(i << 3);
        y(j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K0
    public final void y(long j) throws IOException {
        if (!K0.c || this.e - this.f < 10) {
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr = this.d;
                    int i = this.f;
                    this.f = i + 1;
                    bArr[i] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            bArr2[i2] = (byte) j;
            return;
        }
        while (true) {
            int i3 = (int) j;
            if ((j & (-128)) == 0) {
                byte[] bArr3 = this.d;
                int i4 = this.f;
                this.f = i4 + 1;
                C1156v2.s(bArr3, i4, (byte) i3);
                return;
            }
            byte[] bArr4 = this.d;
            int i9 = this.f;
            this.f = i9 + 1;
            C1156v2.s(bArr4, i9, (byte) ((i3 | 128) & 255));
            j >>>= 7;
        }
    }
}
