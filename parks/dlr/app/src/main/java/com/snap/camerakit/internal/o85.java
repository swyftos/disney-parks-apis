package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o85 extends l26 {
    public final byte[] d;
    public final int e;
    public int f;

    public o85(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i3 = i + i2;
        if ((i | i2 | (bArr.length - i3)) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        this.d = bArr;
        this.f = i;
        this.e = i3;
    }

    @Override // com.snap.camerakit.internal.l26
    public final void B(long j) throws pi5 {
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
            int i5 = i + 4;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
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
        } catch (IndexOutOfBoundsException e) {
            throw new pi5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void E(int i, long j) throws pi5 {
        M(i, 1);
        B(j);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void F(long j) throws pi5 {
        if (!l26.c || this.e - this.f < 10) {
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr = this.d;
                    int i = this.f;
                    this.f = i + 1;
                    bArr[i] = (byte) ((((int) j) & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new pi5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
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

    @Override // com.snap.camerakit.internal.l26
    public final void H(int i, int i2) throws pi5 {
        M(i, 5);
        S(i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void I(int i, long j) throws pi5 {
        M(i, 0);
        F(j);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void K(int i, int i2) throws pi5 {
        M(i, 0);
        T(i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void M(int i, int i2) throws pi5 {
        U((i << 3) | i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void O(int i, int i2) throws pi5 {
        M(i, 0);
        U(i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void S(int i) throws pi5 {
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new pi5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void T(int i) throws pi5 {
        if (i >= 0) {
            U(i);
        } else {
            F(i);
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void U(int i) throws pi5 {
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                bArr[i2] = (byte) ((i & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new pi5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr2 = this.d;
        int i3 = this.f;
        this.f = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    public final int V() {
        return this.e - this.f;
    }

    public final void W(byte[] bArr, int i, int i2) throws pi5 {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new pi5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    @Override // com.snap.camerakit.internal.ia0
    public final void a(byte[] bArr, int i, int i2) throws pi5 {
        W(bArr, i, i2);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void k(byte b) throws pi5 {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new pi5(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.snap.camerakit.internal.l26
    public final void l(int i, boolean z) throws pi5 {
        M(i, 0);
        k(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void m(t40 t40Var) throws pi5 {
        U(((sm1) t40Var).a(null));
        t40Var.b(this);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void o(byte[] bArr, int i) throws pi5 {
        U(i);
        W(bArr, 0, i);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void t(int i, t40 t40Var, f32 f32Var) throws pi5 {
        M(i, 2);
        U(t40Var.a(f32Var));
        f32Var.c(t40Var, this.a);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void u(int i, cy3 cy3Var) throws pi5 {
        M(i, 2);
        w(cy3Var);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void v(int i, String str) throws pi5 {
        M(i, 2);
        x(str);
    }

    @Override // com.snap.camerakit.internal.l26
    public final void w(cy3 cy3Var) throws pi5 {
        U(cy3Var.size());
        a33 a33Var = (a33) cy3Var;
        W(a33Var.d, a33Var.h(), a33Var.size());
    }

    @Override // com.snap.camerakit.internal.l26
    public final void x(String str) throws pi5 {
        int i = this.f;
        try {
            int iQ = l26.Q(str.length() * 3);
            int iQ2 = l26.Q(str.length());
            if (iQ2 != iQ) {
                U(pk2.c(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = pk2.a.a(i2, this.e - i2, str, bArr);
                return;
            }
            int i3 = i + iQ2;
            this.f = i3;
            byte[] bArr2 = this.d;
            int iA = pk2.a.a(i3, this.e - i3, str, bArr2);
            this.f = i;
            U((iA - i) - iQ2);
            this.f = iA;
        } catch (o02 e) {
            this.f = i;
            n(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new pi5(e2);
        }
    }
}
