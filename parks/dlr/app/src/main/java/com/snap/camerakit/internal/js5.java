package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class js5 extends l26 {
    public final byte[] d;
    public final int e;
    public int f;
    public final OutputStream g;

    public js5(OutputStream outputStream, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i, 20);
        this.d = new byte[iMax];
        this.e = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.g = outputStream;
    }

    @Override // com.snap.camerakit.internal.l26
    public final void B(long j) throws IOException {
        b0(8);
        W(j);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void E(int i, long j) throws IOException {
        b0(18);
        Y(i, 1);
        W(j);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void F(long j) throws IOException {
        b0(10);
        X(j);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void H(int i, int i2) throws IOException {
        b0(14);
        Y(i, 5);
        Z(i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void I(int i, long j) throws IOException {
        b0(20);
        Y(i, 0);
        X(j);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void K(int i, int i2) throws IOException {
        b0(20);
        Y(i, 0);
        if (i2 >= 0) {
            a0(i2);
        } else {
            X(i2);
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void M(int i, int i2) throws IOException {
        b0(5);
        a0((i << 3) | i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void O(int i, int i2) throws IOException {
        b0(20);
        Y(i, 0);
        a0(i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void S(int i) throws IOException {
        b0(4);
        Z(i);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void T(int i) throws IOException {
        if (i >= 0) {
            b0(5);
            a0(i);
        } else {
            b0(10);
            X(i);
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void U(int i) throws IOException {
        b0(5);
        a0(i);
    }

    public final void V(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.e;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, this.d, i4, i2);
            this.f += i2;
            return;
        }
        System.arraycopy(bArr, i, this.d, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        int i8 = this.e;
        this.f = i8;
        this.g.write(this.d, 0, i8);
        this.f = 0;
        if (i7 > this.e) {
            this.g.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.d, 0, i7);
            this.f = i7;
        }
    }

    public final void W(long j) {
        byte[] bArr = this.d;
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void X(long j) {
        if (!l26.c) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                bArr[i] = (byte) ((((int) j) & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                j >>>= 7;
            }
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            bArr2[i2] = (byte) j;
            return;
        }
        while ((j & (-128)) != 0) {
            byte[] bArr3 = this.d;
            int i3 = this.f;
            this.f = i3 + 1;
            ca2.c.d(bArr3, ca2.f + ((long) i3), (byte) ((((int) j) & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER));
            j >>>= 7;
        }
        byte[] bArr4 = this.d;
        int i4 = this.f;
        this.f = i4 + 1;
        ca2.c.d(bArr4, ca2.f + ((long) i4), (byte) j);
    }

    public final void Y(int i, int i2) {
        a0((i << 3) | i2);
    }

    public final void Z(int i) {
        byte[] bArr = this.d;
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    @Override // com.snap.camerakit.internal.ia0
    public final void a(byte[] bArr, int i, int i2) throws IOException {
        V(bArr, i, i2);
    }

    public final void a0(int i) {
        if (!l26.c) {
            while ((i & (-128)) != 0) {
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                bArr[i2] = (byte) ((i & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                i >>>= 7;
            }
            byte[] bArr2 = this.d;
            int i3 = this.f;
            this.f = i3 + 1;
            bArr2[i3] = (byte) i;
            return;
        }
        while ((i & (-128)) != 0) {
            byte[] bArr3 = this.d;
            int i4 = this.f;
            this.f = i4 + 1;
            byte b = (byte) ((i & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            ca2.c.d(bArr3, ca2.f + ((long) i4), b);
            i >>>= 7;
        }
        byte[] bArr4 = this.d;
        int i5 = this.f;
        this.f = i5 + 1;
        byte b2 = (byte) i;
        ca2.c.d(bArr4, ca2.f + ((long) i5), b2);
    }

    public final void b0(int i) throws IOException {
        int i2 = this.e;
        int i3 = this.f;
        if (i2 - i3 < i) {
            this.g.write(this.d, 0, i3);
            this.f = 0;
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void k(byte b) throws IOException {
        int i = this.f;
        if (i == this.e) {
            this.g.write(this.d, 0, i);
            this.f = 0;
        }
        byte[] bArr = this.d;
        int i2 = this.f;
        this.f = i2 + 1;
        bArr[i2] = b;
    }

    @Override // com.snap.camerakit.internal.l26
    public final void l(int i, boolean z) throws IOException {
        b0(11);
        Y(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        byte[] bArr = this.d;
        int i2 = this.f;
        this.f = i2 + 1;
        bArr[i2] = b;
    }

    @Override // com.snap.camerakit.internal.l26
    public final void m(t40 t40Var) throws IOException {
        int iA = ((sm1) t40Var).a(null);
        b0(5);
        a0(iA);
        t40Var.b(this);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void o(byte[] bArr, int i) throws IOException {
        b0(5);
        a0(i);
        V(bArr, 0, i);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void t(int i, t40 t40Var, f32 f32Var) throws IOException {
        M(i, 2);
        int iA = t40Var.a(f32Var);
        b0(5);
        a0(iA);
        f32Var.c(t40Var, this.a);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void u(int i, cy3 cy3Var) throws IOException {
        M(i, 2);
        w(cy3Var);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void v(int i, String str) throws IOException {
        M(i, 2);
        x(str);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void w(cy3 cy3Var) throws IOException {
        int size = cy3Var.size();
        b0(5);
        a0(size);
        a33 a33Var = (a33) cy3Var;
        V(a33Var.d, a33Var.h(), a33Var.size());
    }

    @Override // com.snap.camerakit.internal.l26
    public final void x(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iQ = l26.Q(length);
            int i = iQ + length;
            int i2 = this.e;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iA = pk2.a.a(0, length, str, bArr);
                b0(5);
                a0(iA);
                V(bArr, 0, iA);
                return;
            }
            int i3 = this.f;
            if (i > i2 - i3) {
                this.g.write(this.d, 0, i3);
                this.f = 0;
            }
            int iQ2 = l26.Q(str.length());
            int i4 = this.f;
            try {
                try {
                    if (iQ2 != iQ) {
                        int iC = pk2.c(str);
                        a0(iC);
                        byte[] bArr2 = this.d;
                        this.f = pk2.a.a(this.f, iC, str, bArr2);
                        return;
                    }
                    int i5 = i4 + iQ2;
                    this.f = i5;
                    byte[] bArr3 = this.d;
                    int iA2 = pk2.a.a(i5, this.e - i5, str, bArr3);
                    this.f = i4;
                    a0((iA2 - i4) - iQ2);
                    this.f = iA2;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new pi5(e);
                }
            } catch (o02 e2) {
                this.f = i4;
                throw e2;
            }
        } catch (o02 e3) {
            n(str, e3);
        }
    }
}
