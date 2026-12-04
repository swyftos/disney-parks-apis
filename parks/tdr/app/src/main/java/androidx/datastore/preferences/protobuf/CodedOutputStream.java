package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class CodedOutputStream extends AbstractC0809f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f8673c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f8674d = o0.B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C0813j f8675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8676b;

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
        final byte[] f8677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f8678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f8680h;

        b(int i5) {
            super();
            if (i5 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i5, 20)];
            this.f8677e = bArr;
            this.f8678f = bArr.length;
        }

        final void a1(byte b5) {
            byte[] bArr = this.f8677e;
            int i5 = this.f8679g;
            this.f8679g = i5 + 1;
            bArr[i5] = b5;
            this.f8680h++;
        }

        final void b1(int i5) {
            byte[] bArr = this.f8677e;
            int i6 = this.f8679g;
            int i7 = i6 + 1;
            this.f8679g = i7;
            bArr[i6] = (byte) (i5 & 255);
            int i8 = i6 + 2;
            this.f8679g = i8;
            bArr[i7] = (byte) ((i5 >> 8) & 255);
            int i9 = i6 + 3;
            this.f8679g = i9;
            bArr[i8] = (byte) ((i5 >> 16) & 255);
            this.f8679g = i6 + 4;
            bArr[i9] = (byte) ((i5 >> 24) & 255);
            this.f8680h += 4;
        }

        final void c1(long j5) {
            byte[] bArr = this.f8677e;
            int i5 = this.f8679g;
            int i6 = i5 + 1;
            this.f8679g = i6;
            bArr[i5] = (byte) (j5 & 255);
            int i7 = i5 + 2;
            this.f8679g = i7;
            bArr[i6] = (byte) ((j5 >> 8) & 255);
            int i8 = i5 + 3;
            this.f8679g = i8;
            bArr[i7] = (byte) ((j5 >> 16) & 255);
            int i9 = i5 + 4;
            this.f8679g = i9;
            bArr[i8] = (byte) (255 & (j5 >> 24));
            int i10 = i5 + 5;
            this.f8679g = i10;
            bArr[i9] = (byte) (((int) (j5 >> 32)) & 255);
            int i11 = i5 + 6;
            this.f8679g = i11;
            bArr[i10] = (byte) (((int) (j5 >> 40)) & 255);
            int i12 = i5 + 7;
            this.f8679g = i12;
            bArr[i11] = (byte) (((int) (j5 >> 48)) & 255);
            this.f8679g = i5 + 8;
            bArr[i12] = (byte) (((int) (j5 >> 56)) & 255);
            this.f8680h += 8;
        }

        final void d1(int i5) {
            if (i5 >= 0) {
                f1(i5);
            } else {
                g1(i5);
            }
        }

        final void e1(int i5, int i6) {
            f1(q0.c(i5, i6));
        }

        final void f1(int i5) {
            if (!CodedOutputStream.f8674d) {
                while ((i5 & (-128)) != 0) {
                    byte[] bArr = this.f8677e;
                    int i6 = this.f8679g;
                    this.f8679g = i6 + 1;
                    bArr[i6] = (byte) ((i5 | 128) & 255);
                    this.f8680h++;
                    i5 >>>= 7;
                }
                byte[] bArr2 = this.f8677e;
                int i7 = this.f8679g;
                this.f8679g = i7 + 1;
                bArr2[i7] = (byte) i5;
                this.f8680h++;
                return;
            }
            long j5 = this.f8679g;
            while ((i5 & (-128)) != 0) {
                byte[] bArr3 = this.f8677e;
                int i8 = this.f8679g;
                this.f8679g = i8 + 1;
                o0.H(bArr3, i8, (byte) ((i5 | 128) & 255));
                i5 >>>= 7;
            }
            byte[] bArr4 = this.f8677e;
            int i9 = this.f8679g;
            this.f8679g = i9 + 1;
            o0.H(bArr4, i9, (byte) i5);
            this.f8680h += (int) (((long) this.f8679g) - j5);
        }

        final void g1(long j5) {
            if (!CodedOutputStream.f8674d) {
                while ((j5 & (-128)) != 0) {
                    byte[] bArr = this.f8677e;
                    int i5 = this.f8679g;
                    this.f8679g = i5 + 1;
                    bArr[i5] = (byte) ((((int) j5) | 128) & 255);
                    this.f8680h++;
                    j5 >>>= 7;
                }
                byte[] bArr2 = this.f8677e;
                int i6 = this.f8679g;
                this.f8679g = i6 + 1;
                bArr2[i6] = (byte) j5;
                this.f8680h++;
                return;
            }
            long j6 = this.f8679g;
            while ((j5 & (-128)) != 0) {
                byte[] bArr3 = this.f8677e;
                int i7 = this.f8679g;
                this.f8679g = i7 + 1;
                o0.H(bArr3, i7, (byte) ((((int) j5) | 128) & 255));
                j5 >>>= 7;
            }
            byte[] bArr4 = this.f8677e;
            int i8 = this.f8679g;
            this.f8679g = i8 + 1;
            o0.H(bArr4, i8, (byte) j5);
            this.f8680h += (int) (((long) this.f8679g) - j6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int h0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f8685i;

        d(OutputStream outputStream, int i5) {
            super(i5);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f8685i = outputStream;
        }

        private void h1() throws IOException {
            this.f8685i.write(this.f8677e, 0, this.f8679g);
            this.f8679g = 0;
        }

        private void i1(int i5) throws IOException {
            if (this.f8678f - this.f8679g < i5) {
                h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void D0(int i5, int i6) throws IOException {
            i1(20);
            e1(i5, 0);
            d1(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void E0(int i5) throws IOException {
            if (i5 >= 0) {
                X0(i5);
            } else {
                Z0(i5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void H0(int i5, P p5, f0 f0Var) throws IOException {
            V0(i5, 2);
            l1(p5, f0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void I0(P p5) throws IOException {
            X0(p5.getSerializedSize());
            p5.d(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void J0(int i5, P p5) throws IOException {
            V0(1, 3);
            W0(2, i5);
            k1(3, p5);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void K0(int i5, AbstractC0810g abstractC0810g) throws IOException {
            V0(1, 3);
            W0(2, i5);
            n0(3, abstractC0810g);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void T0(int i5, String str) throws IOException {
            V0(i5, 2);
            U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void U0(String str) throws IOException {
            int iC;
            try {
                int length = str.length() * 3;
                int iW = CodedOutputStream.W(length);
                int i5 = iW + length;
                int i6 = this.f8678f;
                if (i5 > i6) {
                    byte[] bArr = new byte[length];
                    int iB = p0.b(str, bArr, 0, length);
                    X0(iB);
                    a(bArr, 0, iB);
                    return;
                }
                if (i5 > i6 - this.f8679g) {
                    h1();
                }
                int iW2 = CodedOutputStream.W(str.length());
                int i7 = this.f8679g;
                try {
                    if (iW2 == iW) {
                        int i8 = i7 + iW2;
                        this.f8679g = i8;
                        int iB2 = p0.b(str, this.f8677e, i8, this.f8678f - i8);
                        this.f8679g = i7;
                        iC = (iB2 - i7) - iW2;
                        f1(iC);
                        this.f8679g = iB2;
                    } else {
                        iC = p0.c(str);
                        f1(iC);
                        this.f8679g = p0.b(str, this.f8677e, this.f8679g, iC);
                    }
                    this.f8680h += iC;
                } catch (p0.d e5) {
                    this.f8680h -= this.f8679g - i7;
                    this.f8679g = i7;
                    throw e5;
                } catch (ArrayIndexOutOfBoundsException e6) {
                    throw new OutOfSpaceException(e6);
                }
            } catch (p0.d e7) {
                c0(str, e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void V0(int i5, int i6) throws IOException {
            X0(q0.c(i5, i6));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void W0(int i5, int i6) throws IOException {
            i1(20);
            e1(i5, 0);
            f1(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void X0(int i5) throws IOException {
            i1(5);
            f1(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Y0(int i5, long j5) throws IOException {
            i1(20);
            e1(i5, 0);
            g1(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Z0(long j5) throws IOException {
            i1(10);
            g1(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC0809f
        public void a(byte[] bArr, int i5, int i6) throws IOException {
            j1(bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void b0() throws IOException {
            if (this.f8679g > 0) {
                h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void i0(byte b5) throws IOException {
            if (this.f8679g == this.f8678f) {
                h1();
            }
            a1(b5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void j0(int i5, boolean z4) throws IOException {
            i1(11);
            e1(i5, 0);
            a1(z4 ? (byte) 1 : (byte) 0);
        }

        public void j1(byte[] bArr, int i5, int i6) throws IOException {
            int i7 = this.f8678f;
            int i8 = this.f8679g;
            if (i7 - i8 >= i6) {
                System.arraycopy(bArr, i5, this.f8677e, i8, i6);
                this.f8679g += i6;
                this.f8680h += i6;
                return;
            }
            int i9 = i7 - i8;
            System.arraycopy(bArr, i5, this.f8677e, i8, i9);
            int i10 = i5 + i9;
            int i11 = i6 - i9;
            this.f8679g = this.f8678f;
            this.f8680h += i9;
            h1();
            if (i11 <= this.f8678f) {
                System.arraycopy(bArr, i10, this.f8677e, 0, i11);
                this.f8679g = i11;
            } else {
                this.f8685i.write(bArr, i10, i11);
            }
            this.f8680h += i11;
        }

        public void k1(int i5, P p5) throws IOException {
            V0(i5, 2);
            I0(p5);
        }

        void l1(P p5, f0 f0Var) throws IOException {
            X0(((AbstractC0804a) p5).f(f0Var));
            f0Var.h(p5, this.f8675a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void m0(byte[] bArr, int i5, int i6) throws IOException {
            X0(i6);
            j1(bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n0(int i5, AbstractC0810g abstractC0810g) throws IOException {
            V0(i5, 2);
            o0(abstractC0810g);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void o0(AbstractC0810g abstractC0810g) throws IOException {
            X0(abstractC0810g.size());
            abstractC0810g.G(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void t0(int i5, int i6) throws IOException {
            i1(14);
            e1(i5, 5);
            b1(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u0(int i5) throws IOException {
            i1(4);
            b1(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v0(int i5, long j5) throws IOException {
            i1(18);
            e1(i5, 1);
            c1(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void w0(long j5) throws IOException {
            i1(8);
            c1(j5);
        }
    }

    public static int A(int i5, B b5) {
        return U(i5) + B(b5);
    }

    public static int B(B b5) {
        return C(b5.b());
    }

    static int C(int i5) {
        return W(i5) + i5;
    }

    public static int D(int i5, P p5) {
        return (U(1) * 2) + V(2, i5) + E(3, p5);
    }

    public static int E(int i5, P p5) {
        return U(i5) + G(p5);
    }

    static int F(int i5, P p5, f0 f0Var) {
        return U(i5) + H(p5, f0Var);
    }

    public static int G(P p5) {
        return C(p5.getSerializedSize());
    }

    static int H(P p5, f0 f0Var) {
        return C(((AbstractC0804a) p5).f(f0Var));
    }

    static int I(int i5) {
        if (i5 > 4096) {
            return 4096;
        }
        return i5;
    }

    public static int J(int i5, AbstractC0810g abstractC0810g) {
        return (U(1) * 2) + V(2, i5) + g(3, abstractC0810g);
    }

    public static int K(int i5, int i6) {
        return U(i5) + L(i6);
    }

    public static int L(int i5) {
        return 4;
    }

    public static int M(int i5, long j5) {
        return U(i5) + N(j5);
    }

    public static int N(long j5) {
        return 8;
    }

    public static int O(int i5, int i6) {
        return U(i5) + P(i6);
    }

    public static int P(int i5) {
        return W(Z(i5));
    }

    public static int Q(int i5, long j5) {
        return U(i5) + R(j5);
    }

    public static int R(long j5) {
        return Y(a0(j5));
    }

    public static int S(int i5, String str) {
        return U(i5) + T(str);
    }

    public static int T(String str) {
        int length;
        try {
            length = p0.c(str);
        } catch (p0.d unused) {
            length = str.getBytes(C0827y.f9008b).length;
        }
        return C(length);
    }

    public static int U(int i5) {
        return W(q0.c(i5, 0));
    }

    public static int V(int i5, int i6) {
        return U(i5) + W(i6);
    }

    public static int W(int i5) {
        return (352 - (Integer.numberOfLeadingZeros(i5) * 9)) >>> 6;
    }

    public static int X(int i5, long j5) {
        return U(i5) + Y(j5);
    }

    public static int Y(long j5) {
        return (640 - (Long.numberOfLeadingZeros(j5) * 9)) >>> 6;
    }

    public static int Z(int i5) {
        return (i5 >> 31) ^ (i5 << 1);
    }

    public static long a0(long j5) {
        return (j5 >> 63) ^ (j5 << 1);
    }

    public static int d(int i5, boolean z4) {
        return U(i5) + e(z4);
    }

    public static int e(boolean z4) {
        return 1;
    }

    public static CodedOutputStream e0(OutputStream outputStream, int i5) {
        return new d(outputStream, i5);
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static CodedOutputStream f0(byte[] bArr) {
        return g0(bArr, 0, bArr.length);
    }

    public static int g(int i5, AbstractC0810g abstractC0810g) {
        return U(i5) + h(abstractC0810g);
    }

    public static CodedOutputStream g0(byte[] bArr, int i5, int i6) {
        return new c(bArr, i5, i6);
    }

    public static int h(AbstractC0810g abstractC0810g) {
        return C(abstractC0810g.size());
    }

    public static int i(int i5, double d5) {
        return U(i5) + j(d5);
    }

    public static int j(double d5) {
        return 8;
    }

    public static int k(int i5, int i6) {
        return U(i5) + l(i6);
    }

    public static int l(int i5) {
        return w(i5);
    }

    public static int m(int i5, int i6) {
        return U(i5) + n(i6);
    }

    public static int n(int i5) {
        return 4;
    }

    public static int o(int i5, long j5) {
        return U(i5) + p(j5);
    }

    public static int p(long j5) {
        return 8;
    }

    public static int q(int i5, float f5) {
        return U(i5) + r(f5);
    }

    public static int r(float f5) {
        return 4;
    }

    @Deprecated
    static int s(int i5, P p5, f0 f0Var) {
        return (U(i5) * 2) + u(p5, f0Var);
    }

    @Deprecated
    public static int t(P p5) {
        return p5.getSerializedSize();
    }

    @Deprecated
    static int u(P p5, f0 f0Var) {
        return ((AbstractC0804a) p5).f(f0Var);
    }

    public static int v(int i5, int i6) {
        return U(i5) + w(i6);
    }

    public static int w(int i5) {
        return Y(i5);
    }

    public static int x(int i5, long j5) {
        return U(i5) + y(j5);
    }

    public static int y(long j5) {
        return Y(j5);
    }

    public static int z(int i5, B b5) {
        return (U(1) * 2) + V(2, i5) + A(3, b5);
    }

    @Deprecated
    final void A0(int i5, P p5, f0 f0Var) throws IOException {
        V0(i5, 3);
        C0(p5, f0Var);
        V0(i5, 4);
    }

    @Deprecated
    public final void B0(P p5) throws IOException {
        p5.d(this);
    }

    @Deprecated
    final void C0(P p5, f0 f0Var) throws IOException {
        f0Var.h(p5, this.f8675a);
    }

    public abstract void D0(int i5, int i6) throws IOException;

    public abstract void E0(int i5) throws IOException;

    public final void F0(int i5, long j5) throws IOException {
        Y0(i5, j5);
    }

    public final void G0(long j5) throws IOException {
        Z0(j5);
    }

    abstract void H0(int i5, P p5, f0 f0Var) throws IOException;

    public abstract void I0(P p5) throws IOException;

    public abstract void J0(int i5, P p5) throws IOException;

    public abstract void K0(int i5, AbstractC0810g abstractC0810g) throws IOException;

    public final void L0(int i5, int i6) throws IOException {
        t0(i5, i6);
    }

    public final void M0(int i5) throws IOException {
        u0(i5);
    }

    public final void N0(int i5, long j5) throws IOException {
        v0(i5, j5);
    }

    public final void O0(long j5) throws IOException {
        w0(j5);
    }

    public final void P0(int i5, int i6) throws IOException {
        W0(i5, Z(i6));
    }

    public final void Q0(int i5) throws IOException {
        X0(Z(i5));
    }

    public final void R0(int i5, long j5) throws IOException {
        Y0(i5, a0(j5));
    }

    public final void S0(long j5) throws IOException {
        Z0(a0(j5));
    }

    public abstract void T0(int i5, String str) throws IOException;

    public abstract void U0(String str) throws IOException;

    public abstract void V0(int i5, int i6) throws IOException;

    public abstract void W0(int i5, int i6) throws IOException;

    public abstract void X0(int i5) throws IOException;

    public abstract void Y0(int i5, long j5) throws IOException;

    public abstract void Z0(long j5) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.AbstractC0809f
    public abstract void a(byte[] bArr, int i5, int i6) throws IOException;

    public abstract void b0() throws IOException;

    public final void c() {
        if (h0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void c0(String str, p0.d dVar) throws IOException {
        f8673c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C0827y.f9008b);
        try {
            X0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e5) {
            throw new OutOfSpaceException(e5);
        }
    }

    boolean d0() {
        return this.f8676b;
    }

    public abstract int h0();

    public abstract void i0(byte b5) throws IOException;

    public abstract void j0(int i5, boolean z4) throws IOException;

    public final void k0(boolean z4) throws IOException {
        i0(z4 ? (byte) 1 : (byte) 0);
    }

    public final void l0(byte[] bArr) throws IOException {
        m0(bArr, 0, bArr.length);
    }

    abstract void m0(byte[] bArr, int i5, int i6) throws IOException;

    public abstract void n0(int i5, AbstractC0810g abstractC0810g) throws IOException;

    public abstract void o0(AbstractC0810g abstractC0810g) throws IOException;

    public final void p0(int i5, double d5) throws IOException {
        v0(i5, Double.doubleToRawLongBits(d5));
    }

    public final void q0(double d5) throws IOException {
        w0(Double.doubleToRawLongBits(d5));
    }

    public final void r0(int i5, int i6) throws IOException {
        D0(i5, i6);
    }

    public final void s0(int i5) throws IOException {
        E0(i5);
    }

    public abstract void t0(int i5, int i6) throws IOException;

    public abstract void u0(int i5) throws IOException;

    public abstract void v0(int i5, long j5) throws IOException;

    public abstract void w0(long j5) throws IOException;

    public final void x0(int i5, float f5) throws IOException {
        t0(i5, Float.floatToRawIntBits(f5));
    }

    public final void y0(float f5) throws IOException {
        u0(Float.floatToRawIntBits(f5));
    }

    @Deprecated
    public final void z0(int i5, P p5) throws IOException {
        V0(i5, 3);
        B0(p5);
        V0(i5, 4);
    }

    private CodedOutputStream() {
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f8681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f8682f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f8683g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f8684h;

        c(byte[] bArr, int i5, int i6) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i7 = i5 + i6;
            if ((i5 | i6 | (bArr.length - i7)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i6)));
            }
            this.f8681e = bArr;
            this.f8682f = i5;
            this.f8684h = i5;
            this.f8683g = i7;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void D0(int i5, int i6) throws IOException {
            V0(i5, 0);
            E0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void E0(int i5) throws IOException {
            if (i5 >= 0) {
                X0(i5);
            } else {
                Z0(i5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        final void H0(int i5, P p5, f0 f0Var) throws IOException {
            V0(i5, 2);
            X0(((AbstractC0804a) p5).f(f0Var));
            f0Var.h(p5, this.f8675a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void I0(P p5) throws IOException {
            X0(p5.getSerializedSize());
            p5.d(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void J0(int i5, P p5) throws IOException {
            V0(1, 3);
            W0(2, i5);
            b1(3, p5);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void K0(int i5, AbstractC0810g abstractC0810g) throws IOException {
            V0(1, 3);
            W0(2, i5);
            n0(3, abstractC0810g);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void T0(int i5, String str) throws IOException {
            V0(i5, 2);
            U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void U0(String str) throws IOException {
            int i5 = this.f8684h;
            try {
                int iW = CodedOutputStream.W(str.length() * 3);
                int iW2 = CodedOutputStream.W(str.length());
                if (iW2 != iW) {
                    X0(p0.c(str));
                    this.f8684h = p0.b(str, this.f8681e, this.f8684h, h0());
                    return;
                }
                int i6 = i5 + iW2;
                this.f8684h = i6;
                int iB = p0.b(str, this.f8681e, i6, h0());
                this.f8684h = i5;
                X0((iB - i5) - iW2);
                this.f8684h = iB;
            } catch (p0.d e5) {
                this.f8684h = i5;
                c0(str, e5);
            } catch (IndexOutOfBoundsException e6) {
                throw new OutOfSpaceException(e6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void V0(int i5, int i6) throws IOException {
            X0(q0.c(i5, i6));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void W0(int i5, int i6) throws IOException {
            V0(i5, 0);
            X0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void X0(int i5) throws IOException {
            while ((i5 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f8681e;
                    int i6 = this.f8684h;
                    this.f8684h = i6 + 1;
                    bArr[i6] = (byte) ((i5 | 128) & 255);
                    i5 >>>= 7;
                } catch (IndexOutOfBoundsException e5) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8684h), Integer.valueOf(this.f8683g), 1), e5);
                }
            }
            byte[] bArr2 = this.f8681e;
            int i7 = this.f8684h;
            this.f8684h = i7 + 1;
            bArr2[i7] = (byte) i5;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Y0(int i5, long j5) throws IOException {
            V0(i5, 0);
            Z0(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Z0(long j5) throws IOException {
            if (CodedOutputStream.f8674d && h0() >= 10) {
                while ((j5 & (-128)) != 0) {
                    byte[] bArr = this.f8681e;
                    int i5 = this.f8684h;
                    this.f8684h = i5 + 1;
                    o0.H(bArr, i5, (byte) ((((int) j5) | 128) & 255));
                    j5 >>>= 7;
                }
                byte[] bArr2 = this.f8681e;
                int i6 = this.f8684h;
                this.f8684h = i6 + 1;
                o0.H(bArr2, i6, (byte) j5);
                return;
            }
            while ((j5 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f8681e;
                    int i7 = this.f8684h;
                    this.f8684h = i7 + 1;
                    bArr3[i7] = (byte) ((((int) j5) | 128) & 255);
                    j5 >>>= 7;
                } catch (IndexOutOfBoundsException e5) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8684h), Integer.valueOf(this.f8683g), 1), e5);
                }
            }
            byte[] bArr4 = this.f8681e;
            int i8 = this.f8684h;
            this.f8684h = i8 + 1;
            bArr4[i8] = (byte) j5;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC0809f
        public final void a(byte[] bArr, int i5, int i6) throws IOException {
            a1(bArr, i5, i6);
        }

        public final void a1(byte[] bArr, int i5, int i6) throws IOException {
            try {
                System.arraycopy(bArr, i5, this.f8681e, this.f8684h, i6);
                this.f8684h += i6;
            } catch (IndexOutOfBoundsException e5) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8684h), Integer.valueOf(this.f8683g), Integer.valueOf(i6)), e5);
            }
        }

        public final void b1(int i5, P p5) throws IOException {
            V0(i5, 2);
            I0(p5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int h0() {
            return this.f8683g - this.f8684h;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(byte b5) throws IOException {
            try {
                byte[] bArr = this.f8681e;
                int i5 = this.f8684h;
                this.f8684h = i5 + 1;
                bArr[i5] = b5;
            } catch (IndexOutOfBoundsException e5) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8684h), Integer.valueOf(this.f8683g), 1), e5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i5, boolean z4) throws IOException {
            V0(i5, 0);
            i0(z4 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(byte[] bArr, int i5, int i6) throws IOException {
            X0(i6);
            a1(bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i5, AbstractC0810g abstractC0810g) throws IOException {
            V0(i5, 2);
            o0(abstractC0810g);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(AbstractC0810g abstractC0810g) throws IOException {
            X0(abstractC0810g.size());
            abstractC0810g.G(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t0(int i5, int i6) throws IOException {
            V0(i5, 5);
            u0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void u0(int i5) throws IOException {
            try {
                byte[] bArr = this.f8681e;
                int i6 = this.f8684h;
                int i7 = i6 + 1;
                this.f8684h = i7;
                bArr[i6] = (byte) (i5 & 255);
                int i8 = i6 + 2;
                this.f8684h = i8;
                bArr[i7] = (byte) ((i5 >> 8) & 255);
                int i9 = i6 + 3;
                this.f8684h = i9;
                bArr[i8] = (byte) ((i5 >> 16) & 255);
                this.f8684h = i6 + 4;
                bArr[i9] = (byte) ((i5 >> 24) & 255);
            } catch (IndexOutOfBoundsException e5) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8684h), Integer.valueOf(this.f8683g), 1), e5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void v0(int i5, long j5) throws IOException {
            V0(i5, 1);
            w0(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void w0(long j5) throws IOException {
            try {
                byte[] bArr = this.f8681e;
                int i5 = this.f8684h;
                int i6 = i5 + 1;
                this.f8684h = i6;
                bArr[i5] = (byte) (((int) j5) & 255);
                int i7 = i5 + 2;
                this.f8684h = i7;
                bArr[i6] = (byte) (((int) (j5 >> 8)) & 255);
                int i8 = i5 + 3;
                this.f8684h = i8;
                bArr[i7] = (byte) (((int) (j5 >> 16)) & 255);
                int i9 = i5 + 4;
                this.f8684h = i9;
                bArr[i8] = (byte) (((int) (j5 >> 24)) & 255);
                int i10 = i5 + 5;
                this.f8684h = i10;
                bArr[i9] = (byte) (((int) (j5 >> 32)) & 255);
                int i11 = i5 + 6;
                this.f8684h = i11;
                bArr[i10] = (byte) (((int) (j5 >> 40)) & 255);
                int i12 = i5 + 7;
                this.f8684h = i12;
                bArr[i11] = (byte) (((int) (j5 >> 48)) & 255);
                this.f8684h = i5 + 8;
                bArr[i12] = (byte) (((int) (j5 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e5) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8684h), Integer.valueOf(this.f8683g), 1), e5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void b0() {
        }
    }
}
