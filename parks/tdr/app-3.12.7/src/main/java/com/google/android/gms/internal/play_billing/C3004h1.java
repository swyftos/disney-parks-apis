package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3004h1 extends AbstractC3014j1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f29122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f29123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29124g;

    C3004h1(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f29122e = bArr;
        this.f29124g = 0;
        this.f29123f = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void A(long j10) throws IOException {
        int i10;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f29124g;
        if (!AbstractC3014j1.f29146c || this.f29123f - i11 < 10) {
            int i12 = i11;
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = i12 + 1;
                    try {
                        this.f29122e[i12] = (byte) (((int) j10) | 128);
                        j10 >>>= 7;
                        i12 = i13;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i13;
                        throw new zzen(i12, this.f29123f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                }
            }
            i10 = i12 + 1;
            try {
                this.f29122e[i12] = (byte) j10;
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                i12 = i10;
                throw new zzen(i12, this.f29123f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j10 & (-128)) != 0) {
                I2.s(this.f29122e, i11, (byte) (((int) j10) | 128));
                j10 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            I2.s(this.f29122e, i11, (byte) j10);
        }
        this.f29124g = i10;
    }

    public final void D(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f29122e, this.f29124g, i11);
            this.f29124g += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzen(this.f29124g, this.f29123f, i11, e10);
        }
    }

    public final void E(AbstractC2984d1 abstractC2984d1) throws IOException {
        y(abstractC2984d1.g());
        abstractC2984d1.j(this);
    }

    public final void F(InterfaceC2995f2 interfaceC2995f2) throws IOException {
        y(interfaceC2995f2.i());
        interfaceC2995f2.e(this);
    }

    public final void G(String str) throws IOException {
        int i10 = this.f29124g;
        try {
            int iC = AbstractC3014j1.c(str.length() * 3);
            int iC2 = AbstractC3014j1.c(str.length());
            if (iC2 != iC) {
                y(L2.c(str));
                byte[] bArr = this.f29122e;
                int i11 = this.f29124g;
                this.f29124g = L2.b(str, bArr, i11, this.f29123f - i11);
                return;
            }
            int i12 = i10 + iC2;
            this.f29124g = i12;
            int iB = L2.b(str, this.f29122e, i12, this.f29123f - i12);
            this.f29124g = i10;
            y((iB - i10) - iC2);
            this.f29124g = iB;
        } catch (K2 e10) {
            this.f29124g = i10;
            f(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new zzen(e11);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final int h() {
        return this.f29123f - this.f29124g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void i(byte b10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f29124g;
        try {
            int i11 = i10 + 1;
            try {
                this.f29122e[i10] = b10;
                this.f29124g = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new zzen(i10, this.f29123f, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void j(int i10, boolean z10) throws IOException {
        y(i10 << 3);
        i(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void k(int i10, AbstractC2984d1 abstractC2984d1) throws IOException {
        y((i10 << 3) | 2);
        E(abstractC2984d1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void l(int i10, int i11) throws IOException {
        y((i10 << 3) | 5);
        m(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void m(int i10) throws IOException {
        int i11 = this.f29124g;
        try {
            byte[] bArr = this.f29122e;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f29124g = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzen(i11, this.f29123f, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void n(int i10, long j10) throws IOException {
        y((i10 << 3) | 1);
        o(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void o(long j10) throws IOException {
        int i10 = this.f29124g;
        try {
            byte[] bArr = this.f29122e;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f29124g = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzen(i10, this.f29123f, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void p(int i10, int i11) throws IOException {
        y(i10 << 3);
        q(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void q(int i10) throws IOException {
        if (i10 >= 0) {
            y(i10);
        } else {
            A(i10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void r(byte[] bArr, int i10, int i11) throws IOException {
        D(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    final void s(int i10, InterfaceC2995f2 interfaceC2995f2, InterfaceC3045p2 interfaceC3045p2) throws IOException {
        y((i10 << 3) | 2);
        y(((M0) interfaceC2995f2).c(interfaceC3045p2));
        interfaceC3045p2.h(interfaceC2995f2, this.f29148a);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void t(int i10, InterfaceC2995f2 interfaceC2995f2) throws IOException {
        y(11);
        x(2, i10);
        y(26);
        F(interfaceC2995f2);
        y(12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void u(int i10, AbstractC2984d1 abstractC2984d1) throws IOException {
        y(11);
        x(2, i10);
        k(3, abstractC2984d1);
        y(12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void v(int i10, String str) throws IOException {
        y((i10 << 3) | 2);
        G(str);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void w(int i10, int i11) throws IOException {
        y((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void x(int i10, int i11) throws IOException {
        y(i10 << 3);
        y(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void y(int i10) throws IOException {
        int i11;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i12 = this.f29124g;
        while ((i10 & (-128)) != 0) {
            try {
                i11 = i12 + 1;
                try {
                    this.f29122e[i12] = (byte) (i10 | 128);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                    i12 = i11;
                    throw new zzen(i12, this.f29123f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                throw new zzen(i12, this.f29123f, 1, indexOutOfBoundsException);
            }
        }
        i11 = i12 + 1;
        this.f29122e[i12] = (byte) i10;
        this.f29124g = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3014j1
    public final void z(int i10, long j10) throws IOException {
        y(i10 << 3);
        A(j10);
    }
}
