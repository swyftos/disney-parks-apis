package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2759o3 extends AbstractC2773q3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f27545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f27546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27547f;

    C2759o3(byte[] bArr, int i10, int i11) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f27545d = bArr;
        this.f27547f = 0;
        this.f27546e = i11;
    }

    public final void E(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f27545d, this.f27547f, i11);
            this.f27547f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27547f), Integer.valueOf(this.f27546e), Integer.valueOf(i11)), e10);
        }
    }

    public final void F(String str) throws IOException {
        int i10 = this.f27547f;
        try {
            int iA = AbstractC2773q3.a(str.length() * 3);
            int iA2 = AbstractC2773q3.a(str.length());
            if (iA2 != iA) {
                u(C2691f5.c(str));
                byte[] bArr = this.f27545d;
                int i11 = this.f27547f;
                this.f27547f = C2691f5.b(str, bArr, i11, this.f27546e - i11);
                return;
            }
            int i12 = i10 + iA2;
            this.f27547f = i12;
            int iB = C2691f5.b(str, this.f27545d, i12, this.f27546e - i12);
            this.f27547f = i10;
            u((iB - i10) - iA2);
            this.f27547f = iB;
        } catch (C2683e5 e10) {
            this.f27547f = i10;
            e(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new zzjj(e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final int g() {
        return this.f27546e - this.f27547f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void h(byte b10) throws IOException {
        try {
            byte[] bArr = this.f27545d;
            int i10 = this.f27547f;
            this.f27547f = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27547f), Integer.valueOf(this.f27546e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void i(int i10, boolean z10) throws IOException {
        u(i10 << 3);
        h(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void j(int i10, AbstractC2721j3 abstractC2721j3) throws IOException {
        u((i10 << 3) | 2);
        u(abstractC2721j3.g());
        abstractC2721j3.k(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void k(int i10, int i11) throws IOException {
        u((i10 << 3) | 5);
        l(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void l(int i10) throws IOException {
        try {
            byte[] bArr = this.f27545d;
            int i11 = this.f27547f;
            int i12 = i11 + 1;
            this.f27547f = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f27547f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f27547f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f27547f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27547f), Integer.valueOf(this.f27546e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void m(int i10, long j10) throws IOException {
        u((i10 << 3) | 1);
        n(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void n(long j10) throws IOException {
        try {
            byte[] bArr = this.f27545d;
            int i10 = this.f27547f;
            int i11 = i10 + 1;
            this.f27547f = i11;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i10 + 2;
            this.f27547f = i12;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i10 + 3;
            this.f27547f = i13;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i10 + 4;
            this.f27547f = i14;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i10 + 5;
            this.f27547f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f27547f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f27547f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f27547f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27547f), Integer.valueOf(this.f27546e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void o(int i10, int i11) throws IOException {
        u(i10 << 3);
        p(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void p(int i10) throws IOException {
        if (i10 >= 0) {
            u(i10);
        } else {
            w(i10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void q(byte[] bArr, int i10, int i11) throws IOException {
        E(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void r(int i10, String str) throws IOException {
        u((i10 << 3) | 2);
        F(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void s(int i10, int i11) throws IOException {
        u((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void t(int i10, int i11) throws IOException {
        u(i10 << 3);
        u(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void u(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            try {
                byte[] bArr = this.f27545d;
                int i11 = this.f27547f;
                this.f27547f = i11 + 1;
                bArr[i11] = (byte) ((i10 & 127) | 128);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27547f), Integer.valueOf(this.f27546e), 1), e10);
            }
        }
        byte[] bArr2 = this.f27545d;
        int i12 = this.f27547f;
        this.f27547f = i12 + 1;
        bArr2[i12] = (byte) i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void v(int i10, long j10) throws IOException {
        u(i10 << 3);
        w(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2773q3
    public final void w(long j10) throws IOException {
        if (AbstractC2773q3.f27572c && this.f27546e - this.f27547f >= 10) {
            while ((j10 & (-128)) != 0) {
                byte[] bArr = this.f27545d;
                int i10 = this.f27547f;
                this.f27547f = i10 + 1;
                Z4.s(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            byte[] bArr2 = this.f27545d;
            int i11 = this.f27547f;
            this.f27547f = i11 + 1;
            Z4.s(bArr2, i11, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            try {
                byte[] bArr3 = this.f27545d;
                int i12 = this.f27547f;
                this.f27547f = i12 + 1;
                bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                j10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f27547f), Integer.valueOf(this.f27546e), 1), e10);
            }
        }
        byte[] bArr4 = this.f27545d;
        int i13 = this.f27547f;
        this.f27547f = i13 + 1;
        bArr4[i13] = (byte) j10;
    }
}
