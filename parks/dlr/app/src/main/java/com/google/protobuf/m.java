package com.google.protobuf;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class m extends i {
    private static final Logger c = Logger.getLogger(m.class.getName());
    private static final boolean d = c3.J();
    n a;
    private boolean b;

    private static abstract class b extends m {
        final byte[] e;
        final int f;
        int g;
        int h;

        b(int i) {
            super();
            if (i < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.e = bArr;
            this.f = bArr.length;
        }

        final void d1(byte b) {
            byte[] bArr = this.e;
            int i = this.g;
            this.g = i + 1;
            bArr[i] = b;
            this.h++;
        }

        final void e1(int i) {
            byte[] bArr = this.e;
            int i2 = this.g;
            int i3 = i2 + 1;
            this.g = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.g = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.g = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.g = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
            this.h += 4;
        }

        final void f1(long j) {
            byte[] bArr = this.e;
            int i = this.g;
            int i2 = i + 1;
            this.g = i2;
            bArr[i] = (byte) (j & 255);
            int i3 = i + 2;
            this.g = i3;
            bArr[i2] = (byte) ((j >> 8) & 255);
            int i4 = i + 3;
            this.g = i4;
            bArr[i3] = (byte) ((j >> 16) & 255);
            int i5 = i + 4;
            this.g = i5;
            bArr[i4] = (byte) (255 & (j >> 24));
            int i6 = i + 5;
            this.g = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.g = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.g = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.g = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            this.h += 8;
        }

        final void g1(int i) {
            if (i >= 0) {
                i1(i);
            } else {
                j1(i);
            }
        }

        final void h1(int i, int i2) {
            i1(e3.c(i, i2));
        }

        final void i1(int i) {
            if (!m.d) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | Gestures.TYPE_LONG_PRESS);
                    this.h++;
                    i >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr2[i3] = (byte) i;
                this.h++;
                return;
            }
            long j = this.g;
            while ((i & (-128)) != 0) {
                byte[] bArr3 = this.e;
                int i4 = this.g;
                this.g = i4 + 1;
                c3.Q(bArr3, i4, (byte) ((i & 127) | Gestures.TYPE_LONG_PRESS));
                i >>>= 7;
            }
            byte[] bArr4 = this.e;
            int i5 = this.g;
            this.g = i5 + 1;
            c3.Q(bArr4, i5, (byte) i);
            this.h += (int) (((long) this.g) - j);
        }

        @Override // com.google.protobuf.m
        public final int j0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        final void j1(long j) {
            if (!m.d) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    bArr[i] = (byte) ((((int) j) & 127) | Gestures.TYPE_LONG_PRESS);
                    this.h++;
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.g;
                this.g = i2 + 1;
                bArr2[i2] = (byte) j;
                this.h++;
                return;
            }
            long j2 = this.g;
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.e;
                int i3 = this.g;
                this.g = i3 + 1;
                c3.Q(bArr3, i3, (byte) ((((int) j) & 127) | Gestures.TYPE_LONG_PRESS));
                j >>>= 7;
            }
            byte[] bArr4 = this.e;
            int i4 = this.g;
            this.g = i4 + 1;
            c3.Q(bArr4, i4, (byte) j);
            this.h += (int) (((long) this.g) - j2);
        }
    }

    private static class c extends m {
        private final byte[] e;
        private final int f;
        private final int g;
        private int h;

        c(byte[] bArr, int i, int i2) {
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

        @Override // com.google.protobuf.m
        public final void F0(int i, int i2) throws IOException {
            Y0(i, 0);
            G0(i2);
        }

        @Override // com.google.protobuf.m
        public final void G0(int i) throws IOException {
            if (i >= 0) {
                a1(i);
            } else {
                c1(i);
            }
        }

        @Override // com.google.protobuf.m
        public final void J0(int i, k1 k1Var) throws IOException {
            Y0(i, 2);
            L0(k1Var);
        }

        @Override // com.google.protobuf.m
        final void K0(int i, k1 k1Var, i2 i2Var) throws IOException {
            Y0(i, 2);
            a1(((com.google.protobuf.b) k1Var).getSerializedSize(i2Var));
            i2Var.e(k1Var, this.a);
        }

        @Override // com.google.protobuf.m
        public final void L0(k1 k1Var) throws IOException {
            a1(k1Var.getSerializedSize());
            k1Var.writeTo(this);
        }

        @Override // com.google.protobuf.m
        public final void M0(int i, k1 k1Var) throws IOException {
            Y0(1, 3);
            Z0(2, i);
            J0(3, k1Var);
            Y0(1, 4);
        }

        @Override // com.google.protobuf.m
        public final void N0(int i, j jVar) throws IOException {
            Y0(1, 3);
            Z0(2, i);
            p0(3, jVar);
            Y0(1, 4);
        }

        @Override // com.google.protobuf.m
        public final void W0(int i, String str) throws IOException {
            Y0(i, 2);
            X0(str);
        }

        @Override // com.google.protobuf.m
        public final void X0(String str) throws IOException {
            int i = this.h;
            try {
                int iY = m.Y(str.length() * 3);
                int iY2 = m.Y(str.length());
                if (iY2 != iY) {
                    a1(d3.j(str));
                    this.h = d3.i(str, this.e, this.h, j0());
                    return;
                }
                int i2 = i + iY2;
                this.h = i2;
                int i3 = d3.i(str, this.e, i2, j0());
                this.h = i;
                a1((i3 - i) - iY2);
                this.h = i3;
            } catch (d3.d e) {
                this.h = i;
                e0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new d(e2);
            }
        }

        @Override // com.google.protobuf.m
        public final void Y0(int i, int i2) throws IOException {
            a1(e3.c(i, i2));
        }

        @Override // com.google.protobuf.m
        public final void Z0(int i, int i2) throws IOException {
            Y0(i, 0);
            a1(i2);
        }

        @Override // com.google.protobuf.i
        public final void a(ByteBuffer byteBuffer) throws IOException {
            d1(byteBuffer);
        }

        @Override // com.google.protobuf.m
        public final void a1(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr = this.e;
                    int i2 = this.h;
                    this.h = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | Gestures.TYPE_LONG_PRESS);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
                }
            }
            byte[] bArr2 = this.e;
            int i3 = this.h;
            this.h = i3 + 1;
            bArr2[i3] = (byte) i;
        }

        @Override // com.google.protobuf.m, com.google.protobuf.i
        public final void b(byte[] bArr, int i, int i2) throws IOException {
            e1(bArr, i, i2);
        }

        @Override // com.google.protobuf.m
        public final void b1(int i, long j) throws IOException {
            Y0(i, 0);
            c1(j);
        }

        @Override // com.google.protobuf.m
        public final void c1(long j) throws IOException {
            if (m.d && j0() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.h;
                    this.h = i + 1;
                    c3.Q(bArr, i, (byte) ((((int) j) & 127) | Gestures.TYPE_LONG_PRESS));
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.h;
                this.h = i2 + 1;
                c3.Q(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.e;
                    int i3 = this.h;
                    this.h = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | Gestures.TYPE_LONG_PRESS);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
                }
            }
            byte[] bArr4 = this.e;
            int i4 = this.h;
            this.h = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.protobuf.m
        public void d0() {
        }

        public final void d1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.e, this.h, iRemaining);
                this.h += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), Integer.valueOf(iRemaining)), e);
            }
        }

        public final void e1(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.e, this.h, i2);
                this.h += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.protobuf.m
        public final int j0() {
            return this.g - this.h;
        }

        @Override // com.google.protobuf.m
        public final void k0(byte b) throws IOException {
            try {
                byte[] bArr = this.e;
                int i = this.h;
                this.h = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }

        @Override // com.google.protobuf.m
        public final void l0(int i, boolean z) throws IOException {
            Y0(i, 0);
            k0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.m
        public final void o0(byte[] bArr, int i, int i2) throws IOException {
            a1(i2);
            e1(bArr, i, i2);
        }

        @Override // com.google.protobuf.m
        public final void p0(int i, j jVar) throws IOException {
            Y0(i, 2);
            q0(jVar);
        }

        @Override // com.google.protobuf.m
        public final void q0(j jVar) throws IOException {
            a1(jVar.size());
            jVar.U(this);
        }

        @Override // com.google.protobuf.m
        public final void v0(int i, int i2) throws IOException {
            Y0(i, 5);
            w0(i2);
        }

        @Override // com.google.protobuf.m
        public final void w0(int i) throws IOException {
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
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }

        @Override // com.google.protobuf.m
        public final void x0(int i, long j) throws IOException {
            Y0(i, 1);
            y0(j);
        }

        @Override // com.google.protobuf.m
        public final void y0(long j) throws IOException {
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
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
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
        private final OutputStream i;

        e(OutputStream outputStream, int i) {
            super(i);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.i = outputStream;
        }

        private void k1() throws IOException {
            this.i.write(this.e, 0, this.g);
            this.g = 0;
        }

        private void l1(int i) throws IOException {
            if (this.f - this.g < i) {
                k1();
            }
        }

        @Override // com.google.protobuf.m
        public void F0(int i, int i2) throws IOException {
            l1(20);
            h1(i, 0);
            g1(i2);
        }

        @Override // com.google.protobuf.m
        public void G0(int i) throws IOException {
            if (i >= 0) {
                a1(i);
            } else {
                c1(i);
            }
        }

        @Override // com.google.protobuf.m
        public void J0(int i, k1 k1Var) throws IOException {
            Y0(i, 2);
            L0(k1Var);
        }

        @Override // com.google.protobuf.m
        void K0(int i, k1 k1Var, i2 i2Var) throws IOException {
            Y0(i, 2);
            o1(k1Var, i2Var);
        }

        @Override // com.google.protobuf.m
        public void L0(k1 k1Var) throws IOException {
            a1(k1Var.getSerializedSize());
            k1Var.writeTo(this);
        }

        @Override // com.google.protobuf.m
        public void M0(int i, k1 k1Var) throws IOException {
            Y0(1, 3);
            Z0(2, i);
            J0(3, k1Var);
            Y0(1, 4);
        }

        @Override // com.google.protobuf.m
        public void N0(int i, j jVar) throws IOException {
            Y0(1, 3);
            Z0(2, i);
            p0(3, jVar);
            Y0(1, 4);
        }

        @Override // com.google.protobuf.m
        public void W0(int i, String str) throws IOException {
            Y0(i, 2);
            X0(str);
        }

        @Override // com.google.protobuf.m
        public void X0(String str) throws IOException {
            int iJ;
            try {
                int length = str.length() * 3;
                int iY = m.Y(length);
                int i = iY + length;
                int i2 = this.f;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int i3 = d3.i(str, bArr, 0, length);
                    a1(i3);
                    b(bArr, 0, i3);
                    return;
                }
                if (i > i2 - this.g) {
                    k1();
                }
                int iY2 = m.Y(str.length());
                int i4 = this.g;
                try {
                    if (iY2 == iY) {
                        int i5 = i4 + iY2;
                        this.g = i5;
                        int i6 = d3.i(str, this.e, i5, this.f - i5);
                        this.g = i4;
                        iJ = (i6 - i4) - iY2;
                        i1(iJ);
                        this.g = i6;
                    } else {
                        iJ = d3.j(str);
                        i1(iJ);
                        this.g = d3.i(str, this.e, this.g, iJ);
                    }
                    this.h += iJ;
                } catch (d3.d e) {
                    this.h -= this.g - i4;
                    this.g = i4;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new d(e2);
                }
            } catch (d3.d e3) {
                e0(str, e3);
            }
        }

        @Override // com.google.protobuf.m
        public void Y0(int i, int i2) throws IOException {
            a1(e3.c(i, i2));
        }

        @Override // com.google.protobuf.m
        public void Z0(int i, int i2) throws IOException {
            l1(20);
            h1(i, 0);
            i1(i2);
        }

        @Override // com.google.protobuf.i
        public void a(ByteBuffer byteBuffer) throws IOException {
            m1(byteBuffer);
        }

        @Override // com.google.protobuf.m
        public void a1(int i) throws IOException {
            l1(5);
            i1(i);
        }

        @Override // com.google.protobuf.m, com.google.protobuf.i
        public void b(byte[] bArr, int i, int i2) throws IOException {
            n1(bArr, i, i2);
        }

        @Override // com.google.protobuf.m
        public void b1(int i, long j) throws IOException {
            l1(20);
            h1(i, 0);
            j1(j);
        }

        @Override // com.google.protobuf.m
        public void c1(long j) throws IOException {
            l1(10);
            j1(j);
        }

        @Override // com.google.protobuf.m
        public void d0() throws IOException {
            if (this.g > 0) {
                k1();
            }
        }

        @Override // com.google.protobuf.m
        public void k0(byte b) throws IOException {
            if (this.g == this.f) {
                k1();
            }
            d1(b);
        }

        @Override // com.google.protobuf.m
        public void l0(int i, boolean z) throws IOException {
            l1(11);
            h1(i, 0);
            d1(z ? (byte) 1 : (byte) 0);
        }

        public void m1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i = this.f;
            int i2 = this.g;
            if (i - i2 >= iRemaining) {
                byteBuffer.get(this.e, i2, iRemaining);
                this.g += iRemaining;
                this.h += iRemaining;
                return;
            }
            int i3 = i - i2;
            byteBuffer.get(this.e, i2, i3);
            int i4 = iRemaining - i3;
            this.g = this.f;
            this.h += i3;
            k1();
            while (true) {
                int i5 = this.f;
                if (i4 <= i5) {
                    byteBuffer.get(this.e, 0, i4);
                    this.g = i4;
                    this.h += i4;
                    return;
                } else {
                    byteBuffer.get(this.e, 0, i5);
                    this.i.write(this.e, 0, this.f);
                    int i6 = this.f;
                    i4 -= i6;
                    this.h += i6;
                }
            }
        }

        public void n1(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f;
            int i4 = this.g;
            if (i3 - i4 >= i2) {
                System.arraycopy(bArr, i, this.e, i4, i2);
                this.g += i2;
                this.h += i2;
                return;
            }
            int i5 = i3 - i4;
            System.arraycopy(bArr, i, this.e, i4, i5);
            int i6 = i + i5;
            int i7 = i2 - i5;
            this.g = this.f;
            this.h += i5;
            k1();
            if (i7 <= this.f) {
                System.arraycopy(bArr, i6, this.e, 0, i7);
                this.g = i7;
            } else {
                this.i.write(bArr, i6, i7);
            }
            this.h += i7;
        }

        @Override // com.google.protobuf.m
        public void o0(byte[] bArr, int i, int i2) throws IOException {
            a1(i2);
            n1(bArr, i, i2);
        }

        void o1(k1 k1Var, i2 i2Var) throws IOException {
            a1(((com.google.protobuf.b) k1Var).getSerializedSize(i2Var));
            i2Var.e(k1Var, this.a);
        }

        @Override // com.google.protobuf.m
        public void p0(int i, j jVar) throws IOException {
            Y0(i, 2);
            q0(jVar);
        }

        @Override // com.google.protobuf.m
        public void q0(j jVar) throws IOException {
            a1(jVar.size());
            jVar.U(this);
        }

        @Override // com.google.protobuf.m
        public void v0(int i, int i2) throws IOException {
            l1(14);
            h1(i, 5);
            e1(i2);
        }

        @Override // com.google.protobuf.m
        public void w0(int i) throws IOException {
            l1(4);
            e1(i);
        }

        @Override // com.google.protobuf.m
        public void x0(int i, long j) throws IOException {
            l1(18);
            h1(i, 1);
            f1(j);
        }

        @Override // com.google.protobuf.m
        public void y0(long j) throws IOException {
            l1(8);
            f1(j);
        }
    }

    public static int A(long j) {
        return a0(j);
    }

    public static int B(int i, s0 s0Var) {
        return (W(1) * 2) + X(2, i) + C(3, s0Var);
    }

    public static int C(int i, s0 s0Var) {
        return W(i) + D(s0Var);
    }

    public static int D(s0 s0Var) {
        return E(s0Var.c());
    }

    static int E(int i) {
        return Y(i) + i;
    }

    public static int F(int i, k1 k1Var) {
        return (W(1) * 2) + X(2, i) + G(3, k1Var);
    }

    public static int G(int i, k1 k1Var) {
        return W(i) + I(k1Var);
    }

    static int H(int i, k1 k1Var, i2 i2Var) {
        return W(i) + J(k1Var, i2Var);
    }

    public static int I(k1 k1Var) {
        return E(k1Var.getSerializedSize());
    }

    static int J(k1 k1Var, i2 i2Var) {
        return E(((com.google.protobuf.b) k1Var).getSerializedSize(i2Var));
    }

    static int K(int i) {
        return i > 4096 ? AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH : i;
    }

    public static int L(int i, j jVar) {
        return (W(1) * 2) + X(2, i) + h(3, jVar);
    }

    public static int M(int i, int i2) {
        return W(i) + N(i2);
    }

    public static int N(int i) {
        return 4;
    }

    public static int O(int i, long j) {
        return W(i) + P(j);
    }

    public static int P(long j) {
        return 8;
    }

    public static int Q(int i, int i2) {
        return W(i) + R(i2);
    }

    public static int R(int i) {
        return Y(b0(i));
    }

    public static int S(int i, long j) {
        return W(i) + T(j);
    }

    public static int T(long j) {
        return a0(c0(j));
    }

    public static int U(int i, String str) {
        return W(i) + V(str);
    }

    public static int V(String str) {
        int length;
        try {
            length = d3.j(str);
        } catch (d3.d unused) {
            length = str.getBytes(m0.b).length;
        }
        return E(length);
    }

    public static int W(int i) {
        return Y(e3.c(i, 0));
    }

    public static int X(int i, int i2) {
        return W(i) + Y(i2);
    }

    public static int Y(int i) {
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

    public static int Z(int i, long j) {
        return W(i) + a0(j);
    }

    public static int a0(long j) {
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

    public static int b0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long c0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int e(int i, boolean z) {
        return W(i) + f(z);
    }

    public static int f(boolean z) {
        return 1;
    }

    public static int g(byte[] bArr) {
        return E(bArr.length);
    }

    public static m g0(OutputStream outputStream, int i) {
        return new e(outputStream, i);
    }

    public static int h(int i, j jVar) {
        return W(i) + i(jVar);
    }

    public static m h0(byte[] bArr) {
        return i0(bArr, 0, bArr.length);
    }

    public static int i(j jVar) {
        return E(jVar.size());
    }

    public static m i0(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    public static int j(int i, double d2) {
        return W(i) + k(d2);
    }

    public static int k(double d2) {
        return 8;
    }

    public static int l(int i, int i2) {
        return W(i) + m(i2);
    }

    public static int m(int i) {
        return y(i);
    }

    public static int n(int i, int i2) {
        return W(i) + o(i2);
    }

    public static int o(int i) {
        return 4;
    }

    public static int p(int i, long j) {
        return W(i) + q(j);
    }

    public static int q(long j) {
        return 8;
    }

    public static int r(int i, float f) {
        return W(i) + s(f);
    }

    public static int s(float f) {
        return 4;
    }

    @Deprecated
    public static int t(int i, k1 k1Var) {
        return (W(i) * 2) + k1Var.getSerializedSize();
    }

    @Deprecated
    static int u(int i, k1 k1Var, i2 i2Var) {
        return (W(i) * 2) + w(k1Var, i2Var);
    }

    @Deprecated
    public static int v(k1 k1Var) {
        return k1Var.getSerializedSize();
    }

    @Deprecated
    static int w(k1 k1Var, i2 i2Var) {
        return ((com.google.protobuf.b) k1Var).getSerializedSize(i2Var);
    }

    public static int x(int i, int i2) {
        return W(i) + y(i2);
    }

    public static int y(int i) {
        if (i >= 0) {
            return Y(i);
        }
        return 10;
    }

    public static int z(int i, long j) {
        return W(i) + A(j);
    }

    public final void A0(float f) throws IOException {
        w0(Float.floatToRawIntBits(f));
    }

    @Deprecated
    public final void B0(int i, k1 k1Var) throws IOException {
        Y0(i, 3);
        D0(k1Var);
        Y0(i, 4);
    }

    @Deprecated
    final void C0(int i, k1 k1Var, i2 i2Var) throws IOException {
        Y0(i, 3);
        E0(k1Var, i2Var);
        Y0(i, 4);
    }

    @Deprecated
    public final void D0(k1 k1Var) throws IOException {
        k1Var.writeTo(this);
    }

    @Deprecated
    final void E0(k1 k1Var, i2 i2Var) throws IOException {
        i2Var.e(k1Var, this.a);
    }

    public abstract void F0(int i, int i2) throws IOException;

    public abstract void G0(int i) throws IOException;

    public final void H0(int i, long j) throws IOException {
        b1(i, j);
    }

    public final void I0(long j) throws IOException {
        c1(j);
    }

    public abstract void J0(int i, k1 k1Var) throws IOException;

    abstract void K0(int i, k1 k1Var, i2 i2Var) throws IOException;

    public abstract void L0(k1 k1Var) throws IOException;

    public abstract void M0(int i, k1 k1Var) throws IOException;

    public abstract void N0(int i, j jVar) throws IOException;

    public final void O0(int i, int i2) throws IOException {
        v0(i, i2);
    }

    public final void P0(int i) throws IOException {
        w0(i);
    }

    public final void Q0(int i, long j) throws IOException {
        x0(i, j);
    }

    public final void R0(long j) throws IOException {
        y0(j);
    }

    public final void S0(int i, int i2) throws IOException {
        Z0(i, b0(i2));
    }

    public final void T0(int i) throws IOException {
        a1(b0(i));
    }

    public final void U0(int i, long j) throws IOException {
        b1(i, c0(j));
    }

    public final void V0(long j) throws IOException {
        c1(c0(j));
    }

    public abstract void W0(int i, String str) throws IOException;

    public abstract void X0(String str) throws IOException;

    public abstract void Y0(int i, int i2) throws IOException;

    public abstract void Z0(int i, int i2) throws IOException;

    public abstract void a1(int i) throws IOException;

    @Override // com.google.protobuf.i
    public abstract void b(byte[] bArr, int i, int i2) throws IOException;

    public abstract void b1(int i, long j) throws IOException;

    public abstract void c1(long j) throws IOException;

    public final void d() {
        if (j0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void d0() throws IOException;

    final void e0(String str, d3.d dVar) throws IOException {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(m0.b);
        try {
            a1(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e2) {
            throw new d(e2);
        }
    }

    boolean f0() {
        return this.b;
    }

    public abstract int j0();

    public abstract void k0(byte b2) throws IOException;

    public abstract void l0(int i, boolean z) throws IOException;

    public final void m0(boolean z) throws IOException {
        k0(z ? (byte) 1 : (byte) 0);
    }

    public final void n0(byte[] bArr) throws IOException {
        o0(bArr, 0, bArr.length);
    }

    abstract void o0(byte[] bArr, int i, int i2) throws IOException;

    public abstract void p0(int i, j jVar) throws IOException;

    public abstract void q0(j jVar) throws IOException;

    public final void r0(int i, double d2) throws IOException {
        x0(i, Double.doubleToRawLongBits(d2));
    }

    public final void s0(double d2) throws IOException {
        y0(Double.doubleToRawLongBits(d2));
    }

    public final void t0(int i, int i2) throws IOException {
        F0(i, i2);
    }

    public final void u0(int i) throws IOException {
        G0(i);
    }

    public abstract void v0(int i, int i2) throws IOException;

    public abstract void w0(int i) throws IOException;

    public abstract void x0(int i, long j) throws IOException;

    public abstract void y0(long j) throws IOException;

    public final void z0(int i, float f) throws IOException {
        v0(i, Float.floatToRawIntBits(f));
    }

    private m() {
    }
}
