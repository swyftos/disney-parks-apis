package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f7722f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    i f7726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7727e;

    private static final class b extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f7728g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f7729h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f7730i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f7731j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f7732k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f7733l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f7734m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f7735n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f7736o;

        private void O() {
            int i6 = this.f7730i + this.f7731j;
            this.f7730i = i6;
            int i7 = i6 - this.f7733l;
            int i8 = this.f7736o;
            if (i7 <= i8) {
                this.f7731j = 0;
                return;
            }
            int i9 = i7 - i8;
            this.f7731j = i9;
            this.f7730i = i6 - i9;
        }

        private void Q() throws IOException {
            if (this.f7730i - this.f7732k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws IOException {
            for (int i6 = 0; i6 < 10; i6++) {
                byte[] bArr = this.f7728g;
                int i7 = this.f7732k;
                this.f7732k = i7 + 1;
                if (bArr[i7] >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        private void S() throws IOException {
            for (int i6 = 0; i6 < 10; i6++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public String A() throws IOException {
            int iL = L();
            if (iL > 0) {
                int i6 = this.f7730i;
                int i7 = this.f7732k;
                if (iL <= i6 - i7) {
                    String str = new String(this.f7728g, i7, iL, z.f7906b);
                    this.f7732k += iL;
                    return str;
                }
            }
            if (iL == 0) {
                return "";
            }
            if (iL < 0) {
                throw a0.g();
            }
            throw a0.m();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public String B() throws IOException {
            int iL = L();
            if (iL > 0) {
                int i6 = this.f7730i;
                int i7 = this.f7732k;
                if (iL <= i6 - i7) {
                    String strA = r1.a(this.f7728g, i7, iL);
                    this.f7732k += iL;
                    return strA;
                }
            }
            if (iL == 0) {
                return "";
            }
            if (iL <= 0) {
                throw a0.g();
            }
            throw a0.m();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int C() throws IOException {
            if (f()) {
                this.f7734m = 0;
                return 0;
            }
            int iL = L();
            this.f7734m = iL;
            if (s1.a(iL) != 0) {
                return this.f7734m;
            }
            throw a0.c();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int D() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long E() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public boolean F(int i6) throws IOException {
            int iB = s1.b(i6);
            if (iB == 0) {
                Q();
                return true;
            }
            if (iB == 1) {
                P(8);
                return true;
            }
            if (iB == 2) {
                P(L());
                return true;
            }
            if (iB == 3) {
                G();
                a(s1.c(s1.a(i6), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw a0.e();
            }
            P(4);
            return true;
        }

        public byte H() throws IOException {
            int i6 = this.f7732k;
            if (i6 == this.f7730i) {
                throw a0.m();
            }
            byte[] bArr = this.f7728g;
            this.f7732k = i6 + 1;
            return bArr[i6];
        }

        public byte[] I(int i6) throws IOException {
            if (i6 > 0) {
                int i7 = this.f7730i;
                int i8 = this.f7732k;
                if (i6 <= i7 - i8) {
                    int i9 = i6 + i8;
                    this.f7732k = i9;
                    return Arrays.copyOfRange(this.f7728g, i8, i9);
                }
            }
            if (i6 > 0) {
                throw a0.m();
            }
            if (i6 == 0) {
                return z.f7908d;
            }
            throw a0.g();
        }

        public int J() throws IOException {
            int i6 = this.f7732k;
            if (this.f7730i - i6 < 4) {
                throw a0.m();
            }
            byte[] bArr = this.f7728g;
            this.f7732k = i6 + 4;
            return (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24);
        }

        public long K() throws IOException {
            int i6 = this.f7732k;
            if (this.f7730i - i6 < 8) {
                throw a0.m();
            }
            byte[] bArr = this.f7728g;
            this.f7732k = i6 + 8;
            return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
        }

        public int L() throws IOException {
            int i6;
            int i7 = this.f7732k;
            int i8 = this.f7730i;
            if (i8 != i7) {
                byte[] bArr = this.f7728g;
                int i9 = i7 + 1;
                byte b7 = bArr[i7];
                if (b7 >= 0) {
                    this.f7732k = i9;
                    return b7;
                }
                if (i8 - i9 >= 9) {
                    int i10 = i7 + 2;
                    int i11 = (bArr[i9] << 7) ^ b7;
                    if (i11 < 0) {
                        i6 = i11 ^ (-128);
                    } else {
                        int i12 = i7 + 3;
                        int i13 = (bArr[i10] << 14) ^ i11;
                        if (i13 >= 0) {
                            i6 = i13 ^ 16256;
                        } else {
                            int i14 = i7 + 4;
                            int i15 = i13 ^ (bArr[i12] << 21);
                            if (i15 < 0) {
                                i6 = (-2080896) ^ i15;
                            } else {
                                i12 = i7 + 5;
                                byte b8 = bArr[i14];
                                int i16 = (i15 ^ (b8 << 28)) ^ 266354560;
                                if (b8 < 0) {
                                    i14 = i7 + 6;
                                    if (bArr[i12] < 0) {
                                        i12 = i7 + 7;
                                        if (bArr[i14] < 0) {
                                            i14 = i7 + 8;
                                            if (bArr[i12] < 0) {
                                                i12 = i7 + 9;
                                                if (bArr[i14] < 0) {
                                                    int i17 = i7 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i10 = i17;
                                                        i6 = i16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i6 = i16;
                                }
                                i6 = i16;
                            }
                            i10 = i14;
                        }
                        i10 = i12;
                    }
                    this.f7732k = i10;
                    return i6;
                }
            }
            return (int) N();
        }

        public long M() throws IOException {
            long j6;
            long j7;
            long j8;
            int i6 = this.f7732k;
            int i7 = this.f7730i;
            if (i7 != i6) {
                byte[] bArr = this.f7728g;
                int i8 = i6 + 1;
                byte b7 = bArr[i6];
                if (b7 >= 0) {
                    this.f7732k = i8;
                    return b7;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b7;
                    if (i10 < 0) {
                        j6 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            j6 = i12 ^ 16256;
                            i9 = i11;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                long j9 = (-2080896) ^ i14;
                                i9 = i13;
                                j6 = j9;
                            } else {
                                long j10 = i14;
                                i9 = i6 + 5;
                                long j11 = j10 ^ (((long) bArr[i13]) << 28);
                                if (j11 >= 0) {
                                    j8 = 266354560;
                                } else {
                                    int i15 = i6 + 6;
                                    long j12 = j11 ^ (((long) bArr[i9]) << 35);
                                    if (j12 < 0) {
                                        j7 = -34093383808L;
                                    } else {
                                        i9 = i6 + 7;
                                        j11 = j12 ^ (((long) bArr[i15]) << 42);
                                        if (j11 >= 0) {
                                            j8 = 4363953127296L;
                                        } else {
                                            i15 = i6 + 8;
                                            j12 = j11 ^ (((long) bArr[i9]) << 49);
                                            if (j12 < 0) {
                                                j7 = -558586000294016L;
                                            } else {
                                                i9 = i6 + 9;
                                                long j13 = (j12 ^ (((long) bArr[i15]) << 56)) ^ 71499008037633920L;
                                                if (j13 < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i9 = i16;
                                                    }
                                                }
                                                j6 = j13;
                                            }
                                        }
                                    }
                                    j6 = j12 ^ j7;
                                    i9 = i15;
                                }
                                j6 = j11 ^ j8;
                            }
                        }
                    }
                    this.f7732k = i9;
                    return j6;
                }
            }
            return N();
        }

        long N() throws IOException {
            long j6 = 0;
            for (int i6 = 0; i6 < 64; i6 += 7) {
                byte bH = H();
                j6 |= ((long) (bH & 127)) << i6;
                if ((bH & 128) == 0) {
                    return j6;
                }
            }
            throw a0.f();
        }

        public void P(int i6) throws IOException {
            if (i6 >= 0) {
                int i7 = this.f7730i;
                int i8 = this.f7732k;
                if (i6 <= i7 - i8) {
                    this.f7732k = i8 + i6;
                    return;
                }
            }
            if (i6 >= 0) {
                throw a0.m();
            }
            throw a0.g();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public void a(int i6) throws a0 {
            if (this.f7734m != i6) {
                throw a0.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int e() {
            return this.f7732k - this.f7733l;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public boolean f() throws IOException {
            return this.f7732k == this.f7730i;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public void l(int i6) {
            this.f7736o = i6;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int m(int i6) throws a0 {
            if (i6 < 0) {
                throw a0.g();
            }
            int iE = i6 + e();
            if (iE < 0) {
                throw a0.h();
            }
            int i7 = this.f7736o;
            if (iE > i7) {
                throw a0.m();
            }
            this.f7736o = iE;
            O();
            return i7;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public boolean n() throws IOException {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public g o() throws IOException {
            int iL = L();
            if (iL > 0) {
                int i6 = this.f7730i;
                int i7 = this.f7732k;
                if (iL <= i6 - i7) {
                    g gVarX = (this.f7729h && this.f7735n) ? g.x(this.f7728g, i7, iL) : g.g(this.f7728g, i7, iL);
                    this.f7732k += iL;
                    return gVarX;
                }
            }
            return iL == 0 ? g.f7710b : g.w(I(iL));
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public double p() throws IOException {
            return Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int q() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int r() throws IOException {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long s() throws IOException {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public float t() throws IOException {
            return Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int u() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long v() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int w() throws IOException {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long x() throws IOException {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int y() throws IOException {
            return h.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long z() throws IOException {
            return h.d(M());
        }

        private b(byte[] bArr, int i6, int i7, boolean z6) {
            super();
            this.f7736o = Integer.MAX_VALUE;
            this.f7728g = bArr;
            this.f7730i = i7 + i6;
            this.f7732k = i6;
            this.f7733l = i6;
            this.f7729h = z6;
        }
    }

    private static final class c extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f7737g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f7738h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f7739i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f7740j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f7741k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f7742l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f7743m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f7744n;

        private static int H(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (a0 e7) {
                e7.j();
                throw e7;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i6, int i7) throws IOException {
            try {
                return inputStream.read(bArr, i6, i7);
            } catch (a0 e7) {
                e7.j();
                throw e7;
            }
        }

        private g J(int i6) throws IOException {
            byte[] bArrM = M(i6);
            if (bArrM != null) {
                return g.f(bArrM);
            }
            int i7 = this.f7741k;
            int i8 = this.f7739i;
            int length = i8 - i7;
            this.f7743m += i8;
            this.f7741k = 0;
            this.f7739i = 0;
            List<byte[]> listN = N(i6 - length);
            byte[] bArr = new byte[i6];
            System.arraycopy(this.f7738h, i7, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return g.w(bArr);
        }

        private byte[] L(int i6, boolean z6) throws IOException {
            byte[] bArrM = M(i6);
            if (bArrM != null) {
                return z6 ? (byte[]) bArrM.clone() : bArrM;
            }
            int i7 = this.f7741k;
            int i8 = this.f7739i;
            int length = i8 - i7;
            this.f7743m += i8;
            this.f7741k = 0;
            this.f7739i = 0;
            List<byte[]> listN = N(i6 - length);
            byte[] bArr = new byte[i6];
            System.arraycopy(this.f7738h, i7, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i6) throws IOException {
            if (i6 == 0) {
                return z.f7908d;
            }
            if (i6 < 0) {
                throw a0.g();
            }
            int i7 = this.f7743m;
            int i8 = this.f7741k;
            int i9 = i7 + i8 + i6;
            if (i9 - this.f7725c > 0) {
                throw a0.l();
            }
            int i10 = this.f7744n;
            if (i9 > i10) {
                W((i10 - i7) - i8);
                throw a0.m();
            }
            int i11 = this.f7739i - i8;
            int i12 = i6 - i11;
            if (i12 >= 4096 && i12 > H(this.f7737g)) {
                return null;
            }
            byte[] bArr = new byte[i6];
            System.arraycopy(this.f7738h, this.f7741k, bArr, 0, i11);
            this.f7743m += this.f7739i;
            this.f7741k = 0;
            this.f7739i = 0;
            while (i11 < i6) {
                int I = I(this.f7737g, bArr, i11, i6 - i11);
                if (I == -1) {
                    throw a0.m();
                }
                this.f7743m += I;
                i11 += I;
            }
            return bArr;
        }

        private List<byte[]> N(int i6) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i6 > 0) {
                int iMin = Math.min(i6, 4096);
                byte[] bArr = new byte[iMin];
                int i7 = 0;
                while (i7 < iMin) {
                    int i8 = this.f7737g.read(bArr, i7, iMin - i7);
                    if (i8 == -1) {
                        throw a0.m();
                    }
                    this.f7743m += i8;
                    i7 += i8;
                }
                i6 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i6 = this.f7739i + this.f7740j;
            this.f7739i = i6;
            int i7 = this.f7743m + i6;
            int i8 = this.f7744n;
            if (i7 <= i8) {
                this.f7740j = 0;
                return;
            }
            int i9 = i7 - i8;
            this.f7740j = i9;
            this.f7739i = i6 - i9;
        }

        private void U(int i6) throws IOException {
            if (b0(i6)) {
                return;
            }
            if (i6 <= (this.f7725c - this.f7743m) - this.f7741k) {
                throw a0.m();
            }
            throw a0.l();
        }

        private static long V(InputStream inputStream, long j6) throws IOException {
            try {
                return inputStream.skip(j6);
            } catch (a0 e7) {
                e7.j();
                throw e7;
            }
        }

        private void X(int i6) throws IOException {
            if (i6 < 0) {
                throw a0.g();
            }
            int i7 = this.f7743m;
            int i8 = this.f7741k;
            int i9 = i7 + i8 + i6;
            int i10 = this.f7744n;
            if (i9 > i10) {
                W((i10 - i7) - i8);
                throw a0.m();
            }
            this.f7743m = i7 + i8;
            int i11 = this.f7739i - i8;
            this.f7739i = 0;
            this.f7741k = 0;
            while (i11 < i6) {
                try {
                    long j6 = i6 - i11;
                    long jV = V(this.f7737g, j6);
                    if (jV < 0 || jV > j6) {
                        throw new IllegalStateException(this.f7737g.getClass() + "#skip returned invalid result: " + jV + "\nThe InputStream implementation is buggy.");
                    }
                    if (jV == 0) {
                        break;
                    } else {
                        i11 += (int) jV;
                    }
                } catch (Throwable th) {
                    this.f7743m += i11;
                    T();
                    throw th;
                }
            }
            this.f7743m += i11;
            T();
            if (i11 >= i6) {
                return;
            }
            int i12 = this.f7739i;
            int i13 = i12 - this.f7741k;
            this.f7741k = i12;
            U(1);
            while (true) {
                int i14 = i6 - i13;
                int i15 = this.f7739i;
                if (i14 <= i15) {
                    this.f7741k = i14;
                    return;
                } else {
                    i13 += i15;
                    this.f7741k = i15;
                    U(1);
                }
            }
        }

        private void Y() throws IOException {
            if (this.f7739i - this.f7741k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() throws IOException {
            for (int i6 = 0; i6 < 10; i6++) {
                byte[] bArr = this.f7738h;
                int i7 = this.f7741k;
                this.f7741k = i7 + 1;
                if (bArr[i7] >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        private void a0() throws IOException {
            for (int i6 = 0; i6 < 10; i6++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        private boolean b0(int i6) throws IOException {
            int i7 = this.f7741k;
            int i8 = i7 + i6;
            int i9 = this.f7739i;
            if (i8 <= i9) {
                throw new IllegalStateException("refillBuffer() called when " + i6 + " bytes were already available in buffer");
            }
            int i10 = this.f7725c;
            int i11 = this.f7743m;
            if (i6 > (i10 - i11) - i7 || i11 + i7 + i6 > this.f7744n) {
                return false;
            }
            if (i7 > 0) {
                if (i9 > i7) {
                    byte[] bArr = this.f7738h;
                    System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                }
                this.f7743m += i7;
                this.f7739i -= i7;
                this.f7741k = 0;
            }
            InputStream inputStream = this.f7737g;
            byte[] bArr2 = this.f7738h;
            int i12 = this.f7739i;
            int I = I(inputStream, bArr2, i12, Math.min(bArr2.length - i12, (this.f7725c - this.f7743m) - i12));
            if (I == 0 || I < -1 || I > this.f7738h.length) {
                throw new IllegalStateException(this.f7737g.getClass() + "#read(byte[]) returned invalid result: " + I + "\nThe InputStream implementation is buggy.");
            }
            if (I <= 0) {
                return false;
            }
            this.f7739i += I;
            T();
            if (this.f7739i >= i6) {
                return true;
            }
            return b0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public String A() throws IOException {
            int iQ = Q();
            if (iQ > 0) {
                int i6 = this.f7739i;
                int i7 = this.f7741k;
                if (iQ <= i6 - i7) {
                    String str = new String(this.f7738h, i7, iQ, z.f7906b);
                    this.f7741k += iQ;
                    return str;
                }
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ < 0) {
                throw a0.g();
            }
            if (iQ > this.f7739i) {
                return new String(L(iQ, false), z.f7906b);
            }
            U(iQ);
            String str2 = new String(this.f7738h, this.f7741k, iQ, z.f7906b);
            this.f7741k += iQ;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public String B() throws IOException {
            byte[] bArrL;
            int iQ = Q();
            int i6 = this.f7741k;
            int i7 = this.f7739i;
            if (iQ <= i7 - i6 && iQ > 0) {
                bArrL = this.f7738h;
                this.f7741k = i6 + iQ;
            } else {
                if (iQ == 0) {
                    return "";
                }
                if (iQ < 0) {
                    throw a0.g();
                }
                i6 = 0;
                if (iQ <= i7) {
                    U(iQ);
                    bArrL = this.f7738h;
                    this.f7741k = iQ;
                } else {
                    bArrL = L(iQ, false);
                }
            }
            return r1.a(bArrL, i6, iQ);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int C() throws IOException {
            if (f()) {
                this.f7742l = 0;
                return 0;
            }
            int iQ = Q();
            this.f7742l = iQ;
            if (s1.a(iQ) != 0) {
                return this.f7742l;
            }
            throw a0.c();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int D() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long E() throws IOException {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public boolean F(int i6) throws IOException {
            int iB = s1.b(i6);
            if (iB == 0) {
                Y();
                return true;
            }
            if (iB == 1) {
                W(8);
                return true;
            }
            if (iB == 2) {
                W(Q());
                return true;
            }
            if (iB == 3) {
                G();
                a(s1.c(s1.a(i6), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw a0.e();
            }
            W(4);
            return true;
        }

        public byte K() throws IOException {
            if (this.f7741k == this.f7739i) {
                U(1);
            }
            byte[] bArr = this.f7738h;
            int i6 = this.f7741k;
            this.f7741k = i6 + 1;
            return bArr[i6];
        }

        public int O() throws IOException {
            int i6 = this.f7741k;
            if (this.f7739i - i6 < 4) {
                U(4);
                i6 = this.f7741k;
            }
            byte[] bArr = this.f7738h;
            this.f7741k = i6 + 4;
            return (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24);
        }

        public long P() throws IOException {
            int i6 = this.f7741k;
            if (this.f7739i - i6 < 8) {
                U(8);
                i6 = this.f7741k;
            }
            byte[] bArr = this.f7738h;
            this.f7741k = i6 + 8;
            return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
        }

        public int Q() throws IOException {
            int i6;
            int i7 = this.f7741k;
            int i8 = this.f7739i;
            if (i8 != i7) {
                byte[] bArr = this.f7738h;
                int i9 = i7 + 1;
                byte b7 = bArr[i7];
                if (b7 >= 0) {
                    this.f7741k = i9;
                    return b7;
                }
                if (i8 - i9 >= 9) {
                    int i10 = i7 + 2;
                    int i11 = (bArr[i9] << 7) ^ b7;
                    if (i11 < 0) {
                        i6 = i11 ^ (-128);
                    } else {
                        int i12 = i7 + 3;
                        int i13 = (bArr[i10] << 14) ^ i11;
                        if (i13 >= 0) {
                            i6 = i13 ^ 16256;
                        } else {
                            int i14 = i7 + 4;
                            int i15 = i13 ^ (bArr[i12] << 21);
                            if (i15 < 0) {
                                i6 = (-2080896) ^ i15;
                            } else {
                                i12 = i7 + 5;
                                byte b8 = bArr[i14];
                                int i16 = (i15 ^ (b8 << 28)) ^ 266354560;
                                if (b8 < 0) {
                                    i14 = i7 + 6;
                                    if (bArr[i12] < 0) {
                                        i12 = i7 + 7;
                                        if (bArr[i14] < 0) {
                                            i14 = i7 + 8;
                                            if (bArr[i12] < 0) {
                                                i12 = i7 + 9;
                                                if (bArr[i14] < 0) {
                                                    int i17 = i7 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i10 = i17;
                                                        i6 = i16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i6 = i16;
                                }
                                i6 = i16;
                            }
                            i10 = i14;
                        }
                        i10 = i12;
                    }
                    this.f7741k = i10;
                    return i6;
                }
            }
            return (int) S();
        }

        public long R() throws IOException {
            long j6;
            long j7;
            long j8;
            int i6 = this.f7741k;
            int i7 = this.f7739i;
            if (i7 != i6) {
                byte[] bArr = this.f7738h;
                int i8 = i6 + 1;
                byte b7 = bArr[i6];
                if (b7 >= 0) {
                    this.f7741k = i8;
                    return b7;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b7;
                    if (i10 < 0) {
                        j6 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            j6 = i12 ^ 16256;
                            i9 = i11;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                long j9 = (-2080896) ^ i14;
                                i9 = i13;
                                j6 = j9;
                            } else {
                                long j10 = i14;
                                i9 = i6 + 5;
                                long j11 = j10 ^ (((long) bArr[i13]) << 28);
                                if (j11 >= 0) {
                                    j8 = 266354560;
                                } else {
                                    int i15 = i6 + 6;
                                    long j12 = j11 ^ (((long) bArr[i9]) << 35);
                                    if (j12 < 0) {
                                        j7 = -34093383808L;
                                    } else {
                                        i9 = i6 + 7;
                                        j11 = j12 ^ (((long) bArr[i15]) << 42);
                                        if (j11 >= 0) {
                                            j8 = 4363953127296L;
                                        } else {
                                            i15 = i6 + 8;
                                            j12 = j11 ^ (((long) bArr[i9]) << 49);
                                            if (j12 < 0) {
                                                j7 = -558586000294016L;
                                            } else {
                                                i9 = i6 + 9;
                                                long j13 = (j12 ^ (((long) bArr[i15]) << 56)) ^ 71499008037633920L;
                                                if (j13 < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i9 = i16;
                                                    }
                                                }
                                                j6 = j13;
                                            }
                                        }
                                    }
                                    j6 = j12 ^ j7;
                                    i9 = i15;
                                }
                                j6 = j11 ^ j8;
                            }
                        }
                    }
                    this.f7741k = i9;
                    return j6;
                }
            }
            return S();
        }

        long S() throws IOException {
            long j6 = 0;
            for (int i6 = 0; i6 < 64; i6 += 7) {
                byte bK = K();
                j6 |= ((long) (bK & 127)) << i6;
                if ((bK & 128) == 0) {
                    return j6;
                }
            }
            throw a0.f();
        }

        public void W(int i6) throws IOException {
            int i7 = this.f7739i;
            int i8 = this.f7741k;
            if (i6 > i7 - i8 || i6 < 0) {
                X(i6);
            } else {
                this.f7741k = i8 + i6;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public void a(int i6) throws a0 {
            if (this.f7742l != i6) {
                throw a0.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int e() {
            return this.f7743m + this.f7741k;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public boolean f() throws IOException {
            return this.f7741k == this.f7739i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public void l(int i6) {
            this.f7744n = i6;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int m(int i6) throws a0 {
            if (i6 < 0) {
                throw a0.g();
            }
            int i7 = i6 + this.f7743m + this.f7741k;
            if (i7 < 0) {
                throw a0.h();
            }
            int i8 = this.f7744n;
            if (i7 > i8) {
                throw a0.m();
            }
            this.f7744n = i7;
            T();
            return i8;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public boolean n() throws IOException {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public g o() throws IOException {
            int iQ = Q();
            int i6 = this.f7739i;
            int i7 = this.f7741k;
            if (iQ <= i6 - i7 && iQ > 0) {
                g gVarG = g.g(this.f7738h, i7, iQ);
                this.f7741k += iQ;
                return gVarG;
            }
            if (iQ == 0) {
                return g.f7710b;
            }
            if (iQ >= 0) {
                return J(iQ);
            }
            throw a0.g();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public double p() throws IOException {
            return Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int q() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int r() throws IOException {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long s() throws IOException {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public float t() throws IOException {
            return Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int u() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long v() throws IOException {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int w() throws IOException {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long x() throws IOException {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int y() throws IOException {
            return h.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public long z() throws IOException {
            return h.d(R());
        }

        private c(InputStream inputStream, int i6) {
            super();
            this.f7744n = Integer.MAX_VALUE;
            z.b(inputStream, "input");
            this.f7737g = inputStream;
            this.f7738h = new byte[i6];
            this.f7739i = 0;
            this.f7741k = 0;
            this.f7743m = 0;
        }
    }

    public static int c(int i6) {
        return (-(i6 & 1)) ^ (i6 >>> 1);
    }

    public static long d(long j6) {
        return (-(j6 & 1)) ^ (j6 >>> 1);
    }

    public static h g(InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static h h(InputStream inputStream, int i6) {
        if (i6 > 0) {
            return inputStream == null ? i(z.f7908d) : new c(inputStream, i6);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static h i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static h j(byte[] bArr, int i6, int i7) {
        return k(bArr, i6, i7, false);
    }

    static h k(byte[] bArr, int i6, int i7, boolean z6) {
        b bVar = new b(bArr, i6, i7, z6);
        try {
            bVar.m(i7);
            return bVar;
        } catch (a0 e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    public abstract String A() throws IOException;

    public abstract String B() throws IOException;

    public abstract int C() throws IOException;

    public abstract int D() throws IOException;

    public abstract long E() throws IOException;

    public abstract boolean F(int i6) throws IOException;

    public void G() throws IOException {
        boolean zF;
        do {
            int iC = C();
            if (iC == 0) {
                return;
            }
            b();
            this.f7723a++;
            zF = F(iC);
            this.f7723a--;
        } while (zF);
    }

    public abstract void a(int i6) throws a0;

    public void b() throws a0 {
        if (this.f7723a >= this.f7724b) {
            throw a0.i();
        }
    }

    public abstract int e();

    public abstract boolean f() throws IOException;

    public abstract void l(int i6);

    public abstract int m(int i6) throws a0;

    public abstract boolean n() throws IOException;

    public abstract g o() throws IOException;

    public abstract double p() throws IOException;

    public abstract int q() throws IOException;

    public abstract int r() throws IOException;

    public abstract long s() throws IOException;

    public abstract float t() throws IOException;

    public abstract int u() throws IOException;

    public abstract long v() throws IOException;

    public abstract int w() throws IOException;

    public abstract long x() throws IOException;

    public abstract int y() throws IOException;

    public abstract long z() throws IOException;

    private h() {
        this.f7724b = f7722f;
        this.f7725c = Integer.MAX_VALUE;
        this.f7727e = false;
    }
}
