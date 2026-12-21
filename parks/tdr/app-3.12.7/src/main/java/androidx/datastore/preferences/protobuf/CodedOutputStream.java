package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class CodedOutputStream extends AbstractC2282f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f18025c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f18026d = o0.B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C2286j f18027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18028b;

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final byte[] f18029e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f18030f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f18031g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f18032h;

        b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f18029e = bArr;
            this.f18030f = bArr.length;
        }

        final void a1(byte b10) {
            byte[] bArr = this.f18029e;
            int i10 = this.f18031g;
            this.f18031g = i10 + 1;
            bArr[i10] = b10;
            this.f18032h++;
        }

        final void b1(int i10) {
            byte[] bArr = this.f18029e;
            int i11 = this.f18031g;
            int i12 = i11 + 1;
            this.f18031g = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f18031g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f18031g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f18031g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f18032h += 4;
        }

        final void c1(long j10) {
            byte[] bArr = this.f18029e;
            int i10 = this.f18031g;
            int i11 = i10 + 1;
            this.f18031g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f18031g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f18031g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f18031g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f18031g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f18031g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f18031g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f18031g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f18032h += 8;
        }

        final void d1(int i10) {
            if (i10 >= 0) {
                f1(i10);
            } else {
                g1(i10);
            }
        }

        final void e1(int i10, int i11) {
            f1(q0.c(i10, i11));
        }

        final void f1(int i10) {
            if (!CodedOutputStream.f18026d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f18029e;
                    int i11 = this.f18031g;
                    this.f18031g = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & 255);
                    this.f18032h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f18029e;
                int i12 = this.f18031g;
                this.f18031g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f18032h++;
                return;
            }
            long j10 = this.f18031g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f18029e;
                int i13 = this.f18031g;
                this.f18031g = i13 + 1;
                o0.H(bArr3, i13, (byte) ((i10 | 128) & 255));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f18029e;
            int i14 = this.f18031g;
            this.f18031g = i14 + 1;
            o0.H(bArr4, i14, (byte) i10);
            this.f18032h += (int) (((long) this.f18031g) - j10);
        }

        final void g1(long j10) {
            if (!CodedOutputStream.f18026d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f18029e;
                    int i10 = this.f18031g;
                    this.f18031g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & 255);
                    this.f18032h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f18029e;
                int i11 = this.f18031g;
                this.f18031g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f18032h++;
                return;
            }
            long j11 = this.f18031g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f18029e;
                int i12 = this.f18031g;
                this.f18031g = i12 + 1;
                o0.H(bArr3, i12, (byte) ((((int) j10) | 128) & 255));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f18029e;
            int i13 = this.f18031g;
            this.f18031g = i13 + 1;
            o0.H(bArr4, i13, (byte) j10);
            this.f18032h += (int) (((long) this.f18031g) - j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int h0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f18037i;

        d(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f18037i = outputStream;
        }

        private void h1() throws IOException {
            this.f18037i.write(this.f18029e, 0, this.f18031g);
            this.f18031g = 0;
        }

        private void i1(int i10) throws IOException {
            if (this.f18030f - this.f18031g < i10) {
                h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void D0(int i10, int i11) throws IOException {
            i1(20);
            e1(i10, 0);
            d1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void E0(int i10) throws IOException {
            if (i10 >= 0) {
                X0(i10);
            } else {
                Z0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void H0(int i10, P p10, f0 f0Var) throws IOException {
            V0(i10, 2);
            l1(p10, f0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void I0(P p10) throws IOException {
            X0(p10.getSerializedSize());
            p10.d(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void J0(int i10, P p10) throws IOException {
            V0(1, 3);
            W0(2, i10);
            k1(3, p10);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void K0(int i10, AbstractC2283g abstractC2283g) throws IOException {
            V0(1, 3);
            W0(2, i10);
            n0(3, abstractC2283g);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void T0(int i10, String str) throws IOException {
            V0(i10, 2);
            U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void U0(String str) throws IOException {
            int iC;
            try {
                int length = str.length() * 3;
                int iW = CodedOutputStream.W(length);
                int i10 = iW + length;
                int i11 = this.f18030f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iB = p0.b(str, bArr, 0, length);
                    X0(iB);
                    a(bArr, 0, iB);
                    return;
                }
                if (i10 > i11 - this.f18031g) {
                    h1();
                }
                int iW2 = CodedOutputStream.W(str.length());
                int i12 = this.f18031g;
                try {
                    if (iW2 == iW) {
                        int i13 = i12 + iW2;
                        this.f18031g = i13;
                        int iB2 = p0.b(str, this.f18029e, i13, this.f18030f - i13);
                        this.f18031g = i12;
                        iC = (iB2 - i12) - iW2;
                        f1(iC);
                        this.f18031g = iB2;
                    } else {
                        iC = p0.c(str);
                        f1(iC);
                        this.f18031g = p0.b(str, this.f18029e, this.f18031g, iC);
                    }
                    this.f18032h += iC;
                } catch (p0.d e10) {
                    this.f18032h -= this.f18031g - i12;
                    this.f18031g = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (p0.d e12) {
                c0(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void V0(int i10, int i11) throws IOException {
            X0(q0.c(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void W0(int i10, int i11) throws IOException {
            i1(20);
            e1(i10, 0);
            f1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void X0(int i10) throws IOException {
            i1(5);
            f1(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Y0(int i10, long j10) throws IOException {
            i1(20);
            e1(i10, 0);
            g1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Z0(long j10) throws IOException {
            i1(10);
            g1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC2282f
        public void a(byte[] bArr, int i10, int i11) throws IOException {
            j1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void b0() throws IOException {
            if (this.f18031g > 0) {
                h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void i0(byte b10) throws IOException {
            if (this.f18031g == this.f18030f) {
                h1();
            }
            a1(b10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void j0(int i10, boolean z10) throws IOException {
            i1(11);
            e1(i10, 0);
            a1(z10 ? (byte) 1 : (byte) 0);
        }

        public void j1(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f18030f;
            int i13 = this.f18031g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f18029e, i13, i11);
                this.f18031g += i11;
                this.f18032h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f18029e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f18031g = this.f18030f;
            this.f18032h += i14;
            h1();
            if (i16 <= this.f18030f) {
                System.arraycopy(bArr, i15, this.f18029e, 0, i16);
                this.f18031g = i16;
            } else {
                this.f18037i.write(bArr, i15, i16);
            }
            this.f18032h += i16;
        }

        public void k1(int i10, P p10) throws IOException {
            V0(i10, 2);
            I0(p10);
        }

        void l1(P p10, f0 f0Var) throws IOException {
            X0(((AbstractC2277a) p10).f(f0Var));
            f0Var.h(p10, this.f18027a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void m0(byte[] bArr, int i10, int i11) throws IOException {
            X0(i11);
            j1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n0(int i10, AbstractC2283g abstractC2283g) throws IOException {
            V0(i10, 2);
            o0(abstractC2283g);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void o0(AbstractC2283g abstractC2283g) throws IOException {
            X0(abstractC2283g.size());
            abstractC2283g.I(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void t0(int i10, int i11) throws IOException {
            i1(14);
            e1(i10, 5);
            b1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u0(int i10) throws IOException {
            i1(4);
            b1(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v0(int i10, long j10) throws IOException {
            i1(18);
            e1(i10, 1);
            c1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void w0(long j10) throws IOException {
            i1(8);
            c1(j10);
        }
    }

    public static int A(int i10, B b10) {
        return U(i10) + B(b10);
    }

    public static int B(B b10) {
        return C(b10.b());
    }

    static int C(int i10) {
        return W(i10) + i10;
    }

    public static int D(int i10, P p10) {
        return (U(1) * 2) + V(2, i10) + E(3, p10);
    }

    public static int E(int i10, P p10) {
        return U(i10) + G(p10);
    }

    static int F(int i10, P p10, f0 f0Var) {
        return U(i10) + H(p10, f0Var);
    }

    public static int G(P p10) {
        return C(p10.getSerializedSize());
    }

    static int H(P p10, f0 f0Var) {
        return C(((AbstractC2277a) p10).f(f0Var));
    }

    static int I(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static int J(int i10, AbstractC2283g abstractC2283g) {
        return (U(1) * 2) + V(2, i10) + g(3, abstractC2283g);
    }

    public static int K(int i10, int i11) {
        return U(i10) + L(i11);
    }

    public static int L(int i10) {
        return 4;
    }

    public static int M(int i10, long j10) {
        return U(i10) + N(j10);
    }

    public static int N(long j10) {
        return 8;
    }

    public static int O(int i10, int i11) {
        return U(i10) + P(i11);
    }

    public static int P(int i10) {
        return W(Z(i10));
    }

    public static int Q(int i10, long j10) {
        return U(i10) + R(j10);
    }

    public static int R(long j10) {
        return Y(a0(j10));
    }

    public static int S(int i10, String str) {
        return U(i10) + T(str);
    }

    public static int T(String str) {
        int length;
        try {
            length = p0.c(str);
        } catch (p0.d unused) {
            length = str.getBytes(C2300y.f18360b).length;
        }
        return C(length);
    }

    public static int U(int i10) {
        return W(q0.c(i10, 0));
    }

    public static int V(int i10, int i11) {
        return U(i10) + W(i11);
    }

    public static int W(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int X(int i10, long j10) {
        return U(i10) + Y(j10);
    }

    public static int Y(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int Z(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static long a0(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int d(int i10, boolean z10) {
        return U(i10) + e(z10);
    }

    public static int e(boolean z10) {
        return 1;
    }

    public static CodedOutputStream e0(OutputStream outputStream, int i10) {
        return new d(outputStream, i10);
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static CodedOutputStream f0(byte[] bArr) {
        return g0(bArr, 0, bArr.length);
    }

    public static int g(int i10, AbstractC2283g abstractC2283g) {
        return U(i10) + h(abstractC2283g);
    }

    public static CodedOutputStream g0(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    public static int h(AbstractC2283g abstractC2283g) {
        return C(abstractC2283g.size());
    }

    public static int i(int i10, double d10) {
        return U(i10) + j(d10);
    }

    public static int j(double d10) {
        return 8;
    }

    public static int k(int i10, int i11) {
        return U(i10) + l(i11);
    }

    public static int l(int i10) {
        return w(i10);
    }

    public static int m(int i10, int i11) {
        return U(i10) + n(i11);
    }

    public static int n(int i10) {
        return 4;
    }

    public static int o(int i10, long j10) {
        return U(i10) + p(j10);
    }

    public static int p(long j10) {
        return 8;
    }

    public static int q(int i10, float f10) {
        return U(i10) + r(f10);
    }

    public static int r(float f10) {
        return 4;
    }

    @Deprecated
    static int s(int i10, P p10, f0 f0Var) {
        return (U(i10) * 2) + u(p10, f0Var);
    }

    @Deprecated
    public static int t(P p10) {
        return p10.getSerializedSize();
    }

    @Deprecated
    static int u(P p10, f0 f0Var) {
        return ((AbstractC2277a) p10).f(f0Var);
    }

    public static int v(int i10, int i11) {
        return U(i10) + w(i11);
    }

    public static int w(int i10) {
        return Y(i10);
    }

    public static int x(int i10, long j10) {
        return U(i10) + y(j10);
    }

    public static int y(long j10) {
        return Y(j10);
    }

    public static int z(int i10, B b10) {
        return (U(1) * 2) + V(2, i10) + A(3, b10);
    }

    @Deprecated
    final void A0(int i10, P p10, f0 f0Var) throws IOException {
        V0(i10, 3);
        C0(p10, f0Var);
        V0(i10, 4);
    }

    @Deprecated
    public final void B0(P p10) throws IOException {
        p10.d(this);
    }

    @Deprecated
    final void C0(P p10, f0 f0Var) throws IOException {
        f0Var.h(p10, this.f18027a);
    }

    public abstract void D0(int i10, int i11) throws IOException;

    public abstract void E0(int i10) throws IOException;

    public final void F0(int i10, long j10) throws IOException {
        Y0(i10, j10);
    }

    public final void G0(long j10) throws IOException {
        Z0(j10);
    }

    abstract void H0(int i10, P p10, f0 f0Var) throws IOException;

    public abstract void I0(P p10) throws IOException;

    public abstract void J0(int i10, P p10) throws IOException;

    public abstract void K0(int i10, AbstractC2283g abstractC2283g) throws IOException;

    public final void L0(int i10, int i11) throws IOException {
        t0(i10, i11);
    }

    public final void M0(int i10) throws IOException {
        u0(i10);
    }

    public final void N0(int i10, long j10) throws IOException {
        v0(i10, j10);
    }

    public final void O0(long j10) throws IOException {
        w0(j10);
    }

    public final void P0(int i10, int i11) throws IOException {
        W0(i10, Z(i11));
    }

    public final void Q0(int i10) throws IOException {
        X0(Z(i10));
    }

    public final void R0(int i10, long j10) throws IOException {
        Y0(i10, a0(j10));
    }

    public final void S0(long j10) throws IOException {
        Z0(a0(j10));
    }

    public abstract void T0(int i10, String str) throws IOException;

    public abstract void U0(String str) throws IOException;

    public abstract void V0(int i10, int i11) throws IOException;

    public abstract void W0(int i10, int i11) throws IOException;

    public abstract void X0(int i10) throws IOException;

    public abstract void Y0(int i10, long j10) throws IOException;

    public abstract void Z0(long j10) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.AbstractC2282f
    public abstract void a(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void b0() throws IOException;

    public final void c() {
        if (h0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void c0(String str, p0.d dVar) throws IOException {
        f18025c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C2300y.f18360b);
        try {
            X0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException(e10);
        }
    }

    boolean d0() {
        return this.f18028b;
    }

    public abstract int h0();

    public abstract void i0(byte b10) throws IOException;

    public abstract void j0(int i10, boolean z10) throws IOException;

    public final void k0(boolean z10) throws IOException {
        i0(z10 ? (byte) 1 : (byte) 0);
    }

    public final void l0(byte[] bArr) throws IOException {
        m0(bArr, 0, bArr.length);
    }

    abstract void m0(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void n0(int i10, AbstractC2283g abstractC2283g) throws IOException;

    public abstract void o0(AbstractC2283g abstractC2283g) throws IOException;

    public final void p0(int i10, double d10) throws IOException {
        v0(i10, Double.doubleToRawLongBits(d10));
    }

    public final void q0(double d10) throws IOException {
        w0(Double.doubleToRawLongBits(d10));
    }

    public final void r0(int i10, int i11) throws IOException {
        D0(i10, i11);
    }

    public final void s0(int i10) throws IOException {
        E0(i10);
    }

    public abstract void t0(int i10, int i11) throws IOException;

    public abstract void u0(int i10) throws IOException;

    public abstract void v0(int i10, long j10) throws IOException;

    public abstract void w0(long j10) throws IOException;

    public final void x0(int i10, float f10) throws IOException {
        t0(i10, Float.floatToRawIntBits(f10));
    }

    public final void y0(float f10) throws IOException {
        u0(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    public final void z0(int i10, P p10) throws IOException {
        V0(i10, 3);
        B0(p10);
        V0(i10, 4);
    }

    private CodedOutputStream() {
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f18033e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18034f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f18035g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f18036h;

        c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f18033e = bArr;
            this.f18034f = i10;
            this.f18036h = i10;
            this.f18035g = i12;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void D0(int i10, int i11) throws IOException {
            V0(i10, 0);
            E0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void E0(int i10) throws IOException {
            if (i10 >= 0) {
                X0(i10);
            } else {
                Z0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        final void H0(int i10, P p10, f0 f0Var) throws IOException {
            V0(i10, 2);
            X0(((AbstractC2277a) p10).f(f0Var));
            f0Var.h(p10, this.f18027a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void I0(P p10) throws IOException {
            X0(p10.getSerializedSize());
            p10.d(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void J0(int i10, P p10) throws IOException {
            V0(1, 3);
            W0(2, i10);
            b1(3, p10);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void K0(int i10, AbstractC2283g abstractC2283g) throws IOException {
            V0(1, 3);
            W0(2, i10);
            n0(3, abstractC2283g);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void T0(int i10, String str) throws IOException {
            V0(i10, 2);
            U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void U0(String str) throws IOException {
            int i10 = this.f18036h;
            try {
                int iW = CodedOutputStream.W(str.length() * 3);
                int iW2 = CodedOutputStream.W(str.length());
                if (iW2 != iW) {
                    X0(p0.c(str));
                    this.f18036h = p0.b(str, this.f18033e, this.f18036h, h0());
                    return;
                }
                int i11 = i10 + iW2;
                this.f18036h = i11;
                int iB = p0.b(str, this.f18033e, i11, h0());
                this.f18036h = i10;
                X0((iB - i10) - iW2);
                this.f18036h = iB;
            } catch (p0.d e10) {
                this.f18036h = i10;
                c0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void V0(int i10, int i11) throws IOException {
            X0(q0.c(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void W0(int i10, int i11) throws IOException {
            V0(i10, 0);
            X0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void X0(int i10) throws IOException {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f18033e;
                    int i11 = this.f18036h;
                    this.f18036h = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & 255);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18036h), Integer.valueOf(this.f18035g), 1), e10);
                }
            }
            byte[] bArr2 = this.f18033e;
            int i12 = this.f18036h;
            this.f18036h = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Y0(int i10, long j10) throws IOException {
            V0(i10, 0);
            Z0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Z0(long j10) throws IOException {
            if (CodedOutputStream.f18026d && h0() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f18033e;
                    int i10 = this.f18036h;
                    this.f18036h = i10 + 1;
                    o0.H(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f18033e;
                int i11 = this.f18036h;
                this.f18036h = i11 + 1;
                o0.H(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f18033e;
                    int i12 = this.f18036h;
                    this.f18036h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18036h), Integer.valueOf(this.f18035g), 1), e10);
                }
            }
            byte[] bArr4 = this.f18033e;
            int i13 = this.f18036h;
            this.f18036h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC2282f
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            a1(bArr, i10, i11);
        }

        public final void a1(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f18033e, this.f18036h, i11);
                this.f18036h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18036h), Integer.valueOf(this.f18035g), Integer.valueOf(i11)), e10);
            }
        }

        public final void b1(int i10, P p10) throws IOException {
            V0(i10, 2);
            I0(p10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int h0() {
            return this.f18035g - this.f18036h;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(byte b10) throws IOException {
            try {
                byte[] bArr = this.f18033e;
                int i10 = this.f18036h;
                this.f18036h = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18036h), Integer.valueOf(this.f18035g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i10, boolean z10) throws IOException {
            V0(i10, 0);
            i0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(byte[] bArr, int i10, int i11) throws IOException {
            X0(i11);
            a1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i10, AbstractC2283g abstractC2283g) throws IOException {
            V0(i10, 2);
            o0(abstractC2283g);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(AbstractC2283g abstractC2283g) throws IOException {
            X0(abstractC2283g.size());
            abstractC2283g.I(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t0(int i10, int i11) throws IOException {
            V0(i10, 5);
            u0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void u0(int i10) throws IOException {
            try {
                byte[] bArr = this.f18033e;
                int i11 = this.f18036h;
                int i12 = i11 + 1;
                this.f18036h = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f18036h = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f18036h = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f18036h = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18036h), Integer.valueOf(this.f18035g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void v0(int i10, long j10) throws IOException {
            V0(i10, 1);
            w0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void w0(long j10) throws IOException {
            try {
                byte[] bArr = this.f18033e;
                int i10 = this.f18036h;
                int i11 = i10 + 1;
                this.f18036h = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f18036h = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f18036h = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f18036h = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f18036h = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f18036h = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f18036h = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f18036h = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18036h), Integer.valueOf(this.f18035g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void b0() {
        }
    }
}
