package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0811h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f8770f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f8771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C0812i f8774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8775e;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$b */
    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends AbstractC0811h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f8776g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f8777h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f8778i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f8779j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f8780k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f8781l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f8782m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f8783n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f8784o;

        private void O() {
            int i5 = this.f8778i + this.f8779j;
            this.f8778i = i5;
            int i6 = i5 - this.f8781l;
            int i7 = this.f8784o;
            if (i6 <= i7) {
                this.f8779j = 0;
                return;
            }
            int i8 = i6 - i7;
            this.f8779j = i8;
            this.f8778i = i5 - i8;
        }

        private void Q() throws IOException {
            if (this.f8778i - this.f8780k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws IOException {
            for (int i5 = 0; i5 < 10; i5++) {
                byte[] bArr = this.f8776g;
                int i6 = this.f8780k;
                this.f8780k = i6 + 1;
                if (bArr[i6] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void S() throws IOException {
            for (int i5 = 0; i5 < 10; i5++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public String A() throws IOException {
            int iL = L();
            if (iL > 0) {
                int i5 = this.f8778i;
                int i6 = this.f8780k;
                if (iL <= i5 - i6) {
                    String str = new String(this.f8776g, i6, iL, C0827y.f9008b);
                    this.f8780k += iL;
                    return str;
                }
            }
            if (iL == 0) {
                return "";
            }
            if (iL < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public String B() throws IOException {
            int iL = L();
            if (iL > 0) {
                int i5 = this.f8778i;
                int i6 = this.f8780k;
                if (iL <= i5 - i6) {
                    String strA = p0.a(this.f8776g, i6, iL);
                    this.f8780k += iL;
                    return strA;
                }
            }
            if (iL == 0) {
                return "";
            }
            if (iL <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int C() throws IOException {
            if (f()) {
                this.f8782m = 0;
                return 0;
            }
            int iL = L();
            this.f8782m = iL;
            if (q0.a(iL) != 0) {
                return this.f8782m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int D() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long E() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public boolean F(int i5) throws IOException {
            int iB = q0.b(i5);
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
                a(q0.c(q0.a(i5), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            P(4);
            return true;
        }

        public byte H() throws IOException {
            int i5 = this.f8780k;
            if (i5 == this.f8778i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f8776g;
            this.f8780k = i5 + 1;
            return bArr[i5];
        }

        public byte[] I(int i5) throws IOException {
            if (i5 > 0) {
                int i6 = this.f8778i;
                int i7 = this.f8780k;
                if (i5 <= i6 - i7) {
                    int i8 = i5 + i7;
                    this.f8780k = i8;
                    return Arrays.copyOfRange(this.f8776g, i7, i8);
                }
            }
            if (i5 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i5 == 0) {
                return C0827y.f9010d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int J() throws IOException {
            int i5 = this.f8780k;
            if (this.f8778i - i5 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f8776g;
            this.f8780k = i5 + 4;
            return (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24);
        }

        public long K() throws IOException {
            int i5 = this.f8780k;
            if (this.f8778i - i5 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f8776g;
            this.f8780k = i5 + 8;
            return ((((long) bArr[i5 + 7]) & 255) << 56) | (((long) bArr[i5]) & 255) | ((((long) bArr[i5 + 1]) & 255) << 8) | ((((long) bArr[i5 + 2]) & 255) << 16) | ((((long) bArr[i5 + 3]) & 255) << 24) | ((((long) bArr[i5 + 4]) & 255) << 32) | ((((long) bArr[i5 + 5]) & 255) << 40) | ((((long) bArr[i5 + 6]) & 255) << 48);
        }

        public int L() throws IOException {
            int i5;
            int i6 = this.f8780k;
            int i7 = this.f8778i;
            if (i7 != i6) {
                byte[] bArr = this.f8776g;
                int i8 = i6 + 1;
                byte b5 = bArr[i6];
                if (b5 >= 0) {
                    this.f8780k = i8;
                    return b5;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b5;
                    if (i10 < 0) {
                        i5 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            i5 = i12 ^ 16256;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                i5 = (-2080896) ^ i14;
                            } else {
                                i11 = i6 + 5;
                                byte b6 = bArr[i13];
                                int i15 = (i14 ^ (b6 << 28)) ^ 266354560;
                                if (b6 < 0) {
                                    i13 = i6 + 6;
                                    if (bArr[i11] < 0) {
                                        i11 = i6 + 7;
                                        if (bArr[i13] < 0) {
                                            i13 = i6 + 8;
                                            if (bArr[i11] < 0) {
                                                i11 = i6 + 9;
                                                if (bArr[i13] < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i11] >= 0) {
                                                        i9 = i16;
                                                        i5 = i15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i5 = i15;
                                }
                                i5 = i15;
                            }
                            i9 = i13;
                        }
                        i9 = i11;
                    }
                    this.f8780k = i9;
                    return i5;
                }
            }
            return (int) N();
        }

        public long M() throws IOException {
            long j5;
            long j6;
            long j7;
            int i5 = this.f8780k;
            int i6 = this.f8778i;
            if (i6 != i5) {
                byte[] bArr = this.f8776g;
                int i7 = i5 + 1;
                byte b5 = bArr[i5];
                if (b5 >= 0) {
                    this.f8780k = i7;
                    return b5;
                }
                if (i6 - i7 >= 9) {
                    int i8 = i5 + 2;
                    int i9 = (bArr[i7] << 7) ^ b5;
                    if (i9 < 0) {
                        j5 = i9 ^ (-128);
                    } else {
                        int i10 = i5 + 3;
                        int i11 = (bArr[i8] << 14) ^ i9;
                        if (i11 >= 0) {
                            j5 = i11 ^ 16256;
                            i8 = i10;
                        } else {
                            int i12 = i5 + 4;
                            int i13 = i11 ^ (bArr[i10] << 21);
                            if (i13 < 0) {
                                long j8 = (-2080896) ^ i13;
                                i8 = i12;
                                j5 = j8;
                            } else {
                                long j9 = i13;
                                i8 = i5 + 5;
                                long j10 = j9 ^ (((long) bArr[i12]) << 28);
                                if (j10 >= 0) {
                                    j7 = 266354560;
                                } else {
                                    int i14 = i5 + 6;
                                    long j11 = j10 ^ (((long) bArr[i8]) << 35);
                                    if (j11 < 0) {
                                        j6 = -34093383808L;
                                    } else {
                                        i8 = i5 + 7;
                                        j10 = j11 ^ (((long) bArr[i14]) << 42);
                                        if (j10 >= 0) {
                                            j7 = 4363953127296L;
                                        } else {
                                            i14 = i5 + 8;
                                            j11 = j10 ^ (((long) bArr[i8]) << 49);
                                            if (j11 < 0) {
                                                j6 = -558586000294016L;
                                            } else {
                                                i8 = i5 + 9;
                                                long j12 = (j11 ^ (((long) bArr[i14]) << 56)) ^ 71499008037633920L;
                                                if (j12 < 0) {
                                                    int i15 = i5 + 10;
                                                    if (bArr[i8] >= 0) {
                                                        i8 = i15;
                                                    }
                                                }
                                                j5 = j12;
                                            }
                                        }
                                    }
                                    j5 = j11 ^ j6;
                                    i8 = i14;
                                }
                                j5 = j10 ^ j7;
                            }
                        }
                    }
                    this.f8780k = i8;
                    return j5;
                }
            }
            return N();
        }

        long N() throws IOException {
            long j5 = 0;
            for (int i5 = 0; i5 < 64; i5 += 7) {
                byte bH = H();
                j5 |= ((long) (bH & 127)) << i5;
                if ((bH & 128) == 0) {
                    return j5;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void P(int i5) throws IOException {
            if (i5 >= 0) {
                int i6 = this.f8778i;
                int i7 = this.f8780k;
                if (i5 <= i6 - i7) {
                    this.f8780k = i7 + i5;
                    return;
                }
            }
            if (i5 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public void a(int i5) throws InvalidProtocolBufferException {
            if (this.f8782m != i5) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int e() {
            return this.f8780k - this.f8781l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public boolean f() throws IOException {
            return this.f8780k == this.f8778i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public void l(int i5) {
            this.f8784o = i5;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int m(int i5) throws InvalidProtocolBufferException {
            if (i5 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iE = i5 + e();
            if (iE < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i6 = this.f8784o;
            if (iE > i6) {
                throw InvalidProtocolBufferException.m();
            }
            this.f8784o = iE;
            O();
            return i6;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public boolean n() throws IOException {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public AbstractC0810g o() throws IOException {
            int iL = L();
            if (iL > 0) {
                int i5 = this.f8778i;
                int i6 = this.f8780k;
                if (iL <= i5 - i6) {
                    AbstractC0810g abstractC0810gE = (this.f8777h && this.f8783n) ? AbstractC0810g.E(this.f8776g, i6, iL) : AbstractC0810g.j(this.f8776g, i6, iL);
                    this.f8780k += iL;
                    return abstractC0810gE;
                }
            }
            return iL == 0 ? AbstractC0810g.f8758b : AbstractC0810g.D(I(iL));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public double p() throws IOException {
            return Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int q() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int r() throws IOException {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long s() throws IOException {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public float t() throws IOException {
            return Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int u() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long v() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int w() throws IOException {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long x() throws IOException {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int y() throws IOException {
            return AbstractC0811h.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long z() throws IOException {
            return AbstractC0811h.d(M());
        }

        private b(byte[] bArr, int i5, int i6, boolean z4) {
            super();
            this.f8784o = Integer.MAX_VALUE;
            this.f8776g = bArr;
            this.f8778i = i6 + i5;
            this.f8780k = i5;
            this.f8781l = i5;
            this.f8777h = z4;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$c */
    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class c extends AbstractC0811h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f8785g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f8786h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f8787i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f8788j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f8789k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f8790l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f8791m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f8792n;

        private static int H(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e5) {
                e5.j();
                throw e5;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i5, int i6) throws IOException {
            try {
                return inputStream.read(bArr, i5, i6);
            } catch (InvalidProtocolBufferException e5) {
                e5.j();
                throw e5;
            }
        }

        private AbstractC0810g J(int i5) throws IOException {
            byte[] bArrM = M(i5);
            if (bArrM != null) {
                return AbstractC0810g.i(bArrM);
            }
            int i6 = this.f8789k;
            int i7 = this.f8787i;
            int length = i7 - i6;
            this.f8791m += i7;
            this.f8789k = 0;
            this.f8787i = 0;
            List<byte[]> listN = N(i5 - length);
            byte[] bArr = new byte[i5];
            System.arraycopy(this.f8786h, i6, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC0810g.D(bArr);
        }

        private byte[] L(int i5, boolean z4) throws IOException {
            byte[] bArrM = M(i5);
            if (bArrM != null) {
                return z4 ? (byte[]) bArrM.clone() : bArrM;
            }
            int i6 = this.f8789k;
            int i7 = this.f8787i;
            int length = i7 - i6;
            this.f8791m += i7;
            this.f8789k = 0;
            this.f8787i = 0;
            List<byte[]> listN = N(i5 - length);
            byte[] bArr = new byte[i5];
            System.arraycopy(this.f8786h, i6, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i5) throws IOException {
            if (i5 == 0) {
                return C0827y.f9010d;
            }
            if (i5 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i6 = this.f8791m;
            int i7 = this.f8789k;
            int i8 = i6 + i7 + i5;
            if (i8 - this.f8773c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i9 = this.f8792n;
            if (i8 > i9) {
                W((i9 - i6) - i7);
                throw InvalidProtocolBufferException.m();
            }
            int i10 = this.f8787i - i7;
            int i11 = i5 - i10;
            if (i11 >= 4096 && i11 > H(this.f8785g)) {
                return null;
            }
            byte[] bArr = new byte[i5];
            System.arraycopy(this.f8786h, this.f8789k, bArr, 0, i10);
            this.f8791m += this.f8787i;
            this.f8789k = 0;
            this.f8787i = 0;
            while (i10 < i5) {
                int I4 = I(this.f8785g, bArr, i10, i5 - i10);
                if (I4 == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f8791m += I4;
                i10 += I4;
            }
            return bArr;
        }

        private List<byte[]> N(int i5) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i5 > 0) {
                int iMin = Math.min(i5, 4096);
                byte[] bArr = new byte[iMin];
                int i6 = 0;
                while (i6 < iMin) {
                    int i7 = this.f8785g.read(bArr, i6, iMin - i6);
                    if (i7 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f8791m += i7;
                    i6 += i7;
                }
                i5 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i5 = this.f8787i + this.f8788j;
            this.f8787i = i5;
            int i6 = this.f8791m + i5;
            int i7 = this.f8792n;
            if (i6 <= i7) {
                this.f8788j = 0;
                return;
            }
            int i8 = i6 - i7;
            this.f8788j = i8;
            this.f8787i = i5 - i8;
        }

        private void U(int i5) throws IOException {
            if (b0(i5)) {
                return;
            }
            if (i5 <= (this.f8773c - this.f8791m) - this.f8789k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long V(InputStream inputStream, long j5) throws IOException {
            try {
                return inputStream.skip(j5);
            } catch (InvalidProtocolBufferException e5) {
                e5.j();
                throw e5;
            }
        }

        private void X(int i5) throws IOException {
            if (i5 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i6 = this.f8791m;
            int i7 = this.f8789k;
            int i8 = i6 + i7 + i5;
            int i9 = this.f8792n;
            if (i8 > i9) {
                W((i9 - i6) - i7);
                throw InvalidProtocolBufferException.m();
            }
            this.f8791m = i6 + i7;
            int i10 = this.f8787i - i7;
            this.f8787i = 0;
            this.f8789k = 0;
            while (i10 < i5) {
                try {
                    long j5 = i5 - i10;
                    long jV = V(this.f8785g, j5);
                    if (jV < 0 || jV > j5) {
                        throw new IllegalStateException(this.f8785g.getClass() + "#skip returned invalid result: " + jV + "\nThe InputStream implementation is buggy.");
                    }
                    if (jV == 0) {
                        break;
                    } else {
                        i10 += (int) jV;
                    }
                } catch (Throwable th) {
                    this.f8791m += i10;
                    T();
                    throw th;
                }
            }
            this.f8791m += i10;
            T();
            if (i10 >= i5) {
                return;
            }
            int i11 = this.f8787i;
            int i12 = i11 - this.f8789k;
            this.f8789k = i11;
            U(1);
            while (true) {
                int i13 = i5 - i12;
                int i14 = this.f8787i;
                if (i13 <= i14) {
                    this.f8789k = i13;
                    return;
                } else {
                    i12 += i14;
                    this.f8789k = i14;
                    U(1);
                }
            }
        }

        private void Y() throws IOException {
            if (this.f8787i - this.f8789k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() throws IOException {
            for (int i5 = 0; i5 < 10; i5++) {
                byte[] bArr = this.f8786h;
                int i6 = this.f8789k;
                this.f8789k = i6 + 1;
                if (bArr[i6] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void a0() throws IOException {
            for (int i5 = 0; i5 < 10; i5++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean b0(int i5) throws IOException {
            int i6 = this.f8789k;
            int i7 = i6 + i5;
            int i8 = this.f8787i;
            if (i7 <= i8) {
                throw new IllegalStateException("refillBuffer() called when " + i5 + " bytes were already available in buffer");
            }
            int i9 = this.f8773c;
            int i10 = this.f8791m;
            if (i5 > (i9 - i10) - i6 || i10 + i6 + i5 > this.f8792n) {
                return false;
            }
            if (i6 > 0) {
                if (i8 > i6) {
                    byte[] bArr = this.f8786h;
                    System.arraycopy(bArr, i6, bArr, 0, i8 - i6);
                }
                this.f8791m += i6;
                this.f8787i -= i6;
                this.f8789k = 0;
            }
            InputStream inputStream = this.f8785g;
            byte[] bArr2 = this.f8786h;
            int i11 = this.f8787i;
            int I4 = I(inputStream, bArr2, i11, Math.min(bArr2.length - i11, (this.f8773c - this.f8791m) - i11));
            if (I4 == 0 || I4 < -1 || I4 > this.f8786h.length) {
                throw new IllegalStateException(this.f8785g.getClass() + "#read(byte[]) returned invalid result: " + I4 + "\nThe InputStream implementation is buggy.");
            }
            if (I4 <= 0) {
                return false;
            }
            this.f8787i += I4;
            T();
            if (this.f8787i >= i5) {
                return true;
            }
            return b0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public String A() throws IOException {
            int iQ = Q();
            if (iQ > 0) {
                int i5 = this.f8787i;
                int i6 = this.f8789k;
                if (iQ <= i5 - i6) {
                    String str = new String(this.f8786h, i6, iQ, C0827y.f9008b);
                    this.f8789k += iQ;
                    return str;
                }
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (iQ > this.f8787i) {
                return new String(L(iQ, false), C0827y.f9008b);
            }
            U(iQ);
            String str2 = new String(this.f8786h, this.f8789k, iQ, C0827y.f9008b);
            this.f8789k += iQ;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public String B() throws IOException {
            byte[] bArrL;
            int iQ = Q();
            int i5 = this.f8789k;
            int i6 = this.f8787i;
            if (iQ <= i6 - i5 && iQ > 0) {
                bArrL = this.f8786h;
                this.f8789k = i5 + iQ;
            } else {
                if (iQ == 0) {
                    return "";
                }
                if (iQ < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                i5 = 0;
                if (iQ <= i6) {
                    U(iQ);
                    bArrL = this.f8786h;
                    this.f8789k = iQ;
                } else {
                    bArrL = L(iQ, false);
                }
            }
            return p0.a(bArrL, i5, iQ);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int C() throws IOException {
            if (f()) {
                this.f8790l = 0;
                return 0;
            }
            int iQ = Q();
            this.f8790l = iQ;
            if (q0.a(iQ) != 0) {
                return this.f8790l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int D() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long E() throws IOException {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public boolean F(int i5) throws IOException {
            int iB = q0.b(i5);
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
                a(q0.c(q0.a(i5), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            W(4);
            return true;
        }

        public byte K() throws IOException {
            if (this.f8789k == this.f8787i) {
                U(1);
            }
            byte[] bArr = this.f8786h;
            int i5 = this.f8789k;
            this.f8789k = i5 + 1;
            return bArr[i5];
        }

        public int O() throws IOException {
            int i5 = this.f8789k;
            if (this.f8787i - i5 < 4) {
                U(4);
                i5 = this.f8789k;
            }
            byte[] bArr = this.f8786h;
            this.f8789k = i5 + 4;
            return (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24);
        }

        public long P() throws IOException {
            int i5 = this.f8789k;
            if (this.f8787i - i5 < 8) {
                U(8);
                i5 = this.f8789k;
            }
            byte[] bArr = this.f8786h;
            this.f8789k = i5 + 8;
            return ((((long) bArr[i5 + 7]) & 255) << 56) | (((long) bArr[i5]) & 255) | ((((long) bArr[i5 + 1]) & 255) << 8) | ((((long) bArr[i5 + 2]) & 255) << 16) | ((((long) bArr[i5 + 3]) & 255) << 24) | ((((long) bArr[i5 + 4]) & 255) << 32) | ((((long) bArr[i5 + 5]) & 255) << 40) | ((((long) bArr[i5 + 6]) & 255) << 48);
        }

        public int Q() throws IOException {
            int i5;
            int i6 = this.f8789k;
            int i7 = this.f8787i;
            if (i7 != i6) {
                byte[] bArr = this.f8786h;
                int i8 = i6 + 1;
                byte b5 = bArr[i6];
                if (b5 >= 0) {
                    this.f8789k = i8;
                    return b5;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b5;
                    if (i10 < 0) {
                        i5 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            i5 = i12 ^ 16256;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                i5 = (-2080896) ^ i14;
                            } else {
                                i11 = i6 + 5;
                                byte b6 = bArr[i13];
                                int i15 = (i14 ^ (b6 << 28)) ^ 266354560;
                                if (b6 < 0) {
                                    i13 = i6 + 6;
                                    if (bArr[i11] < 0) {
                                        i11 = i6 + 7;
                                        if (bArr[i13] < 0) {
                                            i13 = i6 + 8;
                                            if (bArr[i11] < 0) {
                                                i11 = i6 + 9;
                                                if (bArr[i13] < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i11] >= 0) {
                                                        i9 = i16;
                                                        i5 = i15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i5 = i15;
                                }
                                i5 = i15;
                            }
                            i9 = i13;
                        }
                        i9 = i11;
                    }
                    this.f8789k = i9;
                    return i5;
                }
            }
            return (int) S();
        }

        public long R() throws IOException {
            long j5;
            long j6;
            long j7;
            int i5 = this.f8789k;
            int i6 = this.f8787i;
            if (i6 != i5) {
                byte[] bArr = this.f8786h;
                int i7 = i5 + 1;
                byte b5 = bArr[i5];
                if (b5 >= 0) {
                    this.f8789k = i7;
                    return b5;
                }
                if (i6 - i7 >= 9) {
                    int i8 = i5 + 2;
                    int i9 = (bArr[i7] << 7) ^ b5;
                    if (i9 < 0) {
                        j5 = i9 ^ (-128);
                    } else {
                        int i10 = i5 + 3;
                        int i11 = (bArr[i8] << 14) ^ i9;
                        if (i11 >= 0) {
                            j5 = i11 ^ 16256;
                            i8 = i10;
                        } else {
                            int i12 = i5 + 4;
                            int i13 = i11 ^ (bArr[i10] << 21);
                            if (i13 < 0) {
                                long j8 = (-2080896) ^ i13;
                                i8 = i12;
                                j5 = j8;
                            } else {
                                long j9 = i13;
                                i8 = i5 + 5;
                                long j10 = j9 ^ (((long) bArr[i12]) << 28);
                                if (j10 >= 0) {
                                    j7 = 266354560;
                                } else {
                                    int i14 = i5 + 6;
                                    long j11 = j10 ^ (((long) bArr[i8]) << 35);
                                    if (j11 < 0) {
                                        j6 = -34093383808L;
                                    } else {
                                        i8 = i5 + 7;
                                        j10 = j11 ^ (((long) bArr[i14]) << 42);
                                        if (j10 >= 0) {
                                            j7 = 4363953127296L;
                                        } else {
                                            i14 = i5 + 8;
                                            j11 = j10 ^ (((long) bArr[i8]) << 49);
                                            if (j11 < 0) {
                                                j6 = -558586000294016L;
                                            } else {
                                                i8 = i5 + 9;
                                                long j12 = (j11 ^ (((long) bArr[i14]) << 56)) ^ 71499008037633920L;
                                                if (j12 < 0) {
                                                    int i15 = i5 + 10;
                                                    if (bArr[i8] >= 0) {
                                                        i8 = i15;
                                                    }
                                                }
                                                j5 = j12;
                                            }
                                        }
                                    }
                                    j5 = j11 ^ j6;
                                    i8 = i14;
                                }
                                j5 = j10 ^ j7;
                            }
                        }
                    }
                    this.f8789k = i8;
                    return j5;
                }
            }
            return S();
        }

        long S() throws IOException {
            long j5 = 0;
            for (int i5 = 0; i5 < 64; i5 += 7) {
                byte bK = K();
                j5 |= ((long) (bK & 127)) << i5;
                if ((bK & 128) == 0) {
                    return j5;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void W(int i5) throws IOException {
            int i6 = this.f8787i;
            int i7 = this.f8789k;
            if (i5 > i6 - i7 || i5 < 0) {
                X(i5);
            } else {
                this.f8789k = i7 + i5;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public void a(int i5) throws InvalidProtocolBufferException {
            if (this.f8790l != i5) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int e() {
            return this.f8791m + this.f8789k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public boolean f() throws IOException {
            return this.f8789k == this.f8787i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public void l(int i5) {
            this.f8792n = i5;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int m(int i5) throws InvalidProtocolBufferException {
            if (i5 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i6 = i5 + this.f8791m + this.f8789k;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i7 = this.f8792n;
            if (i6 > i7) {
                throw InvalidProtocolBufferException.m();
            }
            this.f8792n = i6;
            T();
            return i7;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public boolean n() throws IOException {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public AbstractC0810g o() throws IOException {
            int iQ = Q();
            int i5 = this.f8787i;
            int i6 = this.f8789k;
            if (iQ <= i5 - i6 && iQ > 0) {
                AbstractC0810g abstractC0810gJ = AbstractC0810g.j(this.f8786h, i6, iQ);
                this.f8789k += iQ;
                return abstractC0810gJ;
            }
            if (iQ == 0) {
                return AbstractC0810g.f8758b;
            }
            if (iQ >= 0) {
                return J(iQ);
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public double p() throws IOException {
            return Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int q() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int r() throws IOException {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long s() throws IOException {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public float t() throws IOException {
            return Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int u() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long v() throws IOException {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int w() throws IOException {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long x() throws IOException {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public int y() throws IOException {
            return AbstractC0811h.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0811h
        public long z() throws IOException {
            return AbstractC0811h.d(R());
        }

        private c(InputStream inputStream, int i5) {
            super();
            this.f8792n = Integer.MAX_VALUE;
            C0827y.b(inputStream, "input");
            this.f8785g = inputStream;
            this.f8786h = new byte[i5];
            this.f8787i = 0;
            this.f8789k = 0;
            this.f8791m = 0;
        }
    }

    public static int c(int i5) {
        return (-(i5 & 1)) ^ (i5 >>> 1);
    }

    public static long d(long j5) {
        return (-(j5 & 1)) ^ (j5 >>> 1);
    }

    public static AbstractC0811h g(InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static AbstractC0811h h(InputStream inputStream, int i5) {
        if (i5 > 0) {
            return inputStream == null ? i(C0827y.f9010d) : new c(inputStream, i5);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static AbstractC0811h i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static AbstractC0811h j(byte[] bArr, int i5, int i6) {
        return k(bArr, i5, i6, false);
    }

    static AbstractC0811h k(byte[] bArr, int i5, int i6, boolean z4) {
        b bVar = new b(bArr, i5, i6, z4);
        try {
            bVar.m(i6);
            return bVar;
        } catch (InvalidProtocolBufferException e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public abstract String A() throws IOException;

    public abstract String B() throws IOException;

    public abstract int C() throws IOException;

    public abstract int D() throws IOException;

    public abstract long E() throws IOException;

    public abstract boolean F(int i5) throws IOException;

    public void G() throws IOException {
        boolean zF;
        do {
            int iC = C();
            if (iC == 0) {
                return;
            }
            b();
            this.f8771a++;
            zF = F(iC);
            this.f8771a--;
        } while (zF);
    }

    public abstract void a(int i5) throws InvalidProtocolBufferException;

    public void b() throws InvalidProtocolBufferException {
        if (this.f8771a >= this.f8772b) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public abstract int e();

    public abstract boolean f() throws IOException;

    public abstract void l(int i5);

    public abstract int m(int i5) throws InvalidProtocolBufferException;

    public abstract boolean n() throws IOException;

    public abstract AbstractC0810g o() throws IOException;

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

    private AbstractC0811h() {
        this.f8772b = f8770f;
        this.f8773c = Integer.MAX_VALUE;
        this.f8775e = false;
    }
}
