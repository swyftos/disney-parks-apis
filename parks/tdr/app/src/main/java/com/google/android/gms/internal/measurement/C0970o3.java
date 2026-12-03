package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0970o3 extends AbstractC0984q3 {
    private final byte[] d;
    private final int e;
    private int f;

    C0970o3(byte[] bArr, int i, int i2) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    public final void E(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    public final void F(String str) throws IOException {
        int i = this.f;
        try {
            int iA = AbstractC0984q3.a(str.length() * 3);
            int iA2 = AbstractC0984q3.a(str.length());
            if (iA2 != iA) {
                u(C0902f5.c(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = C0902f5.b(str, bArr, i2, this.e - i2);
                return;
            }
            int i3 = i + iA2;
            this.f = i3;
            int iB = C0902f5.b(str, this.d, i3, this.e - i3);
            this.f = i;
            u((iB - i) - iA2);
            this.f = iB;
        } catch (C0894e5 e) {
            this.f = i;
            e(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzjj(e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final int g() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void h(byte b) throws IOException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void i(int i, boolean z) throws IOException {
        u(i << 3);
        h(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void j(int i, AbstractC0932j3 abstractC0932j3) throws IOException {
        u((i << 3) | 2);
        u(abstractC0932j3.g());
        abstractC0932j3.k(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void k(int i, int i2) throws IOException {
        u((i << 3) | 5);
        l(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void l(int i) throws IOException {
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
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void m(int i, long j) throws IOException {
        u((i << 3) | 1);
        n(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void n(long j) throws IOException {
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
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void o(int i, int i2) throws IOException {
        u(i << 3);
        p(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void p(int i) throws IOException {
        if (i >= 0) {
            u(i);
        } else {
            w(i);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void q(byte[] bArr, int i, int i2) throws IOException {
        E(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void r(int i, String str) throws IOException {
        u((i << 3) | 2);
        F(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void s(int i, int i2) throws IOException {
        u((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void t(int i, int i2) throws IOException {
        u(i << 3);
        u(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void u(int i) throws IOException {
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                bArr[i2] = (byte) ((i & 127) | 128);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr2 = this.d;
        int i3 = this.f;
        this.f = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void v(int i, long j) throws IOException {
        u(i << 3);
        w(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0984q3
    public final void w(long j) throws IOException {
        if (AbstractC0984q3.c && this.e - this.f >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                Z4.s(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            Z4.s(bArr2, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                byte[] bArr3 = this.d;
                int i3 = this.f;
                this.f = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr4 = this.d;
        int i4 = this.f;
        this.f = i4 + 1;
        bArr4[i4] = (byte) j;
    }
}
