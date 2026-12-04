package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1215h1 extends AbstractC1225j1 {
    private final byte[] e;
    private final int f;
    private int g;

    C1215h1(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.e = bArr;
        this.g = 0;
        this.f = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void A(long j) throws IOException {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.g;
        if (!AbstractC1225j1.c || this.f - i2 < 10) {
            int i3 = i2;
            while ((j & (-128)) != 0) {
                try {
                    int i4 = i3 + 1;
                    try {
                        this.e[i3] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i3 = i4;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i4;
                        throw new zzen(i3, this.f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i3 + 1;
            try {
                this.e[i3] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i3 = i;
                throw new zzen(i3, this.f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                I2.s(this.e, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            I2.s(this.e, i2, (byte) j);
        }
        this.g = i;
    }

    public final void D(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.e, this.g, i2);
            this.g += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzen(this.g, this.f, i2, e);
        }
    }

    public final void E(AbstractC1195d1 abstractC1195d1) throws IOException {
        y(abstractC1195d1.g());
        abstractC1195d1.j(this);
    }

    public final void F(InterfaceC1206f2 interfaceC1206f2) throws IOException {
        y(interfaceC1206f2.i());
        interfaceC1206f2.e(this);
    }

    public final void G(String str) throws IOException {
        int i = this.g;
        try {
            int iC = AbstractC1225j1.c(str.length() * 3);
            int iC2 = AbstractC1225j1.c(str.length());
            if (iC2 != iC) {
                y(L2.c(str));
                byte[] bArr = this.e;
                int i2 = this.g;
                this.g = L2.b(str, bArr, i2, this.f - i2);
                return;
            }
            int i3 = i + iC2;
            this.g = i3;
            int iB = L2.b(str, this.e, i3, this.f - i3);
            this.g = i;
            y((iB - i) - iC2);
            this.g = iB;
        } catch (K2 e) {
            this.g = i;
            f(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen(e2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final int h() {
        return this.f - this.g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void i(byte b) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.g;
        try {
            int i2 = i + 1;
            try {
                this.e[i] = b;
                this.g = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new zzen(i, this.f, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void j(int i, boolean z) throws IOException {
        y(i << 3);
        i(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void k(int i, AbstractC1195d1 abstractC1195d1) throws IOException {
        y((i << 3) | 2);
        E(abstractC1195d1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void l(int i, int i2) throws IOException {
        y((i << 3) | 5);
        m(i2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void m(int i) throws IOException {
        int i2 = this.g;
        try {
            byte[] bArr = this.e;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.g = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzen(i2, this.f, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void n(int i, long j) throws IOException {
        y((i << 3) | 1);
        o(j);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void o(long j) throws IOException {
        int i = this.g;
        try {
            byte[] bArr = this.e;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.g = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzen(i, this.f, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void p(int i, int i2) throws IOException {
        y(i << 3);
        q(i2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void q(int i) throws IOException {
        if (i >= 0) {
            y(i);
        } else {
            A(i);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void r(byte[] bArr, int i, int i2) throws IOException {
        D(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    final void s(int i, InterfaceC1206f2 interfaceC1206f2, InterfaceC1256p2 interfaceC1256p2) throws IOException {
        y((i << 3) | 2);
        y(((M0) interfaceC1206f2).c(interfaceC1256p2));
        interfaceC1256p2.h(interfaceC1206f2, this.a);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void t(int i, InterfaceC1206f2 interfaceC1206f2) throws IOException {
        y(11);
        x(2, i);
        y(26);
        F(interfaceC1206f2);
        y(12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void u(int i, AbstractC1195d1 abstractC1195d1) throws IOException {
        y(11);
        x(2, i);
        k(3, abstractC1195d1);
        y(12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void v(int i, String str) throws IOException {
        y((i << 3) | 2);
        G(str);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void w(int i, int i2) throws IOException {
        y((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void x(int i, int i2) throws IOException {
        y(i << 3);
        y(i2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void y(int i) throws IOException {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.g;
        while ((i & (-128)) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.e[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzen(i3, this.f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzen(i3, this.f, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.e[i3] = (byte) i;
        this.g = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1225j1
    public final void z(int i, long j) throws IOException {
        y(i << 3);
        A(j);
    }
}
