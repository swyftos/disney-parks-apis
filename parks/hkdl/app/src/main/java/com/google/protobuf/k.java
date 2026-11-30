package com.google.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class k extends g {
    private static final Logger c = Logger.getLogger(k.class.getName());
    private static final boolean d = q1.E();
    l a;
    private boolean b;

    private static class b extends k {
        private final byte[] e;
        private final int f;
        private final int g;
        private int h;

        b(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.e = bArr;
            this.f = i;
            this.h = i;
            this.g = i3;
        }

        @Override // com.google.protobuf.k
        public final void A0(int i, int i2) throws IOException {
            S0(i, 0);
            B0(i2);
        }

        @Override // com.google.protobuf.k
        public final void B0(int i) throws IOException {
            if (i >= 0) {
                U0(i);
            } else {
                W0(i);
            }
        }

        @Override // com.google.protobuf.k
        final void E0(int i, q0 q0Var, f1 f1Var) throws IOException {
            S0(i, 2);
            U0(((com.google.protobuf.a) q0Var).getSerializedSize(f1Var));
            f1Var.e(q0Var, this.a);
        }

        @Override // com.google.protobuf.k
        public final void F0(q0 q0Var) throws IOException {
            U0(q0Var.getSerializedSize());
            q0Var.writeTo(this);
        }

        @Override // com.google.protobuf.k
        public final void G0(int i, q0 q0Var) throws IOException {
            S0(1, 3);
            T0(2, i);
            Y0(3, q0Var);
            S0(1, 4);
        }

        @Override // com.google.protobuf.k
        public final void H0(int i, h hVar) throws IOException {
            S0(1, 3);
            T0(2, i);
            k0(3, hVar);
            S0(1, 4);
        }

        @Override // com.google.protobuf.k
        public final void Q0(int i, String str) throws IOException {
            S0(i, 2);
            R0(str);
        }

        @Override // com.google.protobuf.k
        public final void R0(String str) throws IOException {
            int i = this.h;
            try {
                int iV = k.V(str.length() * 3);
                int iV2 = k.V(str.length());
                if (iV2 != iV) {
                    U0(r1.g(str));
                    this.h = r1.f(str, this.e, this.h, e0());
                    return;
                }
                int i2 = i + iV2;
                this.h = i2;
                int iF = r1.f(str, this.e, i2, e0());
                this.h = i;
                U0((iF - i) - iV2);
                this.h = iF;
            } catch (r1.d e) {
                this.h = i;
                a0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new c(e2);
            }
        }

        @Override // com.google.protobuf.k
        public final void S0(int i, int i2) throws IOException {
            U0(s1.c(i, i2));
        }

        @Override // com.google.protobuf.k
        public final void T0(int i, int i2) throws IOException {
            S0(i, 0);
            U0(i2);
        }

        @Override // com.google.protobuf.k
        public final void U0(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr = this.e;
                    int i2 = this.h;
                    this.h = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
                }
            }
            byte[] bArr2 = this.e;
            int i3 = this.h;
            this.h = i3 + 1;
            bArr2[i3] = (byte) i;
        }

        @Override // com.google.protobuf.k
        public final void V0(int i, long j) throws IOException {
            S0(i, 0);
            W0(j);
        }

        @Override // com.google.protobuf.k
        public final void W0(long j) throws IOException {
            if (k.d && e0() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.h;
                    this.h = i + 1;
                    q1.K(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.h;
                this.h = i2 + 1;
                q1.K(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.e;
                    int i3 = this.h;
                    this.h = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
                }
            }
            byte[] bArr4 = this.e;
            int i4 = this.h;
            this.h = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        public final void X0(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.e, this.h, i2);
                this.h += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), Integer.valueOf(i2)), e);
            }
        }

        public final void Y0(int i, q0 q0Var) throws IOException {
            S0(i, 2);
            F0(q0Var);
        }

        @Override // com.google.protobuf.k, com.google.protobuf.g
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            X0(bArr, i, i2);
        }

        @Override // com.google.protobuf.k
        public final int e0() {
            return this.g - this.h;
        }

        @Override // com.google.protobuf.k
        public final void f0(byte b) throws IOException {
            try {
                byte[] bArr = this.e;
                int i = this.h;
                this.h = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }

        @Override // com.google.protobuf.k
        public final void g0(int i, boolean z) throws IOException {
            S0(i, 0);
            f0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.k
        public final void j0(byte[] bArr, int i, int i2) throws IOException {
            U0(i2);
            X0(bArr, i, i2);
        }

        @Override // com.google.protobuf.k
        public final void k0(int i, h hVar) throws IOException {
            S0(i, 2);
            l0(hVar);
        }

        @Override // com.google.protobuf.k
        public final void l0(h hVar) throws IOException {
            U0(hVar.size());
            hVar.E(this);
        }

        @Override // com.google.protobuf.k
        public final void q0(int i, int i2) throws IOException {
            S0(i, 5);
            r0(i2);
        }

        @Override // com.google.protobuf.k
        public final void r0(int i) throws IOException {
            try {
                byte[] bArr = this.e;
                int i2 = this.h;
                int i3 = i2 + 1;
                this.h = i3;
                bArr[i2] = (byte) (i & 255);
                int i4 = i2 + 2;
                this.h = i4;
                bArr[i3] = (byte) ((i >> 8) & 255);
                int i5 = i2 + 3;
                this.h = i5;
                bArr[i4] = (byte) ((i >> 16) & 255);
                this.h = i2 + 4;
                bArr[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }

        @Override // com.google.protobuf.k
        public final void s0(int i, long j) throws IOException {
            S0(i, 1);
            t0(j);
        }

        @Override // com.google.protobuf.k
        public final void t0(long j) throws IOException {
            try {
                byte[] bArr = this.e;
                int i = this.h;
                int i2 = i + 1;
                this.h = i2;
                bArr[i] = (byte) (((int) j) & 255);
                int i3 = i + 2;
                this.h = i3;
                bArr[i2] = (byte) (((int) (j >> 8)) & 255);
                int i4 = i + 3;
                this.h = i4;
                bArr[i3] = (byte) (((int) (j >> 16)) & 255);
                int i5 = i + 4;
                this.h = i5;
                bArr[i4] = (byte) (((int) (j >> 24)) & 255);
                int i6 = i + 5;
                this.h = i6;
                bArr[i5] = (byte) (((int) (j >> 32)) & 255);
                int i7 = i + 6;
                this.h = i7;
                bArr[i6] = (byte) (((int) (j >> 40)) & 255);
                int i8 = i + 7;
                this.h = i8;
                bArr[i7] = (byte) (((int) (j >> 48)) & 255);
                this.h = i + 8;
                bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }
    }

    public static class c extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        c(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    public static int A(int i, d0 d0Var) {
        return T(i) + B(d0Var);
    }

    public static int B(d0 d0Var) {
        return C(d0Var.b());
    }

    static int C(int i) {
        return V(i) + i;
    }

    public static int D(int i, q0 q0Var) {
        return (T(1) * 2) + U(2, i) + E(3, q0Var);
    }

    public static int E(int i, q0 q0Var) {
        return T(i) + G(q0Var);
    }

    static int F(int i, q0 q0Var, f1 f1Var) {
        return T(i) + H(q0Var, f1Var);
    }

    public static int G(q0 q0Var) {
        return C(q0Var.getSerializedSize());
    }

    static int H(q0 q0Var, f1 f1Var) {
        return C(((com.google.protobuf.a) q0Var).getSerializedSize(f1Var));
    }

    public static int I(int i, h hVar) {
        return (T(1) * 2) + U(2, i) + g(3, hVar);
    }

    public static int J(int i, int i2) {
        return T(i) + K(i2);
    }

    public static int K(int i) {
        return 4;
    }

    public static int L(int i, long j) {
        return T(i) + M(j);
    }

    public static int M(long j) {
        return 8;
    }

    public static int N(int i, int i2) {
        return T(i) + O(i2);
    }

    public static int O(int i) {
        return V(Y(i));
    }

    public static int P(int i, long j) {
        return T(i) + Q(j);
    }

    public static int Q(long j) {
        return X(Z(j));
    }

    public static int R(int i, String str) {
        return T(i) + S(str);
    }

    public static int S(String str) {
        int length;
        try {
            length = r1.g(str);
        } catch (r1.d unused) {
            length = str.getBytes(z.b).length;
        }
        return C(length);
    }

    public static int T(int i) {
        return V(s1.c(i, 0));
    }

    public static int U(int i, int i2) {
        return T(i) + V(i2);
    }

    public static int V(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int W(int i, long j) {
        return T(i) + X(j);
    }

    public static int X(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int Y(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long Z(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static k c0(byte[] bArr) {
        return d0(bArr, 0, bArr.length);
    }

    public static int d(int i, boolean z) {
        return T(i) + e(z);
    }

    public static k d0(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }

    public static int e(boolean z) {
        return 1;
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static int g(int i, h hVar) {
        return T(i) + h(hVar);
    }

    public static int h(h hVar) {
        return C(hVar.size());
    }

    public static int i(int i, double d2) {
        return T(i) + j(d2);
    }

    public static int j(double d2) {
        return 8;
    }

    public static int k(int i, int i2) {
        return T(i) + l(i2);
    }

    public static int l(int i) {
        return w(i);
    }

    public static int m(int i, int i2) {
        return T(i) + n(i2);
    }

    public static int n(int i) {
        return 4;
    }

    public static int o(int i, long j) {
        return T(i) + p(j);
    }

    public static int p(long j) {
        return 8;
    }

    public static int q(int i, float f) {
        return T(i) + r(f);
    }

    public static int r(float f) {
        return 4;
    }

    @Deprecated
    static int s(int i, q0 q0Var, f1 f1Var) {
        return (T(i) * 2) + u(q0Var, f1Var);
    }

    @Deprecated
    public static int t(q0 q0Var) {
        return q0Var.getSerializedSize();
    }

    @Deprecated
    static int u(q0 q0Var, f1 f1Var) {
        return ((com.google.protobuf.a) q0Var).getSerializedSize(f1Var);
    }

    public static int v(int i, int i2) {
        return T(i) + w(i2);
    }

    public static int w(int i) {
        if (i >= 0) {
            return V(i);
        }
        return 10;
    }

    public static int x(int i, long j) {
        return T(i) + y(j);
    }

    public static int y(long j) {
        return X(j);
    }

    public static int z(int i, d0 d0Var) {
        return (T(1) * 2) + U(2, i) + A(3, d0Var);
    }

    public abstract void A0(int i, int i2) throws IOException;

    public abstract void B0(int i) throws IOException;

    public final void C0(int i, long j) throws IOException {
        V0(i, j);
    }

    public final void D0(long j) throws IOException {
        W0(j);
    }

    abstract void E0(int i, q0 q0Var, f1 f1Var) throws IOException;

    public abstract void F0(q0 q0Var) throws IOException;

    public abstract void G0(int i, q0 q0Var) throws IOException;

    public abstract void H0(int i, h hVar) throws IOException;

    public final void I0(int i, int i2) throws IOException {
        q0(i, i2);
    }

    public final void J0(int i) throws IOException {
        r0(i);
    }

    public final void K0(int i, long j) throws IOException {
        s0(i, j);
    }

    public final void L0(long j) throws IOException {
        t0(j);
    }

    public final void M0(int i, int i2) throws IOException {
        T0(i, Y(i2));
    }

    public final void N0(int i) throws IOException {
        U0(Y(i));
    }

    public final void O0(int i, long j) throws IOException {
        V0(i, Z(j));
    }

    public final void P0(long j) throws IOException {
        W0(Z(j));
    }

    public abstract void Q0(int i, String str) throws IOException;

    public abstract void R0(String str) throws IOException;

    public abstract void S0(int i, int i2) throws IOException;

    public abstract void T0(int i, int i2) throws IOException;

    public abstract void U0(int i) throws IOException;

    public abstract void V0(int i, long j) throws IOException;

    public abstract void W0(long j) throws IOException;

    @Override // com.google.protobuf.g
    public abstract void a(byte[] bArr, int i, int i2) throws IOException;

    final void a0(String str, r1.d dVar) throws IOException {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(z.b);
        try {
            U0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new c(e);
        }
    }

    boolean b0() {
        return this.b;
    }

    public final void c() {
        if (e0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract int e0();

    public abstract void f0(byte b2) throws IOException;

    public abstract void g0(int i, boolean z) throws IOException;

    public final void h0(boolean z) throws IOException {
        f0(z ? (byte) 1 : (byte) 0);
    }

    public final void i0(byte[] bArr) throws IOException {
        j0(bArr, 0, bArr.length);
    }

    abstract void j0(byte[] bArr, int i, int i2) throws IOException;

    public abstract void k0(int i, h hVar) throws IOException;

    public abstract void l0(h hVar) throws IOException;

    public final void m0(int i, double d2) throws IOException {
        s0(i, Double.doubleToRawLongBits(d2));
    }

    public final void n0(double d2) throws IOException {
        t0(Double.doubleToRawLongBits(d2));
    }

    public final void o0(int i, int i2) throws IOException {
        A0(i, i2);
    }

    public final void p0(int i) throws IOException {
        B0(i);
    }

    public abstract void q0(int i, int i2) throws IOException;

    public abstract void r0(int i) throws IOException;

    public abstract void s0(int i, long j) throws IOException;

    public abstract void t0(long j) throws IOException;

    public final void u0(int i, float f) throws IOException {
        q0(i, Float.floatToRawIntBits(f));
    }

    public final void v0(float f) throws IOException {
        r0(Float.floatToRawIntBits(f));
    }

    @Deprecated
    public final void w0(int i, q0 q0Var) throws IOException {
        S0(i, 3);
        y0(q0Var);
        S0(i, 4);
    }

    @Deprecated
    final void x0(int i, q0 q0Var, f1 f1Var) throws IOException {
        S0(i, 3);
        z0(q0Var, f1Var);
        S0(i, 4);
    }

    @Deprecated
    public final void y0(q0 q0Var) throws IOException {
        q0Var.writeTo(this);
    }

    @Deprecated
    final void z0(q0 q0Var, f1 f1Var) throws IOException {
        f1Var.e(q0Var, this.a);
    }

    private k() {
    }
}
