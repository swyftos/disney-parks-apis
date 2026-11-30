package com.google.protobuf;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class k {
    private static volatile int f = 100;
    int a;
    int b;
    int c;
    l d;
    private boolean e;

    private static final class b extends k {
        private final byte[] g;
        private final boolean h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private boolean n;
        private int o;

        private void X() {
            int i = this.i + this.j;
            this.i = i;
            int i2 = i - this.l;
            int i3 = this.o;
            if (i2 <= i3) {
                this.j = 0;
                return;
            }
            int i4 = i2 - i3;
            this.j = i4;
            this.i = i - i4;
        }

        private void Z() throws IOException {
            if (this.i - this.k >= 10) {
                a0();
            } else {
                b0();
            }
        }

        private void a0() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.g;
                int i2 = this.k;
                this.k = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private void b0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (R() >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        @Override // com.google.protobuf.k
        public long A() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public <T extends k1> T B(y1<T> y1Var, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            T tJ = y1Var.j(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
            return tJ;
        }

        @Override // com.google.protobuf.k
        public void C(k1.a aVar, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
        }

        @Override // com.google.protobuf.k
        public int D() throws IOException {
            int i;
            int i2 = this.k;
            int i3 = this.i;
            if (i3 != i2) {
                byte[] bArr = this.g;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.k = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.k = i5;
                    return i;
                }
            }
            return (int) W();
        }

        @Override // com.google.protobuf.k
        public int F() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.k
        public long G() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public int H() throws IOException {
            return k.c(D());
        }

        @Override // com.google.protobuf.k
        public long I() throws IOException {
            return k.d(V());
        }

        @Override // com.google.protobuf.k
        public String J() throws IOException {
            int iD = D();
            if (iD > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iD <= i - i2) {
                    String str = new String(this.g, i2, iD, m0.b);
                    this.k += iD;
                    return str;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD < 0) {
                throw n0.g();
            }
            throw n0.m();
        }

        @Override // com.google.protobuf.k
        public String K() throws IOException {
            int iD = D();
            if (iD > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iD <= i - i2) {
                    String strH = d3.h(this.g, i2, iD);
                    this.k += iD;
                    return strH;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD <= 0) {
                throw n0.g();
            }
            throw n0.m();
        }

        @Override // com.google.protobuf.k
        public int L() throws IOException {
            if (g()) {
                this.m = 0;
                return 0;
            }
            int iD = D();
            this.m = iD;
            if (e3.a(iD) != 0) {
                return this.m;
            }
            throw n0.c();
        }

        @Override // com.google.protobuf.k
        public int M() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public long N() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public boolean P(int i) throws IOException {
            int iB = e3.b(i);
            if (iB == 0) {
                Z();
                return true;
            }
            if (iB == 1) {
                Y(8);
                return true;
            }
            if (iB == 2) {
                Y(D());
                return true;
            }
            if (iB == 3) {
                Q();
                a(e3.c(e3.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw n0.e();
            }
            Y(4);
            return true;
        }

        public byte R() throws IOException {
            int i = this.k;
            if (i == this.i) {
                throw n0.m();
            }
            byte[] bArr = this.g;
            this.k = i + 1;
            return bArr[i];
        }

        public byte[] S(int i) throws IOException {
            if (i > 0) {
                int i2 = this.i;
                int i3 = this.k;
                if (i <= i2 - i3) {
                    int i4 = i + i3;
                    this.k = i4;
                    return Arrays.copyOfRange(this.g, i3, i4);
                }
            }
            if (i > 0) {
                throw n0.m();
            }
            if (i == 0) {
                return m0.d;
            }
            throw n0.g();
        }

        public int T() throws IOException {
            int i = this.k;
            if (this.i - i < 4) {
                throw n0.m();
            }
            byte[] bArr = this.g;
            this.k = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public long U() throws IOException {
            int i = this.k;
            if (this.i - i < 8) {
                throw n0.m();
            }
            byte[] bArr = this.g;
            this.k = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        public long V() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.k;
            int i2 = this.i;
            if (i2 != i) {
                byte[] bArr = this.g;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.k = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i10]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i11 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i11;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.k = i4;
                    return j;
                }
            }
            return W();
        }

        long W() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bR = R();
                j |= ((long) (bR & 127)) << i;
                if ((bR & 128) == 0) {
                    return j;
                }
            }
            throw n0.f();
        }

        public void Y(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.i;
                int i3 = this.k;
                if (i <= i2 - i3) {
                    this.k = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw n0.m();
            }
            throw n0.g();
        }

        @Override // com.google.protobuf.k
        public void a(int i) throws n0 {
            if (this.m != i) {
                throw n0.b();
            }
        }

        @Override // com.google.protobuf.k
        public int e() {
            int i = this.o;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - f();
        }

        @Override // com.google.protobuf.k
        public int f() {
            return this.k - this.l;
        }

        @Override // com.google.protobuf.k
        public boolean g() throws IOException {
            return this.k == this.i;
        }

        @Override // com.google.protobuf.k
        public void p(int i) {
            this.o = i;
            X();
        }

        @Override // com.google.protobuf.k
        public int q(int i) throws n0 {
            if (i < 0) {
                throw n0.g();
            }
            int iF = i + f();
            if (iF < 0) {
                throw n0.h();
            }
            int i2 = this.o;
            if (iF > i2) {
                throw n0.m();
            }
            this.o = iF;
            X();
            return i2;
        }

        @Override // com.google.protobuf.k
        public boolean r() throws IOException {
            return V() != 0;
        }

        @Override // com.google.protobuf.k
        public j s() throws IOException {
            int iD = D();
            if (iD > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iD <= i - i2) {
                    j jVarT = (this.h && this.n) ? j.T(this.g, i2, iD) : j.p(this.g, i2, iD);
                    this.k += iD;
                    return jVarT;
                }
            }
            return iD == 0 ? j.b : j.S(S(iD));
        }

        @Override // com.google.protobuf.k
        public double t() throws IOException {
            return Double.longBitsToDouble(U());
        }

        @Override // com.google.protobuf.k
        public int u() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public int v() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.k
        public long w() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public float x() throws IOException {
            return Float.intBitsToFloat(T());
        }

        @Override // com.google.protobuf.k
        public void y(int i, k1.a aVar, z zVar) throws IOException {
            b();
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(e3.c(i, 4));
            this.a--;
        }

        @Override // com.google.protobuf.k
        public int z() throws IOException {
            return D();
        }

        private b(byte[] bArr, int i, int i2, boolean z) {
            super();
            this.o = Integer.MAX_VALUE;
            this.g = bArr;
            this.i = i2 + i;
            this.k = i;
            this.l = i;
            this.h = z;
        }
    }

    private static final class c extends k {
        private final Iterable<ByteBuffer> g;
        private final Iterator<ByteBuffer> h;
        private ByteBuffer i;
        private final boolean j;
        private boolean k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private long r;
        private long s;
        private long t;
        private long u;

        private long R() {
            return this.u - this.r;
        }

        private void S() throws n0 {
            if (!this.h.hasNext()) {
                throw n0.m();
            }
            e0();
        }

        private void U(byte[] bArr, int i, int i2) throws IOException {
            if (i2 < 0 || i2 > a0()) {
                if (i2 > 0) {
                    throw n0.m();
                }
                if (i2 != 0) {
                    throw n0.g();
                }
                return;
            }
            int i3 = i2;
            while (i3 > 0) {
                if (R() == 0) {
                    S();
                }
                int iMin = Math.min(i3, (int) R());
                long j = iMin;
                c3.p(this.r, bArr, (i2 - i3) + i, j);
                i3 -= iMin;
                this.r += j;
            }
        }

        private void Z() {
            int i = this.l + this.m;
            this.l = i;
            int i2 = i - this.q;
            int i3 = this.n;
            if (i2 <= i3) {
                this.m = 0;
                return;
            }
            int i4 = i2 - i3;
            this.m = i4;
            this.l = i - i4;
        }

        private int a0() {
            return (int) ((((long) (this.l - this.p)) - this.r) + this.s);
        }

        private void c0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (T() >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private ByteBuffer d0(int i, int i2) throws IOException {
            int iPosition = this.i.position();
            int iLimit = this.i.limit();
            ByteBuffer byteBuffer = this.i;
            try {
                try {
                    byteBuffer.position(i);
                    byteBuffer.limit(i2);
                    ByteBuffer byteBufferSlice = this.i.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw n0.m();
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        private void e0() {
            ByteBuffer next = this.h.next();
            this.i = next;
            this.p += (int) (this.r - this.s);
            long jPosition = next.position();
            this.r = jPosition;
            this.s = jPosition;
            this.u = this.i.limit();
            long jK = c3.k(this.i);
            this.t = jK;
            this.r += jK;
            this.s += jK;
            this.u += jK;
        }

        @Override // com.google.protobuf.k
        public long A() throws IOException {
            return X();
        }

        @Override // com.google.protobuf.k
        public <T extends k1> T B(y1<T> y1Var, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            T tJ = y1Var.j(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
            return tJ;
        }

        @Override // com.google.protobuf.k
        public void C(k1.a aVar, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
        }

        @Override // com.google.protobuf.k
        public int D() throws IOException {
            int i;
            long j = this.r;
            if (this.u != j) {
                long j2 = j + 1;
                byte bW = c3.w(j);
                if (bW >= 0) {
                    this.r++;
                    return bW;
                }
                if (this.u - this.r >= 10) {
                    long j3 = 2 + j;
                    int iW = (c3.w(j2) << 7) ^ bW;
                    if (iW < 0) {
                        i = iW ^ (-128);
                    } else {
                        long j4 = 3 + j;
                        int iW2 = (c3.w(j3) << 14) ^ iW;
                        if (iW2 >= 0) {
                            i = iW2 ^ 16256;
                        } else {
                            long j5 = 4 + j;
                            int iW3 = iW2 ^ (c3.w(j4) << 21);
                            if (iW3 < 0) {
                                i = (-2080896) ^ iW3;
                            } else {
                                j4 = 5 + j;
                                byte bW2 = c3.w(j5);
                                int i2 = (iW3 ^ (bW2 << 28)) ^ 266354560;
                                if (bW2 < 0) {
                                    j5 = 6 + j;
                                    if (c3.w(j4) < 0) {
                                        j4 = 7 + j;
                                        if (c3.w(j5) < 0) {
                                            j5 = 8 + j;
                                            if (c3.w(j4) < 0) {
                                                j4 = 9 + j;
                                                if (c3.w(j5) < 0) {
                                                    long j6 = j + 10;
                                                    if (c3.w(j4) >= 0) {
                                                        i = i2;
                                                        j3 = j6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                            j3 = j5;
                        }
                        j3 = j4;
                    }
                    this.r = j3;
                    return i;
                }
            }
            return (int) Y();
        }

        @Override // com.google.protobuf.k
        public int F() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public long G() throws IOException {
            return W();
        }

        @Override // com.google.protobuf.k
        public int H() throws IOException {
            return k.c(D());
        }

        @Override // com.google.protobuf.k
        public long I() throws IOException {
            return k.d(X());
        }

        @Override // com.google.protobuf.k
        public String J() throws IOException {
            int iD = D();
            if (iD > 0) {
                long j = iD;
                long j2 = this.u;
                long j3 = this.r;
                if (j <= j2 - j3) {
                    byte[] bArr = new byte[iD];
                    c3.p(j3, bArr, 0L, j);
                    String str = new String(bArr, m0.b);
                    this.r += j;
                    return str;
                }
            }
            if (iD > 0 && iD <= a0()) {
                byte[] bArr2 = new byte[iD];
                U(bArr2, 0, iD);
                return new String(bArr2, m0.b);
            }
            if (iD == 0) {
                return "";
            }
            if (iD < 0) {
                throw n0.g();
            }
            throw n0.m();
        }

        @Override // com.google.protobuf.k
        public String K() throws IOException {
            int iD = D();
            if (iD > 0) {
                long j = iD;
                long j2 = this.u;
                long j3 = this.r;
                if (j <= j2 - j3) {
                    String strG = d3.g(this.i, (int) (j3 - this.s), iD);
                    this.r += j;
                    return strG;
                }
            }
            if (iD >= 0 && iD <= a0()) {
                byte[] bArr = new byte[iD];
                U(bArr, 0, iD);
                return d3.h(bArr, 0, iD);
            }
            if (iD == 0) {
                return "";
            }
            if (iD <= 0) {
                throw n0.g();
            }
            throw n0.m();
        }

        @Override // com.google.protobuf.k
        public int L() throws IOException {
            if (g()) {
                this.o = 0;
                return 0;
            }
            int iD = D();
            this.o = iD;
            if (e3.a(iD) != 0) {
                return this.o;
            }
            throw n0.c();
        }

        @Override // com.google.protobuf.k
        public int M() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public long N() throws IOException {
            return X();
        }

        @Override // com.google.protobuf.k
        public boolean P(int i) throws IOException {
            int iB = e3.b(i);
            if (iB == 0) {
                c0();
                return true;
            }
            if (iB == 1) {
                b0(8);
                return true;
            }
            if (iB == 2) {
                b0(D());
                return true;
            }
            if (iB == 3) {
                Q();
                a(e3.c(e3.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw n0.e();
            }
            b0(4);
            return true;
        }

        public byte T() throws IOException {
            if (R() == 0) {
                S();
            }
            long j = this.r;
            this.r = 1 + j;
            return c3.w(j);
        }

        public int V() throws IOException {
            if (R() < 4) {
                return ((T() & 255) << 24) | (T() & 255) | ((T() & 255) << 8) | ((T() & 255) << 16);
            }
            long j = this.r;
            this.r = 4 + j;
            return (c3.w(j) & 255) | ((c3.w(1 + j) & 255) << 8) | ((c3.w(2 + j) & 255) << 16) | ((c3.w(j + 3) & 255) << 24);
        }

        public long W() throws IOException {
            if (R() < 8) {
                return ((((long) T()) & 255) << 56) | (((long) T()) & 255) | ((((long) T()) & 255) << 8) | ((((long) T()) & 255) << 16) | ((((long) T()) & 255) << 24) | ((((long) T()) & 255) << 32) | ((((long) T()) & 255) << 40) | ((((long) T()) & 255) << 48);
            }
            long j = this.r;
            this.r = 8 + j;
            return (((long) c3.w(j)) & 255) | ((((long) c3.w(1 + j)) & 255) << 8) | ((((long) c3.w(2 + j)) & 255) << 16) | ((((long) c3.w(3 + j)) & 255) << 24) | ((((long) c3.w(4 + j)) & 255) << 32) | ((((long) c3.w(5 + j)) & 255) << 40) | ((((long) c3.w(6 + j)) & 255) << 48) | ((((long) c3.w(j + 7)) & 255) << 56);
        }

        public long X() throws IOException {
            long j;
            long j2;
            long j3;
            long j4 = this.r;
            if (this.u != j4) {
                long j5 = j4 + 1;
                byte bW = c3.w(j4);
                if (bW >= 0) {
                    this.r++;
                    return bW;
                }
                if (this.u - this.r >= 10) {
                    long j6 = 2 + j4;
                    int iW = (c3.w(j5) << 7) ^ bW;
                    if (iW < 0) {
                        j = iW ^ (-128);
                    } else {
                        long j7 = 3 + j4;
                        int iW2 = (c3.w(j6) << 14) ^ iW;
                        if (iW2 >= 0) {
                            j = iW2 ^ 16256;
                            j6 = j7;
                        } else {
                            long j8 = 4 + j4;
                            int iW3 = iW2 ^ (c3.w(j7) << 21);
                            if (iW3 < 0) {
                                j = (-2080896) ^ iW3;
                                j6 = j8;
                            } else {
                                long j9 = 5 + j4;
                                long jW = (((long) c3.w(j8)) << 28) ^ ((long) iW3);
                                if (jW >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j10 = 6 + j4;
                                    long jW2 = jW ^ (((long) c3.w(j9)) << 35);
                                    if (jW2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j9 = 7 + j4;
                                        jW = jW2 ^ (((long) c3.w(j10)) << 42);
                                        if (jW >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j10 = 8 + j4;
                                            jW2 = jW ^ (((long) c3.w(j9)) << 49);
                                            if (jW2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                j9 = 9 + j4;
                                                long jW3 = (jW2 ^ (((long) c3.w(j10)) << 56)) ^ 71499008037633920L;
                                                if (jW3 < 0) {
                                                    long j11 = j4 + 10;
                                                    if (c3.w(j9) >= 0) {
                                                        j6 = j11;
                                                        j = jW3;
                                                    }
                                                } else {
                                                    j = jW3;
                                                    j6 = j9;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jW2;
                                    j6 = j10;
                                }
                                j = j3 ^ jW;
                                j6 = j9;
                            }
                        }
                    }
                    this.r = j6;
                    return j;
                }
            }
            return Y();
        }

        long Y() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bT = T();
                j |= ((long) (bT & 127)) << i;
                if ((bT & 128) == 0) {
                    return j;
                }
            }
            throw n0.f();
        }

        @Override // com.google.protobuf.k
        public void a(int i) throws n0 {
            if (this.o != i) {
                throw n0.b();
            }
        }

        public void b0(int i) throws IOException {
            if (i < 0 || i > (((long) (this.l - this.p)) - this.r) + this.s) {
                if (i >= 0) {
                    throw n0.m();
                }
                throw n0.g();
            }
            while (i > 0) {
                if (R() == 0) {
                    S();
                }
                int iMin = Math.min(i, (int) R());
                i -= iMin;
                this.r += (long) iMin;
            }
        }

        @Override // com.google.protobuf.k
        public int e() {
            int i = this.n;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - f();
        }

        @Override // com.google.protobuf.k
        public int f() {
            return (int) ((((long) (this.p - this.q)) + this.r) - this.s);
        }

        @Override // com.google.protobuf.k
        public boolean g() throws IOException {
            return (((long) this.p) + this.r) - this.s == ((long) this.l);
        }

        @Override // com.google.protobuf.k
        public void p(int i) {
            this.n = i;
            Z();
        }

        @Override // com.google.protobuf.k
        public int q(int i) throws n0 {
            if (i < 0) {
                throw n0.g();
            }
            int iF = i + f();
            int i2 = this.n;
            if (iF > i2) {
                throw n0.m();
            }
            this.n = iF;
            Z();
            return i2;
        }

        @Override // com.google.protobuf.k
        public boolean r() throws IOException {
            return X() != 0;
        }

        @Override // com.google.protobuf.k
        public j s() throws IOException {
            int iD = D();
            if (iD > 0) {
                long j = iD;
                long j2 = this.u;
                long j3 = this.r;
                if (j <= j2 - j3) {
                    if (this.j && this.k) {
                        int i = (int) (j3 - this.t);
                        j jVarR = j.R(d0(i, iD + i));
                        this.r += j;
                        return jVarR;
                    }
                    byte[] bArr = new byte[iD];
                    c3.p(j3, bArr, 0L, j);
                    this.r += j;
                    return j.S(bArr);
                }
            }
            if (iD <= 0 || iD > a0()) {
                if (iD == 0) {
                    return j.b;
                }
                if (iD < 0) {
                    throw n0.g();
                }
                throw n0.m();
            }
            if (!this.j || !this.k) {
                byte[] bArr2 = new byte[iD];
                U(bArr2, 0, iD);
                return j.S(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iD > 0) {
                if (R() == 0) {
                    S();
                }
                int iMin = Math.min(iD, (int) R());
                int i2 = (int) (this.r - this.t);
                arrayList.add(j.R(d0(i2, i2 + iMin)));
                iD -= iMin;
                this.r += (long) iMin;
            }
            return j.j(arrayList);
        }

        @Override // com.google.protobuf.k
        public double t() throws IOException {
            return Double.longBitsToDouble(W());
        }

        @Override // com.google.protobuf.k
        public int u() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public int v() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public long w() throws IOException {
            return W();
        }

        @Override // com.google.protobuf.k
        public float x() throws IOException {
            return Float.intBitsToFloat(V());
        }

        @Override // com.google.protobuf.k
        public void y(int i, k1.a aVar, z zVar) throws IOException {
            b();
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(e3.c(i, 4));
            this.a--;
        }

        @Override // com.google.protobuf.k
        public int z() throws IOException {
            return D();
        }

        private c(Iterable<ByteBuffer> iterable, int i, boolean z) {
            super();
            this.n = Integer.MAX_VALUE;
            this.l = i;
            this.g = iterable;
            this.h = iterable.iterator();
            this.j = z;
            this.p = 0;
            this.q = 0;
            if (i != 0) {
                e0();
                return;
            }
            this.i = m0.e;
            this.r = 0L;
            this.s = 0L;
            this.u = 0L;
            this.t = 0L;
        }
    }

    private static final class d extends k {
        private final InputStream g;
        private final byte[] h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;

        private static int R(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (n0 e) {
                e.j();
                throw e;
            }
        }

        private static int S(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
            try {
                return inputStream.read(bArr, i, i2);
            } catch (n0 e) {
                e.j();
                throw e;
            }
        }

        private j T(int i) throws IOException {
            byte[] bArrW = W(i);
            if (bArrW != null) {
                return j.o(bArrW);
            }
            int i2 = this.k;
            int i3 = this.i;
            int length = i3 - i2;
            this.m += i3;
            this.k = 0;
            this.i = 0;
            List<byte[]> listX = X(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, i2, bArr, 0, length);
            for (byte[] bArr2 : listX) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return j.S(bArr);
        }

        private byte[] V(int i, boolean z) throws IOException {
            byte[] bArrW = W(i);
            if (bArrW != null) {
                return z ? (byte[]) bArrW.clone() : bArrW;
            }
            int i2 = this.k;
            int i3 = this.i;
            int length = i3 - i2;
            this.m += i3;
            this.k = 0;
            this.i = 0;
            List<byte[]> listX = X(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, i2, bArr, 0, length);
            for (byte[] bArr2 : listX) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] W(int i) throws IOException {
            if (i == 0) {
                return m0.d;
            }
            if (i < 0) {
                throw n0.g();
            }
            int i2 = this.m;
            int i3 = this.k;
            int i4 = i2 + i3 + i;
            if (i4 - this.c > 0) {
                throw n0.l();
            }
            int i5 = this.n;
            if (i4 > i5) {
                f0((i5 - i2) - i3);
                throw n0.m();
            }
            int i6 = this.i - i3;
            int i7 = i - i6;
            if (i7 >= 4096 && i7 > R(this.g)) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, this.k, bArr, 0, i6);
            this.m += this.i;
            this.k = 0;
            this.i = 0;
            while (i6 < i) {
                int iS = S(this.g, bArr, i6, i - i6);
                if (iS == -1) {
                    throw n0.m();
                }
                this.m += iS;
                i6 += iS;
            }
            return bArr;
        }

        private List<byte[]> X(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.g.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw n0.m();
                    }
                    this.m += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void c0() {
            int i = this.i + this.j;
            this.i = i;
            int i2 = this.m + i;
            int i3 = this.n;
            if (i2 <= i3) {
                this.j = 0;
                return;
            }
            int i4 = i2 - i3;
            this.j = i4;
            this.i = i - i4;
        }

        private void d0(int i) throws IOException {
            if (k0(i)) {
                return;
            }
            if (i <= (this.c - this.m) - this.k) {
                throw n0.m();
            }
            throw n0.l();
        }

        private static long e0(InputStream inputStream, long j) throws IOException {
            try {
                return inputStream.skip(j);
            } catch (n0 e) {
                e.j();
                throw e;
            }
        }

        private void g0(int i) throws IOException {
            if (i < 0) {
                throw n0.g();
            }
            int i2 = this.m;
            int i3 = this.k;
            int i4 = i2 + i3 + i;
            int i5 = this.n;
            if (i4 > i5) {
                f0((i5 - i2) - i3);
                throw n0.m();
            }
            this.m = i2 + i3;
            int i6 = this.i - i3;
            this.i = 0;
            this.k = 0;
            while (i6 < i) {
                try {
                    long j = i - i6;
                    long jE0 = e0(this.g, j);
                    if (jE0 < 0 || jE0 > j) {
                        throw new IllegalStateException(this.g.getClass() + "#skip returned invalid result: " + jE0 + "\nThe InputStream implementation is buggy.");
                    }
                    if (jE0 == 0) {
                        break;
                    } else {
                        i6 += (int) jE0;
                    }
                } catch (Throwable th) {
                    this.m += i6;
                    c0();
                    throw th;
                }
            }
            this.m += i6;
            c0();
            if (i6 >= i) {
                return;
            }
            int i7 = this.i;
            int i8 = i7 - this.k;
            this.k = i7;
            d0(1);
            while (true) {
                int i9 = i - i8;
                int i10 = this.i;
                if (i9 <= i10) {
                    this.k = i9;
                    return;
                } else {
                    i8 += i10;
                    this.k = i10;
                    d0(1);
                }
            }
        }

        private void h0() throws IOException {
            if (this.i - this.k >= 10) {
                i0();
            } else {
                j0();
            }
        }

        private void i0() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.h;
                int i2 = this.k;
                this.k = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private void j0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (U() >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private boolean k0(int i) throws IOException {
            int i2 = this.k;
            int i3 = i2 + i;
            int i4 = this.i;
            if (i3 <= i4) {
                throw new IllegalStateException("refillBuffer() called when " + i + " bytes were already available in buffer");
            }
            int i5 = this.c;
            int i6 = this.m;
            if (i > (i5 - i6) - i2 || i6 + i2 + i > this.n) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.h;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.m += i2;
                this.i -= i2;
                this.k = 0;
            }
            InputStream inputStream = this.g;
            byte[] bArr2 = this.h;
            int i7 = this.i;
            int iS = S(inputStream, bArr2, i7, Math.min(bArr2.length - i7, (this.c - this.m) - i7));
            if (iS == 0 || iS < -1 || iS > this.h.length) {
                throw new IllegalStateException(this.g.getClass() + "#read(byte[]) returned invalid result: " + iS + "\nThe InputStream implementation is buggy.");
            }
            if (iS <= 0) {
                return false;
            }
            this.i += iS;
            c0();
            if (this.i >= i) {
                return true;
            }
            return k0(i);
        }

        @Override // com.google.protobuf.k
        public long A() throws IOException {
            return a0();
        }

        @Override // com.google.protobuf.k
        public <T extends k1> T B(y1<T> y1Var, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            T tJ = y1Var.j(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
            return tJ;
        }

        @Override // com.google.protobuf.k
        public void C(k1.a aVar, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
        }

        @Override // com.google.protobuf.k
        public int D() throws IOException {
            int i;
            int i2 = this.k;
            int i3 = this.i;
            if (i3 != i2) {
                byte[] bArr = this.h;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.k = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.k = i5;
                    return i;
                }
            }
            return (int) b0();
        }

        @Override // com.google.protobuf.k
        public int F() throws IOException {
            return Y();
        }

        @Override // com.google.protobuf.k
        public long G() throws IOException {
            return Z();
        }

        @Override // com.google.protobuf.k
        public int H() throws IOException {
            return k.c(D());
        }

        @Override // com.google.protobuf.k
        public long I() throws IOException {
            return k.d(a0());
        }

        @Override // com.google.protobuf.k
        public String J() throws IOException {
            int iD = D();
            if (iD > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iD <= i - i2) {
                    String str = new String(this.h, i2, iD, m0.b);
                    this.k += iD;
                    return str;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD < 0) {
                throw n0.g();
            }
            if (iD > this.i) {
                return new String(V(iD, false), m0.b);
            }
            d0(iD);
            String str2 = new String(this.h, this.k, iD, m0.b);
            this.k += iD;
            return str2;
        }

        @Override // com.google.protobuf.k
        public String K() throws IOException {
            byte[] bArrV;
            int iD = D();
            int i = this.k;
            int i2 = this.i;
            if (iD <= i2 - i && iD > 0) {
                bArrV = this.h;
                this.k = i + iD;
            } else {
                if (iD == 0) {
                    return "";
                }
                if (iD < 0) {
                    throw n0.g();
                }
                i = 0;
                if (iD <= i2) {
                    d0(iD);
                    bArrV = this.h;
                    this.k = iD;
                } else {
                    bArrV = V(iD, false);
                }
            }
            return d3.h(bArrV, i, iD);
        }

        @Override // com.google.protobuf.k
        public int L() throws IOException {
            if (g()) {
                this.l = 0;
                return 0;
            }
            int iD = D();
            this.l = iD;
            if (e3.a(iD) != 0) {
                return this.l;
            }
            throw n0.c();
        }

        @Override // com.google.protobuf.k
        public int M() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public long N() throws IOException {
            return a0();
        }

        @Override // com.google.protobuf.k
        public boolean P(int i) throws IOException {
            int iB = e3.b(i);
            if (iB == 0) {
                h0();
                return true;
            }
            if (iB == 1) {
                f0(8);
                return true;
            }
            if (iB == 2) {
                f0(D());
                return true;
            }
            if (iB == 3) {
                Q();
                a(e3.c(e3.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw n0.e();
            }
            f0(4);
            return true;
        }

        public byte U() throws IOException {
            if (this.k == this.i) {
                d0(1);
            }
            byte[] bArr = this.h;
            int i = this.k;
            this.k = i + 1;
            return bArr[i];
        }

        public int Y() throws IOException {
            int i = this.k;
            if (this.i - i < 4) {
                d0(4);
                i = this.k;
            }
            byte[] bArr = this.h;
            this.k = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public long Z() throws IOException {
            int i = this.k;
            if (this.i - i < 8) {
                d0(8);
                i = this.k;
            }
            byte[] bArr = this.h;
            this.k = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        @Override // com.google.protobuf.k
        public void a(int i) throws n0 {
            if (this.l != i) {
                throw n0.b();
            }
        }

        public long a0() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.k;
            int i2 = this.i;
            if (i2 != i) {
                byte[] bArr = this.h;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.k = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i10]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i11 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i11;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.k = i4;
                    return j;
                }
            }
            return b0();
        }

        long b0() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bU = U();
                j |= ((long) (bU & 127)) << i;
                if ((bU & 128) == 0) {
                    return j;
                }
            }
            throw n0.f();
        }

        @Override // com.google.protobuf.k
        public int e() {
            int i = this.n;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - (this.m + this.k);
        }

        @Override // com.google.protobuf.k
        public int f() {
            return this.m + this.k;
        }

        public void f0(int i) throws IOException {
            int i2 = this.i;
            int i3 = this.k;
            if (i > i2 - i3 || i < 0) {
                g0(i);
            } else {
                this.k = i3 + i;
            }
        }

        @Override // com.google.protobuf.k
        public boolean g() throws IOException {
            return this.k == this.i && !k0(1);
        }

        @Override // com.google.protobuf.k
        public void p(int i) {
            this.n = i;
            c0();
        }

        @Override // com.google.protobuf.k
        public int q(int i) throws n0 {
            if (i < 0) {
                throw n0.g();
            }
            int i2 = i + this.m + this.k;
            int i3 = this.n;
            if (i2 > i3) {
                throw n0.m();
            }
            this.n = i2;
            c0();
            return i3;
        }

        @Override // com.google.protobuf.k
        public boolean r() throws IOException {
            return a0() != 0;
        }

        @Override // com.google.protobuf.k
        public j s() throws IOException {
            int iD = D();
            int i = this.i;
            int i2 = this.k;
            if (iD <= i - i2 && iD > 0) {
                j jVarP = j.p(this.h, i2, iD);
                this.k += iD;
                return jVarP;
            }
            if (iD == 0) {
                return j.b;
            }
            if (iD >= 0) {
                return T(iD);
            }
            throw n0.g();
        }

        @Override // com.google.protobuf.k
        public double t() throws IOException {
            return Double.longBitsToDouble(Z());
        }

        @Override // com.google.protobuf.k
        public int u() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public int v() throws IOException {
            return Y();
        }

        @Override // com.google.protobuf.k
        public long w() throws IOException {
            return Z();
        }

        @Override // com.google.protobuf.k
        public float x() throws IOException {
            return Float.intBitsToFloat(Y());
        }

        @Override // com.google.protobuf.k
        public void y(int i, k1.a aVar, z zVar) throws IOException {
            b();
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(e3.c(i, 4));
            this.a--;
        }

        @Override // com.google.protobuf.k
        public int z() throws IOException {
            return D();
        }

        private d(InputStream inputStream, int i) {
            super();
            this.n = Integer.MAX_VALUE;
            m0.b(inputStream, "input");
            this.g = inputStream;
            this.h = new byte[i];
            this.i = 0;
            this.k = 0;
            this.m = 0;
        }
    }

    private static final class e extends k {
        private final ByteBuffer g;
        private final boolean h;
        private final long i;
        private long j;
        private long k;
        private long l;
        private int m;
        private int n;
        private boolean o;
        private int p;

        private int R(long j) {
            return (int) (j - this.i);
        }

        static boolean S() {
            return c3.K();
        }

        private void Y() {
            long j = this.j + ((long) this.m);
            this.j = j;
            int i = (int) (j - this.l);
            int i2 = this.p;
            if (i <= i2) {
                this.m = 0;
                return;
            }
            int i3 = i - i2;
            this.m = i3;
            this.j = j - ((long) i3);
        }

        private int Z() {
            return (int) (this.j - this.k);
        }

        private void b0() throws IOException {
            if (Z() >= 10) {
                c0();
            } else {
                d0();
            }
        }

        private void c0() throws IOException {
            for (int i = 0; i < 10; i++) {
                long j = this.k;
                this.k = 1 + j;
                if (c3.w(j) >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private void d0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (T() >= 0) {
                    return;
                }
            }
            throw n0.f();
        }

        private ByteBuffer e0(long j, long j2) throws IOException {
            int iPosition = this.g.position();
            int iLimit = this.g.limit();
            ByteBuffer byteBuffer = this.g;
            try {
                try {
                    byteBuffer.position(R(j));
                    byteBuffer.limit(R(j2));
                    ByteBuffer byteBufferSlice = this.g.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException e) {
                    n0 n0VarM = n0.m();
                    n0VarM.initCause(e);
                    throw n0VarM;
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        @Override // com.google.protobuf.k
        public long A() throws IOException {
            return W();
        }

        @Override // com.google.protobuf.k
        public <T extends k1> T B(y1<T> y1Var, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            T tJ = y1Var.j(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
            return tJ;
        }

        @Override // com.google.protobuf.k
        public void C(k1.a aVar, z zVar) throws IOException {
            int iD = D();
            b();
            int iQ = q(iD);
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(0);
            this.a--;
            if (e() != 0) {
                throw n0.m();
            }
            p(iQ);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.c3.w(r3) < 0) goto L34;
         */
        @Override // com.google.protobuf.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int D() throws IOException {
            int i;
            long j = this.k;
            if (this.j != j) {
                long j2 = 1 + j;
                byte bW = c3.w(j);
                if (bW >= 0) {
                    this.k = j2;
                    return bW;
                }
                if (this.j - j2 >= 9) {
                    long j3 = 2 + j;
                    int iW = (c3.w(j2) << 7) ^ bW;
                    if (iW < 0) {
                        i = iW ^ (-128);
                    } else {
                        long j4 = 3 + j;
                        int iW2 = iW ^ (c3.w(j3) << 14);
                        if (iW2 >= 0) {
                            i = iW2 ^ 16256;
                        } else {
                            j3 = 4 + j;
                            int iW3 = iW2 ^ (c3.w(j4) << 21);
                            if (iW3 < 0) {
                                i = (-2080896) ^ iW3;
                            } else {
                                j4 = 5 + j;
                                byte bW2 = c3.w(j3);
                                int i2 = (iW3 ^ (bW2 << 28)) ^ 266354560;
                                if (bW2 < 0) {
                                    j3 = 6 + j;
                                    if (c3.w(j4) < 0) {
                                        j4 = 7 + j;
                                        if (c3.w(j3) < 0) {
                                            j3 = 8 + j;
                                            if (c3.w(j4) < 0) {
                                                j4 = j + 9;
                                                if (c3.w(j3) < 0) {
                                                    j3 = 10 + j;
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                        }
                        j3 = j4;
                    }
                    this.k = j3;
                    return i;
                }
            }
            return (int) X();
        }

        @Override // com.google.protobuf.k
        public int F() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public long G() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public int H() throws IOException {
            return k.c(D());
        }

        @Override // com.google.protobuf.k
        public long I() throws IOException {
            return k.d(W());
        }

        @Override // com.google.protobuf.k
        public String J() throws IOException {
            int iD = D();
            if (iD <= 0 || iD > Z()) {
                if (iD == 0) {
                    return "";
                }
                if (iD < 0) {
                    throw n0.g();
                }
                throw n0.m();
            }
            byte[] bArr = new byte[iD];
            long j = iD;
            c3.p(this.k, bArr, 0L, j);
            String str = new String(bArr, m0.b);
            this.k += j;
            return str;
        }

        @Override // com.google.protobuf.k
        public String K() throws IOException {
            int iD = D();
            if (iD > 0 && iD <= Z()) {
                String strG = d3.g(this.g, R(this.k), iD);
                this.k += (long) iD;
                return strG;
            }
            if (iD == 0) {
                return "";
            }
            if (iD <= 0) {
                throw n0.g();
            }
            throw n0.m();
        }

        @Override // com.google.protobuf.k
        public int L() throws IOException {
            if (g()) {
                this.n = 0;
                return 0;
            }
            int iD = D();
            this.n = iD;
            if (e3.a(iD) != 0) {
                return this.n;
            }
            throw n0.c();
        }

        @Override // com.google.protobuf.k
        public int M() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public long N() throws IOException {
            return W();
        }

        @Override // com.google.protobuf.k
        public boolean P(int i) throws IOException {
            int iB = e3.b(i);
            if (iB == 0) {
                b0();
                return true;
            }
            if (iB == 1) {
                a0(8);
                return true;
            }
            if (iB == 2) {
                a0(D());
                return true;
            }
            if (iB == 3) {
                Q();
                a(e3.c(e3.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw n0.e();
            }
            a0(4);
            return true;
        }

        public byte T() throws IOException {
            long j = this.k;
            if (j == this.j) {
                throw n0.m();
            }
            this.k = 1 + j;
            return c3.w(j);
        }

        public int U() throws IOException {
            long j = this.k;
            if (this.j - j < 4) {
                throw n0.m();
            }
            this.k = 4 + j;
            return (c3.w(j) & 255) | ((c3.w(1 + j) & 255) << 8) | ((c3.w(2 + j) & 255) << 16) | ((c3.w(j + 3) & 255) << 24);
        }

        public long V() throws IOException {
            long j = this.k;
            if (this.j - j < 8) {
                throw n0.m();
            }
            this.k = 8 + j;
            return ((((long) c3.w(j + 7)) & 255) << 56) | (((long) c3.w(j)) & 255) | ((((long) c3.w(1 + j)) & 255) << 8) | ((((long) c3.w(2 + j)) & 255) << 16) | ((((long) c3.w(3 + j)) & 255) << 24) | ((((long) c3.w(4 + j)) & 255) << 32) | ((((long) c3.w(5 + j)) & 255) << 40) | ((((long) c3.w(6 + j)) & 255) << 48);
        }

        public long W() throws IOException {
            long j;
            long j2;
            long j3;
            int i;
            long j4 = this.k;
            if (this.j != j4) {
                long j5 = 1 + j4;
                byte bW = c3.w(j4);
                if (bW >= 0) {
                    this.k = j5;
                    return bW;
                }
                if (this.j - j5 >= 9) {
                    long j6 = 2 + j4;
                    int iW = (c3.w(j5) << 7) ^ bW;
                    if (iW >= 0) {
                        long j7 = 3 + j4;
                        int iW2 = iW ^ (c3.w(j6) << 14);
                        if (iW2 >= 0) {
                            j = iW2 ^ 16256;
                            j6 = j7;
                        } else {
                            j6 = 4 + j4;
                            int iW3 = iW2 ^ (c3.w(j7) << 21);
                            if (iW3 < 0) {
                                i = (-2080896) ^ iW3;
                            } else {
                                long j8 = 5 + j4;
                                long jW = ((long) iW3) ^ (((long) c3.w(j6)) << 28);
                                if (jW >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j9 = 6 + j4;
                                    long jW2 = jW ^ (((long) c3.w(j8)) << 35);
                                    if (jW2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j8 = 7 + j4;
                                        jW = jW2 ^ (((long) c3.w(j9)) << 42);
                                        if (jW >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j9 = 8 + j4;
                                            jW2 = jW ^ (((long) c3.w(j8)) << 49);
                                            if (jW2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                long j10 = j4 + 9;
                                                long jW3 = (jW2 ^ (((long) c3.w(j9)) << 56)) ^ 71499008037633920L;
                                                if (jW3 < 0) {
                                                    long j11 = j4 + 10;
                                                    if (c3.w(j10) >= 0) {
                                                        j6 = j11;
                                                        j = jW3;
                                                    }
                                                } else {
                                                    j = jW3;
                                                    j6 = j10;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jW2;
                                    j6 = j9;
                                }
                                j = j3 ^ jW;
                                j6 = j8;
                            }
                        }
                        this.k = j6;
                        return j;
                    }
                    i = iW ^ (-128);
                    j = i;
                    this.k = j6;
                    return j;
                }
            }
            return X();
        }

        long X() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bT = T();
                j |= ((long) (bT & 127)) << i;
                if ((bT & 128) == 0) {
                    return j;
                }
            }
            throw n0.f();
        }

        @Override // com.google.protobuf.k
        public void a(int i) throws n0 {
            if (this.n != i) {
                throw n0.b();
            }
        }

        public void a0(int i) throws IOException {
            if (i >= 0 && i <= Z()) {
                this.k += (long) i;
            } else {
                if (i >= 0) {
                    throw n0.m();
                }
                throw n0.g();
            }
        }

        @Override // com.google.protobuf.k
        public int e() {
            int i = this.p;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - f();
        }

        @Override // com.google.protobuf.k
        public int f() {
            return (int) (this.k - this.l);
        }

        @Override // com.google.protobuf.k
        public boolean g() throws IOException {
            return this.k == this.j;
        }

        @Override // com.google.protobuf.k
        public void p(int i) {
            this.p = i;
            Y();
        }

        @Override // com.google.protobuf.k
        public int q(int i) throws n0 {
            if (i < 0) {
                throw n0.g();
            }
            int iF = i + f();
            int i2 = this.p;
            if (iF > i2) {
                throw n0.m();
            }
            this.p = iF;
            Y();
            return i2;
        }

        @Override // com.google.protobuf.k
        public boolean r() throws IOException {
            return W() != 0;
        }

        @Override // com.google.protobuf.k
        public j s() throws IOException {
            int iD = D();
            if (iD <= 0 || iD > Z()) {
                if (iD == 0) {
                    return j.b;
                }
                if (iD < 0) {
                    throw n0.g();
                }
                throw n0.m();
            }
            if (this.h && this.o) {
                long j = this.k;
                long j2 = iD;
                ByteBuffer byteBufferE0 = e0(j, j + j2);
                this.k += j2;
                return j.R(byteBufferE0);
            }
            byte[] bArr = new byte[iD];
            long j3 = iD;
            c3.p(this.k, bArr, 0L, j3);
            this.k += j3;
            return j.S(bArr);
        }

        @Override // com.google.protobuf.k
        public double t() throws IOException {
            return Double.longBitsToDouble(V());
        }

        @Override // com.google.protobuf.k
        public int u() throws IOException {
            return D();
        }

        @Override // com.google.protobuf.k
        public int v() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public long w() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public float x() throws IOException {
            return Float.intBitsToFloat(U());
        }

        @Override // com.google.protobuf.k
        public void y(int i, k1.a aVar, z zVar) throws IOException {
            b();
            this.a++;
            aVar.mergeFrom(this, zVar);
            a(e3.c(i, 4));
            this.a--;
        }

        @Override // com.google.protobuf.k
        public int z() throws IOException {
            return D();
        }

        private e(ByteBuffer byteBuffer, boolean z) {
            super();
            this.p = Integer.MAX_VALUE;
            this.g = byteBuffer;
            long jK = c3.k(byteBuffer);
            this.i = jK;
            this.j = ((long) byteBuffer.limit()) + jK;
            long jPosition = jK + ((long) byteBuffer.position());
            this.k = jPosition;
            this.l = jPosition;
            this.h = z;
        }
    }

    public static int E(int i, InputStream inputStream) throws IOException {
        if ((i & Gestures.TYPE_LONG_PRESS) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = inputStream.read();
            if (i4 == -1) {
                throw n0.m();
            }
            i2 |= (i4 & 127) << i3;
            if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw n0.m();
            }
            if ((i5 & Gestures.TYPE_LONG_PRESS) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw n0.f();
    }

    public static int c(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static k h(InputStream inputStream) {
        return i(inputStream, AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH);
    }

    public static k i(InputStream inputStream, int i) {
        if (i > 0) {
            return inputStream == null ? m(m0.d) : new d(inputStream, i);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    static k j(Iterable<ByteBuffer> iterable, boolean z) {
        int i = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : iterable) {
            iRemaining += byteBuffer.remaining();
            i = byteBuffer.hasArray() ? i | 1 : byteBuffer.isDirect() ? i | 2 : i | 4;
        }
        return i == 2 ? new c(iterable, iRemaining, z) : h(new o0(iterable));
    }

    public static k k(ByteBuffer byteBuffer) {
        return l(byteBuffer, false);
    }

    static k l(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return o(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z);
        }
        if (byteBuffer.isDirect() && e.S()) {
            return new e(byteBuffer, z);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return o(bArr, 0, iRemaining, true);
    }

    public static k m(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    public static k n(byte[] bArr, int i, int i2) {
        return o(bArr, i, i2, false);
    }

    static k o(byte[] bArr, int i, int i2, boolean z) {
        b bVar = new b(bArr, i, i2, z);
        try {
            bVar.q(i2);
            return bVar;
        } catch (n0 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract long A() throws IOException;

    public abstract <T extends k1> T B(y1<T> y1Var, z zVar) throws IOException;

    public abstract void C(k1.a aVar, z zVar) throws IOException;

    public abstract int D() throws IOException;

    public abstract int F() throws IOException;

    public abstract long G() throws IOException;

    public abstract int H() throws IOException;

    public abstract long I() throws IOException;

    public abstract String J() throws IOException;

    public abstract String K() throws IOException;

    public abstract int L() throws IOException;

    public abstract int M() throws IOException;

    public abstract long N() throws IOException;

    final boolean O() {
        return this.e;
    }

    public abstract boolean P(int i) throws IOException;

    public void Q() throws IOException {
        boolean zP;
        do {
            int iL = L();
            if (iL == 0) {
                return;
            }
            b();
            this.a++;
            zP = P(iL);
            this.a--;
        } while (zP);
    }

    public abstract void a(int i) throws n0;

    public void b() throws n0 {
        if (this.a >= this.b) {
            throw n0.i();
        }
    }

    public abstract int e();

    public abstract int f();

    public abstract boolean g() throws IOException;

    public abstract void p(int i);

    public abstract int q(int i) throws n0;

    public abstract boolean r() throws IOException;

    public abstract j s() throws IOException;

    public abstract double t() throws IOException;

    public abstract int u() throws IOException;

    public abstract int v() throws IOException;

    public abstract long w() throws IOException;

    public abstract float x() throws IOException;

    public abstract void y(int i, k1.a aVar, z zVar) throws IOException;

    public abstract int z() throws IOException;

    private k() {
        this.b = f;
        this.c = Integer.MAX_VALUE;
        this.e = false;
    }
}
