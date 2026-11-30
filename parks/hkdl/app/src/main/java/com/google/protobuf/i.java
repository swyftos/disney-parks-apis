package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class i {
    private static volatile int f = 100;
    int a;
    int b;
    int c;
    j d;
    private boolean e;

    private static final class b extends i {
        private final byte[] g;
        private final boolean h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private boolean n;
        private int o;

        private void N() {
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

        private void Q() throws IOException {
            if (this.i - this.k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.g;
                int i2 = this.k;
                this.k = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        private void S() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (G() >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        @Override // com.google.protobuf.i
        public String A() throws IOException {
            int iK = K();
            if (iK > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iK <= i - i2) {
                    String str = new String(this.g, i2, iK, z.b);
                    this.k += iK;
                    return str;
                }
            }
            if (iK == 0) {
                return "";
            }
            if (iK < 0) {
                throw a0.g();
            }
            throw a0.m();
        }

        @Override // com.google.protobuf.i
        public String B() throws IOException {
            int iK = K();
            if (iK > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iK <= i - i2) {
                    String strE = r1.e(this.g, i2, iK);
                    this.k += iK;
                    return strE;
                }
            }
            if (iK == 0) {
                return "";
            }
            if (iK <= 0) {
                throw a0.g();
            }
            throw a0.m();
        }

        @Override // com.google.protobuf.i
        public int C() throws IOException {
            if (e()) {
                this.m = 0;
                return 0;
            }
            int iK = K();
            this.m = iK;
            if (s1.a(iK) != 0) {
                return this.m;
            }
            throw a0.c();
        }

        @Override // com.google.protobuf.i
        public int D() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public long E() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public boolean F(int i) throws IOException {
            int iB = s1.b(i);
            if (iB == 0) {
                Q();
                return true;
            }
            if (iB == 1) {
                P(8);
                return true;
            }
            if (iB == 2) {
                P(K());
                return true;
            }
            if (iB == 3) {
                O();
                a(s1.c(s1.a(i), 4));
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

        public byte G() throws IOException {
            int i = this.k;
            if (i == this.i) {
                throw a0.m();
            }
            byte[] bArr = this.g;
            this.k = i + 1;
            return bArr[i];
        }

        public byte[] H(int i) throws IOException {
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
                throw a0.m();
            }
            if (i == 0) {
                return z.d;
            }
            throw a0.g();
        }

        public int I() throws IOException {
            int i = this.k;
            if (this.i - i < 4) {
                throw a0.m();
            }
            byte[] bArr = this.g;
            this.k = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public long J() throws IOException {
            int i = this.k;
            if (this.i - i < 8) {
                throw a0.m();
            }
            byte[] bArr = this.g;
            this.k = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        public int K() throws IOException {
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
            return (int) M();
        }

        public long L() throws IOException {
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
            return M();
        }

        long M() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bG = G();
                j |= ((long) (bG & 127)) << i;
                if ((bG & 128) == 0) {
                    return j;
                }
            }
            throw a0.f();
        }

        public void O() throws IOException {
            int iC;
            do {
                iC = C();
                if (iC == 0) {
                    return;
                }
            } while (F(iC));
        }

        public void P(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.i;
                int i3 = this.k;
                if (i <= i2 - i3) {
                    this.k = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw a0.m();
            }
            throw a0.g();
        }

        @Override // com.google.protobuf.i
        public void a(int i) throws a0 {
            if (this.m != i) {
                throw a0.b();
            }
        }

        @Override // com.google.protobuf.i
        public int d() {
            return this.k - this.l;
        }

        @Override // com.google.protobuf.i
        public boolean e() throws IOException {
            return this.k == this.i;
        }

        @Override // com.google.protobuf.i
        public void k(int i) {
            this.o = i;
            N();
        }

        @Override // com.google.protobuf.i
        public int l(int i) throws a0 {
            if (i < 0) {
                throw a0.g();
            }
            int iD = i + d();
            if (iD < 0) {
                throw a0.h();
            }
            int i2 = this.o;
            if (iD > i2) {
                throw a0.m();
            }
            this.o = iD;
            N();
            return i2;
        }

        @Override // com.google.protobuf.i
        public boolean m() throws IOException {
            return L() != 0;
        }

        @Override // com.google.protobuf.i
        public h n() throws IOException {
            int iK = K();
            if (iK > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iK <= i - i2) {
                    h hVarD = (this.h && this.n) ? h.D(this.g, i2, iK) : h.h(this.g, i2, iK);
                    this.k += iK;
                    return hVarD;
                }
            }
            return iK == 0 ? h.b : h.C(H(iK));
        }

        @Override // com.google.protobuf.i
        public double o() throws IOException {
            return Double.longBitsToDouble(J());
        }

        @Override // com.google.protobuf.i
        public int p() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public int q() throws IOException {
            return I();
        }

        @Override // com.google.protobuf.i
        public long r() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.i
        public float s() throws IOException {
            return Float.intBitsToFloat(I());
        }

        @Override // com.google.protobuf.i
        public int t() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public long u() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public int w() throws IOException {
            return I();
        }

        @Override // com.google.protobuf.i
        public long x() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.i
        public int y() throws IOException {
            return i.b(K());
        }

        @Override // com.google.protobuf.i
        public long z() throws IOException {
            return i.c(L());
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

    private static final class c extends i {
        private final InputStream g;
        private final byte[] h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;

        private static int G(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (a0 e) {
                e.j();
                throw e;
            }
        }

        private static int H(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
            try {
                return inputStream.read(bArr, i, i2);
            } catch (a0 e) {
                e.j();
                throw e;
            }
        }

        private h I(int i) throws IOException {
            byte[] bArrL = L(i);
            if (bArrL != null) {
                return h.g(bArrL);
            }
            int i2 = this.k;
            int i3 = this.i;
            int length = i3 - i2;
            this.m += i3;
            this.k = 0;
            this.i = 0;
            List<byte[]> listM = M(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, i2, bArr, 0, length);
            for (byte[] bArr2 : listM) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return h.C(bArr);
        }

        private byte[] K(int i, boolean z) throws IOException {
            byte[] bArrL = L(i);
            if (bArrL != null) {
                return z ? (byte[]) bArrL.clone() : bArrL;
            }
            int i2 = this.k;
            int i3 = this.i;
            int length = i3 - i2;
            this.m += i3;
            this.k = 0;
            this.i = 0;
            List<byte[]> listM = M(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, i2, bArr, 0, length);
            for (byte[] bArr2 : listM) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] L(int i) throws IOException {
            if (i == 0) {
                return z.d;
            }
            if (i < 0) {
                throw a0.g();
            }
            int i2 = this.m;
            int i3 = this.k;
            int i4 = i2 + i3 + i;
            if (i4 - this.c > 0) {
                throw a0.l();
            }
            int i5 = this.n;
            if (i4 > i5) {
                W((i5 - i2) - i3);
                throw a0.m();
            }
            int i6 = this.i - i3;
            int i7 = i - i6;
            if (i7 >= 4096 && i7 > G(this.g)) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, this.k, bArr, 0, i6);
            this.m += this.i;
            this.k = 0;
            this.i = 0;
            while (i6 < i) {
                int iH = H(this.g, bArr, i6, i - i6);
                if (iH == -1) {
                    throw a0.m();
                }
                this.m += iH;
                i6 += iH;
            }
            return bArr;
        }

        private List<byte[]> M(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, 4096);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.g.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw a0.m();
                    }
                    this.m += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void S() {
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

        private void T(int i) throws IOException {
            if (b0(i)) {
                return;
            }
            if (i <= (this.c - this.m) - this.k) {
                throw a0.m();
            }
            throw a0.l();
        }

        private static long U(InputStream inputStream, long j) throws IOException {
            try {
                return inputStream.skip(j);
            } catch (a0 e) {
                e.j();
                throw e;
            }
        }

        private void X(int i) throws IOException {
            if (i < 0) {
                throw a0.g();
            }
            int i2 = this.m;
            int i3 = this.k;
            int i4 = i2 + i3 + i;
            int i5 = this.n;
            if (i4 > i5) {
                W((i5 - i2) - i3);
                throw a0.m();
            }
            this.m = i2 + i3;
            int i6 = this.i - i3;
            this.i = 0;
            this.k = 0;
            while (i6 < i) {
                try {
                    long j = i - i6;
                    long jU = U(this.g, j);
                    if (jU < 0 || jU > j) {
                        throw new IllegalStateException(this.g.getClass() + "#skip returned invalid result: " + jU + "\nThe InputStream implementation is buggy.");
                    }
                    if (jU == 0) {
                        break;
                    } else {
                        i6 += (int) jU;
                    }
                } catch (Throwable th) {
                    this.m += i6;
                    S();
                    throw th;
                }
            }
            this.m += i6;
            S();
            if (i6 >= i) {
                return;
            }
            int i7 = this.i;
            int i8 = i7 - this.k;
            this.k = i7;
            T(1);
            while (true) {
                int i9 = i - i8;
                int i10 = this.i;
                if (i9 <= i10) {
                    this.k = i9;
                    return;
                } else {
                    i8 += i10;
                    this.k = i10;
                    T(1);
                }
            }
        }

        private void Y() throws IOException {
            if (this.i - this.k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.h;
                int i2 = this.k;
                this.k = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        private void a0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (J() >= 0) {
                    return;
                }
            }
            throw a0.f();
        }

        private boolean b0(int i) throws IOException {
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
            int iH = H(inputStream, bArr2, i7, Math.min(bArr2.length - i7, (this.c - this.m) - i7));
            if (iH == 0 || iH < -1 || iH > this.h.length) {
                throw new IllegalStateException(this.g.getClass() + "#read(byte[]) returned invalid result: " + iH + "\nThe InputStream implementation is buggy.");
            }
            if (iH <= 0) {
                return false;
            }
            this.i += iH;
            S();
            if (this.i >= i) {
                return true;
            }
            return b0(i);
        }

        @Override // com.google.protobuf.i
        public String A() throws IOException {
            int iP = P();
            if (iP > 0) {
                int i = this.i;
                int i2 = this.k;
                if (iP <= i - i2) {
                    String str = new String(this.h, i2, iP, z.b);
                    this.k += iP;
                    return str;
                }
            }
            if (iP == 0) {
                return "";
            }
            if (iP > this.i) {
                return new String(K(iP, false), z.b);
            }
            T(iP);
            String str2 = new String(this.h, this.k, iP, z.b);
            this.k += iP;
            return str2;
        }

        @Override // com.google.protobuf.i
        public String B() throws IOException {
            byte[] bArrK;
            int iP = P();
            int i = this.k;
            int i2 = this.i;
            if (iP <= i2 - i && iP > 0) {
                bArrK = this.h;
                this.k = i + iP;
            } else {
                if (iP == 0) {
                    return "";
                }
                i = 0;
                if (iP <= i2) {
                    T(iP);
                    bArrK = this.h;
                    this.k = iP;
                } else {
                    bArrK = K(iP, false);
                }
            }
            return r1.e(bArrK, i, iP);
        }

        @Override // com.google.protobuf.i
        public int C() throws IOException {
            if (e()) {
                this.l = 0;
                return 0;
            }
            int iP = P();
            this.l = iP;
            if (s1.a(iP) != 0) {
                return this.l;
            }
            throw a0.c();
        }

        @Override // com.google.protobuf.i
        public int D() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.i
        public long E() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.i
        public boolean F(int i) throws IOException {
            int iB = s1.b(i);
            if (iB == 0) {
                Y();
                return true;
            }
            if (iB == 1) {
                W(8);
                return true;
            }
            if (iB == 2) {
                W(P());
                return true;
            }
            if (iB == 3) {
                V();
                a(s1.c(s1.a(i), 4));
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

        public byte J() throws IOException {
            if (this.k == this.i) {
                T(1);
            }
            byte[] bArr = this.h;
            int i = this.k;
            this.k = i + 1;
            return bArr[i];
        }

        public int N() throws IOException {
            int i = this.k;
            if (this.i - i < 4) {
                T(4);
                i = this.k;
            }
            byte[] bArr = this.h;
            this.k = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public long O() throws IOException {
            int i = this.k;
            if (this.i - i < 8) {
                T(8);
                i = this.k;
            }
            byte[] bArr = this.h;
            this.k = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        public int P() throws IOException {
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
            return (int) R();
        }

        public long Q() throws IOException {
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
            return R();
        }

        long R() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bJ = J();
                j |= ((long) (bJ & 127)) << i;
                if ((bJ & 128) == 0) {
                    return j;
                }
            }
            throw a0.f();
        }

        public void V() throws IOException {
            int iC;
            do {
                iC = C();
                if (iC == 0) {
                    return;
                }
            } while (F(iC));
        }

        public void W(int i) throws IOException {
            int i2 = this.i;
            int i3 = this.k;
            if (i > i2 - i3 || i < 0) {
                X(i);
            } else {
                this.k = i3 + i;
            }
        }

        @Override // com.google.protobuf.i
        public void a(int i) throws a0 {
            if (this.l != i) {
                throw a0.b();
            }
        }

        @Override // com.google.protobuf.i
        public int d() {
            return this.m + this.k;
        }

        @Override // com.google.protobuf.i
        public boolean e() throws IOException {
            return this.k == this.i && !b0(1);
        }

        @Override // com.google.protobuf.i
        public void k(int i) {
            this.n = i;
            S();
        }

        @Override // com.google.protobuf.i
        public int l(int i) throws a0 {
            if (i < 0) {
                throw a0.g();
            }
            int i2 = i + this.m + this.k;
            int i3 = this.n;
            if (i2 > i3) {
                throw a0.m();
            }
            this.n = i2;
            S();
            return i3;
        }

        @Override // com.google.protobuf.i
        public boolean m() throws IOException {
            return Q() != 0;
        }

        @Override // com.google.protobuf.i
        public h n() throws IOException {
            int iP = P();
            int i = this.i;
            int i2 = this.k;
            if (iP > i - i2 || iP <= 0) {
                return iP == 0 ? h.b : I(iP);
            }
            h hVarH = h.h(this.h, i2, iP);
            this.k += iP;
            return hVarH;
        }

        @Override // com.google.protobuf.i
        public double o() throws IOException {
            return Double.longBitsToDouble(O());
        }

        @Override // com.google.protobuf.i
        public int p() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.i
        public int q() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.i
        public long r() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.i
        public float s() throws IOException {
            return Float.intBitsToFloat(N());
        }

        @Override // com.google.protobuf.i
        public int t() throws IOException {
            return P();
        }

        @Override // com.google.protobuf.i
        public long u() throws IOException {
            return Q();
        }

        @Override // com.google.protobuf.i
        public int w() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.i
        public long x() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.i
        public int y() throws IOException {
            return i.b(P());
        }

        @Override // com.google.protobuf.i
        public long z() throws IOException {
            return i.c(Q());
        }

        private c(InputStream inputStream, int i) {
            super();
            this.n = Integer.MAX_VALUE;
            z.b(inputStream, "input");
            this.g = inputStream;
            this.h = new byte[i];
            this.i = 0;
            this.k = 0;
            this.m = 0;
        }
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static i f(InputStream inputStream) {
        return g(inputStream, 4096);
    }

    public static i g(InputStream inputStream, int i) {
        if (i > 0) {
            return inputStream == null ? h(z.d) : new c(inputStream, i);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static i h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static i i(byte[] bArr, int i, int i2) {
        return j(bArr, i, i2, false);
    }

    static i j(byte[] bArr, int i, int i2, boolean z) {
        b bVar = new b(bArr, i, i2, z);
        try {
            bVar.l(i2);
            return bVar;
        } catch (a0 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int v(int i, InputStream inputStream) throws IOException {
        if ((i & 128) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = inputStream.read();
            if (i4 == -1) {
                throw a0.m();
            }
            i2 |= (i4 & 127) << i3;
            if ((i4 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw a0.m();
            }
            if ((i5 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw a0.f();
    }

    public abstract String A() throws IOException;

    public abstract String B() throws IOException;

    public abstract int C() throws IOException;

    public abstract int D() throws IOException;

    public abstract long E() throws IOException;

    public abstract boolean F(int i) throws IOException;

    public abstract void a(int i) throws a0;

    public abstract int d();

    public abstract boolean e() throws IOException;

    public abstract void k(int i);

    public abstract int l(int i) throws a0;

    public abstract boolean m() throws IOException;

    public abstract h n() throws IOException;

    public abstract double o() throws IOException;

    public abstract int p() throws IOException;

    public abstract int q() throws IOException;

    public abstract long r() throws IOException;

    public abstract float s() throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract int w() throws IOException;

    public abstract long x() throws IOException;

    public abstract int y() throws IOException;

    public abstract long z() throws IOException;

    private i() {
        this.b = f;
        this.c = Integer.MAX_VALUE;
        this.e = false;
    }
}
