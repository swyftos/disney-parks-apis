package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class j extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f7758c = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f7759d = q1.B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    k f7760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7761b;

    private static abstract class b extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final byte[] f7762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f7763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f7764g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7765h;

        b(int i6) {
            super();
            if (i6 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i6, 20)];
            this.f7762e = bArr;
            this.f7763f = bArr.length;
        }

        final void a1(byte b7) {
            byte[] bArr = this.f7762e;
            int i6 = this.f7764g;
            this.f7764g = i6 + 1;
            bArr[i6] = b7;
            this.f7765h++;
        }

        final void b1(int i6) {
            byte[] bArr = this.f7762e;
            int i7 = this.f7764g;
            int i8 = i7 + 1;
            this.f7764g = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f7764g = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f7764g = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f7764g = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
            this.f7765h += 4;
        }

        final void c1(long j6) {
            byte[] bArr = this.f7762e;
            int i6 = this.f7764g;
            int i7 = i6 + 1;
            this.f7764g = i7;
            bArr[i6] = (byte) (j6 & 255);
            int i8 = i6 + 2;
            this.f7764g = i8;
            bArr[i7] = (byte) ((j6 >> 8) & 255);
            int i9 = i6 + 3;
            this.f7764g = i9;
            bArr[i8] = (byte) ((j6 >> 16) & 255);
            int i10 = i6 + 4;
            this.f7764g = i10;
            bArr[i9] = (byte) (255 & (j6 >> 24));
            int i11 = i6 + 5;
            this.f7764g = i11;
            bArr[i10] = (byte) (((int) (j6 >> 32)) & 255);
            int i12 = i6 + 6;
            this.f7764g = i12;
            bArr[i11] = (byte) (((int) (j6 >> 40)) & 255);
            int i13 = i6 + 7;
            this.f7764g = i13;
            bArr[i12] = (byte) (((int) (j6 >> 48)) & 255);
            this.f7764g = i6 + 8;
            bArr[i13] = (byte) (((int) (j6 >> 56)) & 255);
            this.f7765h += 8;
        }

        final void d1(int i6) {
            if (i6 >= 0) {
                f1(i6);
            } else {
                g1(i6);
            }
        }

        final void e1(int i6, int i7) {
            f1(s1.c(i6, i7));
        }

        final void f1(int i6) {
            if (!j.f7759d) {
                while ((i6 & (-128)) != 0) {
                    byte[] bArr = this.f7762e;
                    int i7 = this.f7764g;
                    this.f7764g = i7 + 1;
                    bArr[i7] = (byte) ((i6 | 128) & 255);
                    this.f7765h++;
                    i6 >>>= 7;
                }
                byte[] bArr2 = this.f7762e;
                int i8 = this.f7764g;
                this.f7764g = i8 + 1;
                bArr2[i8] = (byte) i6;
                this.f7765h++;
                return;
            }
            long j6 = this.f7764g;
            while ((i6 & (-128)) != 0) {
                byte[] bArr3 = this.f7762e;
                int i9 = this.f7764g;
                this.f7764g = i9 + 1;
                q1.H(bArr3, i9, (byte) ((i6 | 128) & 255));
                i6 >>>= 7;
            }
            byte[] bArr4 = this.f7762e;
            int i10 = this.f7764g;
            this.f7764g = i10 + 1;
            q1.H(bArr4, i10, (byte) i6);
            this.f7765h += (int) (((long) this.f7764g) - j6);
        }

        final void g1(long j6) {
            if (!j.f7759d) {
                while ((j6 & (-128)) != 0) {
                    byte[] bArr = this.f7762e;
                    int i6 = this.f7764g;
                    this.f7764g = i6 + 1;
                    bArr[i6] = (byte) ((((int) j6) | 128) & 255);
                    this.f7765h++;
                    j6 >>>= 7;
                }
                byte[] bArr2 = this.f7762e;
                int i7 = this.f7764g;
                this.f7764g = i7 + 1;
                bArr2[i7] = (byte) j6;
                this.f7765h++;
                return;
            }
            long j7 = this.f7764g;
            while ((j6 & (-128)) != 0) {
                byte[] bArr3 = this.f7762e;
                int i8 = this.f7764g;
                this.f7764g = i8 + 1;
                q1.H(bArr3, i8, (byte) ((((int) j6) | 128) & 255));
                j6 >>>= 7;
            }
            byte[] bArr4 = this.f7762e;
            int i9 = this.f7764g;
            this.f7764g = i9 + 1;
            q1.H(bArr4, i9, (byte) j6);
            this.f7765h += (int) (((long) this.f7764g) - j7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final int h0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static class c extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f7766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f7767f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7768g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f7769h;

        c(byte[] bArr, int i6, int i7) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i8 = i6 + i7;
            if ((i6 | i7 | (bArr.length - i8)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i6), Integer.valueOf(i7)));
            }
            this.f7766e = bArr;
            this.f7767f = i6;
            this.f7769h = i6;
            this.f7768g = i8;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void D0(int i6, int i7) throws IOException {
            V0(i6, 0);
            E0(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void E0(int i6) throws IOException {
            if (i6 >= 0) {
                X0(i6);
            } else {
                Z0(i6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        final void H0(int i6, r0 r0Var, g1 g1Var) throws IOException {
            V0(i6, 2);
            X0(((androidx.datastore.preferences.protobuf.a) r0Var).d(g1Var));
            g1Var.e(r0Var, this.f7760a);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void I0(r0 r0Var) throws IOException {
            X0(r0Var.getSerializedSize());
            r0Var.a(this);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void J0(int i6, r0 r0Var) throws IOException {
            V0(1, 3);
            W0(2, i6);
            b1(3, r0Var);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void K0(int i6, g gVar) throws IOException {
            V0(1, 3);
            W0(2, i6);
            n0(3, gVar);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void T0(int i6, String str) throws IOException {
            V0(i6, 2);
            U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void U0(String str) throws IOException {
            int i6 = this.f7769h;
            try {
                int iW = j.W(str.length() * 3);
                int iW2 = j.W(str.length());
                if (iW2 != iW) {
                    X0(r1.c(str));
                    this.f7769h = r1.b(str, this.f7766e, this.f7769h, h0());
                    return;
                }
                int i7 = i6 + iW2;
                this.f7769h = i7;
                int iB = r1.b(str, this.f7766e, i7, h0());
                this.f7769h = i6;
                X0((iB - i6) - iW2);
                this.f7769h = iB;
            } catch (r1.d e7) {
                this.f7769h = i6;
                c0(str, e7);
            } catch (IndexOutOfBoundsException e8) {
                throw new d(e8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void V0(int i6, int i7) throws IOException {
            X0(s1.c(i6, i7));
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void W0(int i6, int i7) throws IOException {
            V0(i6, 0);
            X0(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void X0(int i6) throws IOException {
            while ((i6 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f7766e;
                    int i7 = this.f7769h;
                    this.f7769h = i7 + 1;
                    bArr[i7] = (byte) ((i6 | 128) & 255);
                    i6 >>>= 7;
                } catch (IndexOutOfBoundsException e7) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7769h), Integer.valueOf(this.f7768g), 1), e7);
                }
            }
            byte[] bArr2 = this.f7766e;
            int i8 = this.f7769h;
            this.f7769h = i8 + 1;
            bArr2[i8] = (byte) i6;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void Y0(int i6, long j6) throws IOException {
            V0(i6, 0);
            Z0(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void Z0(long j6) throws IOException {
            if (j.f7759d && h0() >= 10) {
                while ((j6 & (-128)) != 0) {
                    byte[] bArr = this.f7766e;
                    int i6 = this.f7769h;
                    this.f7769h = i6 + 1;
                    q1.H(bArr, i6, (byte) ((((int) j6) | 128) & 255));
                    j6 >>>= 7;
                }
                byte[] bArr2 = this.f7766e;
                int i7 = this.f7769h;
                this.f7769h = i7 + 1;
                q1.H(bArr2, i7, (byte) j6);
                return;
            }
            while ((j6 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f7766e;
                    int i8 = this.f7769h;
                    this.f7769h = i8 + 1;
                    bArr3[i8] = (byte) ((((int) j6) | 128) & 255);
                    j6 >>>= 7;
                } catch (IndexOutOfBoundsException e7) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7769h), Integer.valueOf(this.f7768g), 1), e7);
                }
            }
            byte[] bArr4 = this.f7766e;
            int i9 = this.f7769h;
            this.f7769h = i9 + 1;
            bArr4[i9] = (byte) j6;
        }

        @Override // androidx.datastore.preferences.protobuf.j, androidx.datastore.preferences.protobuf.f
        public final void a(byte[] bArr, int i6, int i7) throws IOException {
            a1(bArr, i6, i7);
        }

        public final void a1(byte[] bArr, int i6, int i7) throws IOException {
            try {
                System.arraycopy(bArr, i6, this.f7766e, this.f7769h, i7);
                this.f7769h += i7;
            } catch (IndexOutOfBoundsException e7) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7769h), Integer.valueOf(this.f7768g), Integer.valueOf(i7)), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void b0() {
        }

        public final void b1(int i6, r0 r0Var) throws IOException {
            V0(i6, 2);
            I0(r0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final int h0() {
            return this.f7768g - this.f7769h;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void i0(byte b7) throws IOException {
            try {
                byte[] bArr = this.f7766e;
                int i6 = this.f7769h;
                this.f7769h = i6 + 1;
                bArr[i6] = b7;
            } catch (IndexOutOfBoundsException e7) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7769h), Integer.valueOf(this.f7768g), 1), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void j0(int i6, boolean z6) throws IOException {
            V0(i6, 0);
            i0(z6 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void m0(byte[] bArr, int i6, int i7) throws IOException {
            X0(i7);
            a1(bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void n0(int i6, g gVar) throws IOException {
            V0(i6, 2);
            o0(gVar);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void o0(g gVar) throws IOException {
            X0(gVar.size());
            gVar.z(this);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void t0(int i6, int i7) throws IOException {
            V0(i6, 5);
            u0(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void u0(int i6) throws IOException {
            try {
                byte[] bArr = this.f7766e;
                int i7 = this.f7769h;
                int i8 = i7 + 1;
                this.f7769h = i8;
                bArr[i7] = (byte) (i6 & 255);
                int i9 = i7 + 2;
                this.f7769h = i9;
                bArr[i8] = (byte) ((i6 >> 8) & 255);
                int i10 = i7 + 3;
                this.f7769h = i10;
                bArr[i9] = (byte) ((i6 >> 16) & 255);
                this.f7769h = i7 + 4;
                bArr[i10] = (byte) ((i6 >> 24) & 255);
            } catch (IndexOutOfBoundsException e7) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7769h), Integer.valueOf(this.f7768g), 1), e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void v0(int i6, long j6) throws IOException {
            V0(i6, 1);
            w0(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public final void w0(long j6) throws IOException {
            try {
                byte[] bArr = this.f7766e;
                int i6 = this.f7769h;
                int i7 = i6 + 1;
                this.f7769h = i7;
                bArr[i6] = (byte) (((int) j6) & 255);
                int i8 = i6 + 2;
                this.f7769h = i8;
                bArr[i7] = (byte) (((int) (j6 >> 8)) & 255);
                int i9 = i6 + 3;
                this.f7769h = i9;
                bArr[i8] = (byte) (((int) (j6 >> 16)) & 255);
                int i10 = i6 + 4;
                this.f7769h = i10;
                bArr[i9] = (byte) (((int) (j6 >> 24)) & 255);
                int i11 = i6 + 5;
                this.f7769h = i11;
                bArr[i10] = (byte) (((int) (j6 >> 32)) & 255);
                int i12 = i6 + 6;
                this.f7769h = i12;
                bArr[i11] = (byte) (((int) (j6 >> 40)) & 255);
                int i13 = i6 + 7;
                this.f7769h = i13;
                bArr[i12] = (byte) (((int) (j6 >> 48)) & 255);
                this.f7769h = i6 + 8;
                bArr[i13] = (byte) (((int) (j6 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e7) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7769h), Integer.valueOf(this.f7768g), 1), e7);
            }
        }
    }

    public static class d extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        d(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        d(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    private static final class e extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f7770i;

        e(OutputStream outputStream, int i6) {
            super(i6);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f7770i = outputStream;
        }

        private void h1() throws IOException {
            this.f7770i.write(this.f7762e, 0, this.f7764g);
            this.f7764g = 0;
        }

        private void i1(int i6) throws IOException {
            if (this.f7763f - this.f7764g < i6) {
                h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void D0(int i6, int i7) throws IOException {
            i1(20);
            e1(i6, 0);
            d1(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void E0(int i6) throws IOException {
            if (i6 >= 0) {
                X0(i6);
            } else {
                Z0(i6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        void H0(int i6, r0 r0Var, g1 g1Var) throws IOException {
            V0(i6, 2);
            l1(r0Var, g1Var);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void I0(r0 r0Var) throws IOException {
            X0(r0Var.getSerializedSize());
            r0Var.a(this);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void J0(int i6, r0 r0Var) throws IOException {
            V0(1, 3);
            W0(2, i6);
            k1(3, r0Var);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void K0(int i6, g gVar) throws IOException {
            V0(1, 3);
            W0(2, i6);
            n0(3, gVar);
            V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void T0(int i6, String str) throws IOException {
            V0(i6, 2);
            U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void U0(String str) throws IOException {
            int iC;
            try {
                int length = str.length() * 3;
                int iW = j.W(length);
                int i6 = iW + length;
                int i7 = this.f7763f;
                if (i6 > i7) {
                    byte[] bArr = new byte[length];
                    int iB = r1.b(str, bArr, 0, length);
                    X0(iB);
                    a(bArr, 0, iB);
                    return;
                }
                if (i6 > i7 - this.f7764g) {
                    h1();
                }
                int iW2 = j.W(str.length());
                int i8 = this.f7764g;
                try {
                    if (iW2 == iW) {
                        int i9 = i8 + iW2;
                        this.f7764g = i9;
                        int iB2 = r1.b(str, this.f7762e, i9, this.f7763f - i9);
                        this.f7764g = i8;
                        iC = (iB2 - i8) - iW2;
                        f1(iC);
                        this.f7764g = iB2;
                    } else {
                        iC = r1.c(str);
                        f1(iC);
                        this.f7764g = r1.b(str, this.f7762e, this.f7764g, iC);
                    }
                    this.f7765h += iC;
                } catch (r1.d e7) {
                    this.f7765h -= this.f7764g - i8;
                    this.f7764g = i8;
                    throw e7;
                } catch (ArrayIndexOutOfBoundsException e8) {
                    throw new d(e8);
                }
            } catch (r1.d e9) {
                c0(str, e9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void V0(int i6, int i7) throws IOException {
            X0(s1.c(i6, i7));
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void W0(int i6, int i7) throws IOException {
            i1(20);
            e1(i6, 0);
            f1(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void X0(int i6) throws IOException {
            i1(5);
            f1(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void Y0(int i6, long j6) throws IOException {
            i1(20);
            e1(i6, 0);
            g1(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void Z0(long j6) throws IOException {
            i1(10);
            g1(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.j, androidx.datastore.preferences.protobuf.f
        public void a(byte[] bArr, int i6, int i7) throws IOException {
            j1(bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void b0() throws IOException {
            if (this.f7764g > 0) {
                h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void i0(byte b7) throws IOException {
            if (this.f7764g == this.f7763f) {
                h1();
            }
            a1(b7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void j0(int i6, boolean z6) throws IOException {
            i1(11);
            e1(i6, 0);
            a1(z6 ? (byte) 1 : (byte) 0);
        }

        public void j1(byte[] bArr, int i6, int i7) throws IOException {
            int i8 = this.f7763f;
            int i9 = this.f7764g;
            if (i8 - i9 >= i7) {
                System.arraycopy(bArr, i6, this.f7762e, i9, i7);
                this.f7764g += i7;
                this.f7765h += i7;
                return;
            }
            int i10 = i8 - i9;
            System.arraycopy(bArr, i6, this.f7762e, i9, i10);
            int i11 = i6 + i10;
            int i12 = i7 - i10;
            this.f7764g = this.f7763f;
            this.f7765h += i10;
            h1();
            if (i12 <= this.f7763f) {
                System.arraycopy(bArr, i11, this.f7762e, 0, i12);
                this.f7764g = i12;
            } else {
                this.f7770i.write(bArr, i11, i12);
            }
            this.f7765h += i12;
        }

        public void k1(int i6, r0 r0Var) throws IOException {
            V0(i6, 2);
            I0(r0Var);
        }

        void l1(r0 r0Var, g1 g1Var) throws IOException {
            X0(((androidx.datastore.preferences.protobuf.a) r0Var).d(g1Var));
            g1Var.e(r0Var, this.f7760a);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void m0(byte[] bArr, int i6, int i7) throws IOException {
            X0(i7);
            j1(bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void n0(int i6, g gVar) throws IOException {
            V0(i6, 2);
            o0(gVar);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void o0(g gVar) throws IOException {
            X0(gVar.size());
            gVar.z(this);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void t0(int i6, int i7) throws IOException {
            i1(14);
            e1(i6, 5);
            b1(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void u0(int i6) throws IOException {
            i1(4);
            b1(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void v0(int i6, long j6) throws IOException {
            i1(18);
            e1(i6, 1);
            c1(j6);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public void w0(long j6) throws IOException {
            i1(8);
            c1(j6);
        }
    }

    public static int A(int i6, d0 d0Var) {
        return U(i6) + B(d0Var);
    }

    public static int B(d0 d0Var) {
        return C(d0Var.b());
    }

    static int C(int i6) {
        return W(i6) + i6;
    }

    public static int D(int i6, r0 r0Var) {
        return (U(1) * 2) + V(2, i6) + E(3, r0Var);
    }

    public static int E(int i6, r0 r0Var) {
        return U(i6) + G(r0Var);
    }

    static int F(int i6, r0 r0Var, g1 g1Var) {
        return U(i6) + H(r0Var, g1Var);
    }

    public static int G(r0 r0Var) {
        return C(r0Var.getSerializedSize());
    }

    static int H(r0 r0Var, g1 g1Var) {
        return C(((androidx.datastore.preferences.protobuf.a) r0Var).d(g1Var));
    }

    static int I(int i6) {
        if (i6 > 4096) {
            return 4096;
        }
        return i6;
    }

    public static int J(int i6, g gVar) {
        return (U(1) * 2) + V(2, i6) + g(3, gVar);
    }

    public static int K(int i6, int i7) {
        return U(i6) + L(i7);
    }

    public static int L(int i6) {
        return 4;
    }

    public static int M(int i6, long j6) {
        return U(i6) + N(j6);
    }

    public static int N(long j6) {
        return 8;
    }

    public static int O(int i6, int i7) {
        return U(i6) + P(i7);
    }

    public static int P(int i6) {
        return W(Z(i6));
    }

    public static int Q(int i6, long j6) {
        return U(i6) + R(j6);
    }

    public static int R(long j6) {
        return Y(a0(j6));
    }

    public static int S(int i6, String str) {
        return U(i6) + T(str);
    }

    public static int T(String str) {
        int length;
        try {
            length = r1.c(str);
        } catch (r1.d unused) {
            length = str.getBytes(z.f7906b).length;
        }
        return C(length);
    }

    public static int U(int i6) {
        return W(s1.c(i6, 0));
    }

    public static int V(int i6, int i7) {
        return U(i6) + W(i7);
    }

    public static int W(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int X(int i6, long j6) {
        return U(i6) + Y(j6);
    }

    public static int Y(long j6) {
        return (640 - (Long.numberOfLeadingZeros(j6) * 9)) >>> 6;
    }

    public static int Z(int i6) {
        return (i6 >> 31) ^ (i6 << 1);
    }

    public static long a0(long j6) {
        return (j6 >> 63) ^ (j6 << 1);
    }

    public static int d(int i6, boolean z6) {
        return U(i6) + e(z6);
    }

    public static int e(boolean z6) {
        return 1;
    }

    public static j e0(OutputStream outputStream, int i6) {
        return new e(outputStream, i6);
    }

    public static int f(byte[] bArr) {
        return C(bArr.length);
    }

    public static j f0(byte[] bArr) {
        return g0(bArr, 0, bArr.length);
    }

    public static int g(int i6, g gVar) {
        return U(i6) + h(gVar);
    }

    public static j g0(byte[] bArr, int i6, int i7) {
        return new c(bArr, i6, i7);
    }

    public static int h(g gVar) {
        return C(gVar.size());
    }

    public static int i(int i6, double d7) {
        return U(i6) + j(d7);
    }

    public static int j(double d7) {
        return 8;
    }

    public static int k(int i6, int i7) {
        return U(i6) + l(i7);
    }

    public static int l(int i6) {
        return w(i6);
    }

    public static int m(int i6, int i7) {
        return U(i6) + n(i7);
    }

    public static int n(int i6) {
        return 4;
    }

    public static int o(int i6, long j6) {
        return U(i6) + p(j6);
    }

    public static int p(long j6) {
        return 8;
    }

    public static int q(int i6, float f6) {
        return U(i6) + r(f6);
    }

    public static int r(float f6) {
        return 4;
    }

    @Deprecated
    static int s(int i6, r0 r0Var, g1 g1Var) {
        return (U(i6) * 2) + u(r0Var, g1Var);
    }

    @Deprecated
    public static int t(r0 r0Var) {
        return r0Var.getSerializedSize();
    }

    @Deprecated
    static int u(r0 r0Var, g1 g1Var) {
        return ((androidx.datastore.preferences.protobuf.a) r0Var).d(g1Var);
    }

    public static int v(int i6, int i7) {
        return U(i6) + w(i7);
    }

    public static int w(int i6) {
        return Y(i6);
    }

    public static int x(int i6, long j6) {
        return U(i6) + y(j6);
    }

    public static int y(long j6) {
        return Y(j6);
    }

    public static int z(int i6, d0 d0Var) {
        return (U(1) * 2) + V(2, i6) + A(3, d0Var);
    }

    @Deprecated
    final void A0(int i6, r0 r0Var, g1 g1Var) throws IOException {
        V0(i6, 3);
        C0(r0Var, g1Var);
        V0(i6, 4);
    }

    @Deprecated
    public final void B0(r0 r0Var) throws IOException {
        r0Var.a(this);
    }

    @Deprecated
    final void C0(r0 r0Var, g1 g1Var) throws IOException {
        g1Var.e(r0Var, this.f7760a);
    }

    public abstract void D0(int i6, int i7) throws IOException;

    public abstract void E0(int i6) throws IOException;

    public final void F0(int i6, long j6) throws IOException {
        Y0(i6, j6);
    }

    public final void G0(long j6) throws IOException {
        Z0(j6);
    }

    abstract void H0(int i6, r0 r0Var, g1 g1Var) throws IOException;

    public abstract void I0(r0 r0Var) throws IOException;

    public abstract void J0(int i6, r0 r0Var) throws IOException;

    public abstract void K0(int i6, g gVar) throws IOException;

    public final void L0(int i6, int i7) throws IOException {
        t0(i6, i7);
    }

    public final void M0(int i6) throws IOException {
        u0(i6);
    }

    public final void N0(int i6, long j6) throws IOException {
        v0(i6, j6);
    }

    public final void O0(long j6) throws IOException {
        w0(j6);
    }

    public final void P0(int i6, int i7) throws IOException {
        W0(i6, Z(i7));
    }

    public final void Q0(int i6) throws IOException {
        X0(Z(i6));
    }

    public final void R0(int i6, long j6) throws IOException {
        Y0(i6, a0(j6));
    }

    public final void S0(long j6) throws IOException {
        Z0(a0(j6));
    }

    public abstract void T0(int i6, String str) throws IOException;

    public abstract void U0(String str) throws IOException;

    public abstract void V0(int i6, int i7) throws IOException;

    public abstract void W0(int i6, int i7) throws IOException;

    public abstract void X0(int i6) throws IOException;

    public abstract void Y0(int i6, long j6) throws IOException;

    public abstract void Z0(long j6) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.f
    public abstract void a(byte[] bArr, int i6, int i7) throws IOException;

    public abstract void b0() throws IOException;

    public final void c() {
        if (h0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void c0(String str, r1.d dVar) throws IOException {
        f7758c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(z.f7906b);
        try {
            X0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e7) {
            throw new d(e7);
        }
    }

    boolean d0() {
        return this.f7761b;
    }

    public abstract int h0();

    public abstract void i0(byte b7) throws IOException;

    public abstract void j0(int i6, boolean z6) throws IOException;

    public final void k0(boolean z6) throws IOException {
        i0(z6 ? (byte) 1 : (byte) 0);
    }

    public final void l0(byte[] bArr) throws IOException {
        m0(bArr, 0, bArr.length);
    }

    abstract void m0(byte[] bArr, int i6, int i7) throws IOException;

    public abstract void n0(int i6, g gVar) throws IOException;

    public abstract void o0(g gVar) throws IOException;

    public final void p0(int i6, double d7) throws IOException {
        v0(i6, Double.doubleToRawLongBits(d7));
    }

    public final void q0(double d7) throws IOException {
        w0(Double.doubleToRawLongBits(d7));
    }

    public final void r0(int i6, int i7) throws IOException {
        D0(i6, i7);
    }

    public final void s0(int i6) throws IOException {
        E0(i6);
    }

    public abstract void t0(int i6, int i7) throws IOException;

    public abstract void u0(int i6) throws IOException;

    public abstract void v0(int i6, long j6) throws IOException;

    public abstract void w0(long j6) throws IOException;

    public final void x0(int i6, float f6) throws IOException {
        t0(i6, Float.floatToRawIntBits(f6));
    }

    public final void y0(float f6) throws IOException {
        u0(Float.floatToRawIntBits(f6));
    }

    @Deprecated
    public final void z0(int i6, r0 r0Var) throws IOException {
        V0(i6, 3);
        B0(r0Var);
        V0(i6, 4);
    }

    private j() {
    }
}
