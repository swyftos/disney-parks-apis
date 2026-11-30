package z5;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f24762d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f24763e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.common.collect.p0<Charset> f24764f = com.google.common.collect.p0.B(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f24765g = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f24766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24768c;

    public e0() {
        this.f24766a = t0.f24896f;
    }

    private static int c(int i6, int i7, int i8, int i9) {
        byte b7 = (byte) i8;
        return com.google.common.primitives.g.j((byte) 0, com.google.common.primitives.k.a(((i6 & 7) << 2) | ((i7 & 48) >> 4)), com.google.common.primitives.k.a(((((byte) i7) & 15) << 4) | ((b7 & 60) >> 2)), com.google.common.primitives.k.a(((b7 & 3) << 6) | (((byte) i9) & 63)));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    private int e(Charset charset) {
        int i6;
        byte[] bArr;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i6 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i6 = 2;
        }
        int i7 = this.f24767b;
        while (true) {
            int i8 = this.f24768c;
            if (i7 >= i8 - (i6 - 1)) {
                return i8;
            }
            if ((!charset.equals(StandardCharsets.UTF_8) && !charset.equals(StandardCharsets.US_ASCII)) || !t0.L0(this.f24766a[i7])) {
                if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    byte[] bArr2 = this.f24766a;
                    if (bArr2[i7] != 0 || !t0.L0(bArr2[i7 + 1])) {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr = this.f24766a;
                            if (bArr[i7 + 1] != 0 || !t0.L0(bArr[i7])) {
                            }
                        }
                        i7 += i6;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr = this.f24766a;
                        if (bArr[i7 + 1] != 0) {
                            continue;
                        }
                    }
                    i7 += i6;
                }
            }
            return i7;
        }
    }

    private static int h(Charset charset) {
        com.google.common.base.p.l(f24764f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private static boolean i(byte b7) {
        return (b7 & 192) == 128;
    }

    private void i0(Charset charset) {
        if (v(charset, f24762d) == '\r') {
            v(charset, f24763e);
        }
    }

    private void k(int i6) {
        if (!f24765g.get() || a() >= i6) {
            return;
        }
        throw new IndexOutOfBoundsException("bytesNeeded= " + i6 + ", bytesLeft=" + a());
    }

    private char m(ByteOrder byteOrder, int i6) {
        k(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f24766a;
            int i7 = this.f24767b;
            return com.google.common.primitives.c.c(bArr[i7 + i6], bArr[i7 + i6 + 1]);
        }
        byte[] bArr2 = this.f24766a;
        int i8 = this.f24767b;
        return com.google.common.primitives.c.c(bArr2[i8 + i6 + 1], bArr2[i8 + i6]);
    }

    private int o(Charset charset) {
        int codePoint;
        com.google.common.base.p.l(f24764f.contains(charset), "Unsupported charset: %s", charset);
        if (a() < h(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f24767b + ", limit=" + this.f24768c);
        }
        byte b7 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b8 = this.f24766a[this.f24767b];
            if ((b8 & 128) != 0) {
                return 0;
            }
            codePoint = com.google.common.primitives.k.b(b8);
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte bS = s();
            if (bS == 1) {
                codePoint = com.google.common.primitives.k.b(this.f24766a[this.f24767b]);
            } else if (bS == 2) {
                byte[] bArr = this.f24766a;
                int i6 = this.f24767b;
                codePoint = c(0, 0, bArr[i6], bArr[i6 + 1]);
            } else if (bS == 3) {
                byte[] bArr2 = this.f24766a;
                int i7 = this.f24767b;
                codePoint = c(0, bArr2[i7] & 15, bArr2[i7 + 1], bArr2[i7 + 2]);
            } else {
                if (bS != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f24766a;
                int i8 = this.f24767b;
                codePoint = c(bArr3[i8], bArr3[i8 + 1], bArr3[i8 + 2], bArr3[i8 + 3]);
            }
            b7 = bS;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM = m(byteOrder, 0);
            if (!Character.isHighSurrogate(cM) || a() < 4) {
                codePoint = cM;
                b7 = 2;
            } else {
                codePoint = Character.toCodePoint(cM, m(byteOrder, 2));
                b7 = 4;
            }
        }
        return (codePoint << 8) | b7;
    }

    private byte s() {
        byte b7 = this.f24766a[this.f24767b];
        if ((b7 & 128) == 0) {
            return (byte) 1;
        }
        if ((b7 & 224) == 192 && a() >= 2 && i(this.f24766a[this.f24767b + 1])) {
            return (byte) 2;
        }
        if ((this.f24766a[this.f24767b] & 240) == 224 && a() >= 3 && i(this.f24766a[this.f24767b + 1]) && i(this.f24766a[this.f24767b + 2])) {
            return (byte) 3;
        }
        return ((this.f24766a[this.f24767b] & 248) == 240 && a() >= 4 && i(this.f24766a[this.f24767b + 1]) && i(this.f24766a[this.f24767b + 2]) && i(this.f24766a[this.f24767b + 3])) ? (byte) 4 : (byte) 0;
    }

    private char v(Charset charset, char[] cArr) {
        int iO;
        if (a() < h(charset) || (iO = o(charset)) == 0) {
            return (char) 0;
        }
        int iA = com.google.common.primitives.l.a(iO >>> 8);
        if (Character.isSupplementaryCodePoint(iA)) {
            return (char) 0;
        }
        char cA = com.google.common.primitives.c.a(iA);
        if (!com.google.common.primitives.c.b(cArr, cA)) {
            return (char) 0;
        }
        this.f24767b += com.google.common.primitives.g.e(iO & 255);
        return cA;
    }

    public int A() {
        k(3);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = ((bArr[i6] & 255) << 24) >> 8;
        int i9 = i6 + 2;
        this.f24767b = i9;
        int i10 = ((bArr[i7] & 255) << 8) | i8;
        this.f24767b = i6 + 3;
        return (bArr[i9] & 255) | i10;
    }

    public String B() {
        return C(StandardCharsets.UTF_8);
    }

    public String C(Charset charset) {
        com.google.common.base.p.l(f24764f.contains(charset), "Unsupported charset: %s", charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            a0();
        }
        String strO = O(e(charset) - this.f24767b, charset);
        if (this.f24767b == this.f24768c) {
            return strO;
        }
        i0(charset);
        return strO;
    }

    public int D() {
        k(4);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = bArr[i6] & 255;
        int i9 = i6 + 2;
        this.f24767b = i9;
        int i10 = ((bArr[i7] & 255) << 8) | i8;
        int i11 = i6 + 3;
        this.f24767b = i11;
        int i12 = i10 | ((bArr[i9] & 255) << 16);
        this.f24767b = i6 + 4;
        return ((bArr[i11] & 255) << 24) | i12;
    }

    public long E() {
        k(8);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        long j6 = ((long) bArr[i6]) & 255;
        int i8 = i6 + 2;
        this.f24767b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 8);
        int i9 = i6 + 3;
        this.f24767b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 16);
        int i10 = i6 + 4;
        this.f24767b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 24);
        int i11 = i6 + 5;
        this.f24767b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 32);
        int i12 = i6 + 6;
        this.f24767b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 40);
        int i13 = i6 + 7;
        this.f24767b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 48);
        this.f24767b = i6 + 8;
        return ((((long) bArr[i13]) & 255) << 56) | j12;
    }

    public short F() {
        k(2);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = bArr[i6] & 255;
        this.f24767b = i6 + 2;
        return (short) (((bArr[i7] & 255) << 8) | i8);
    }

    public long G() {
        k(4);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        long j6 = ((long) bArr[i6]) & 255;
        int i8 = i6 + 2;
        this.f24767b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 8);
        int i9 = i6 + 3;
        this.f24767b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 16);
        this.f24767b = i6 + 4;
        return ((((long) bArr[i9]) & 255) << 24) | j8;
    }

    public int H() {
        int iD = D();
        if (iD >= 0) {
            return iD;
        }
        throw new IllegalStateException("Top bit not zero: " + iD);
    }

    public int I() {
        k(2);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = bArr[i6] & 255;
        this.f24767b = i6 + 2;
        return ((bArr[i7] & 255) << 8) | i8;
    }

    public long J() {
        k(8);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        long j6 = (((long) bArr[i6]) & 255) << 56;
        int i8 = i6 + 2;
        this.f24767b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 48);
        int i9 = i6 + 3;
        this.f24767b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 40);
        int i10 = i6 + 4;
        this.f24767b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 32);
        int i11 = i6 + 5;
        this.f24767b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 24);
        int i12 = i6 + 6;
        this.f24767b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i6 + 7;
        this.f24767b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f24767b = i6 + 8;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public String K() {
        return w((char) 0);
    }

    public String L(int i6) {
        k(i6);
        if (i6 == 0) {
            return "";
        }
        int i7 = this.f24767b;
        int i8 = (i7 + i6) - 1;
        String strI = t0.I(this.f24766a, i7, (i8 >= this.f24768c || this.f24766a[i8] != 0) ? i6 : i6 - 1);
        this.f24767b += i6;
        return strI;
    }

    public short M() {
        k(2);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = (bArr[i6] & 255) << 8;
        this.f24767b = i6 + 2;
        return (short) ((bArr[i7] & 255) | i8);
    }

    public String N(int i6) {
        return O(i6, StandardCharsets.UTF_8);
    }

    public String O(int i6, Charset charset) {
        k(i6);
        String str = new String(this.f24766a, this.f24767b, i6, charset);
        this.f24767b += i6;
        return str;
    }

    public int P() {
        return Q() | (Q() << 21) | (Q() << 14) | (Q() << 7);
    }

    public int Q() {
        k(1);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        this.f24767b = i6 + 1;
        return bArr[i6] & 255;
    }

    public int R() {
        k(4);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = (bArr[i6] & 255) << 8;
        this.f24767b = i6 + 2;
        int i9 = (bArr[i7] & 255) | i8;
        this.f24767b = i6 + 4;
        return i9;
    }

    public long S() {
        k(4);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        long j6 = (((long) bArr[i6]) & 255) << 24;
        int i8 = i6 + 2;
        this.f24767b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i6 + 3;
        this.f24767b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 8);
        this.f24767b = i6 + 4;
        return (((long) bArr[i9]) & 255) | j8;
    }

    public int T() {
        k(3);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = (bArr[i6] & 255) << 16;
        int i9 = i6 + 2;
        this.f24767b = i9;
        int i10 = ((bArr[i7] & 255) << 8) | i8;
        this.f24767b = i6 + 3;
        return (bArr[i9] & 255) | i10;
    }

    public int U() {
        int iZ = z();
        if (iZ >= 0) {
            return iZ;
        }
        throw new IllegalStateException("Top bit not zero: " + iZ);
    }

    public int V() {
        return com.google.common.primitives.g.e(W());
    }

    public long W() {
        long j6 = 0;
        for (int i6 = 0; i6 < 9; i6++) {
            if (this.f24767b == this.f24768c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jQ = Q();
            j6 |= (127 & jQ) << (i6 * 7);
            if ((jQ & 128) == 0) {
                return j6;
            }
        }
        return j6;
    }

    public long X() {
        long J = J();
        if (J >= 0) {
            return J;
        }
        throw new IllegalStateException("Top bit not zero: " + J);
    }

    public int Y() {
        k(2);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = (bArr[i6] & 255) << 8;
        this.f24767b = i6 + 2;
        return (bArr[i7] & 255) | i8;
    }

    public long Z() {
        int i6;
        k(1);
        long j6 = this.f24766a[this.f24767b];
        int i7 = 7;
        while (true) {
            if (i7 >= 0) {
                int i8 = 1 << i7;
                if ((((long) i8) & j6) == 0) {
                    if (i7 < 6) {
                        j6 &= (long) (i8 - 1);
                        i6 = 7 - i7;
                        break;
                    }
                    if (i7 == 7) {
                        i6 = 1;
                        break;
                    }
                } else {
                    i7--;
                }
            }
            i6 = 0;
            break;
        }
        if (i6 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j6);
        }
        k(i6);
        for (int i9 = 1; i9 < i6; i9++) {
            byte b7 = this.f24766a[this.f24767b + i9];
            if ((b7 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j6);
            }
            j6 = (j6 << 6) | ((long) (b7 & 63));
        }
        this.f24767b += i6;
        return j6;
    }

    public int a() {
        return Math.max(this.f24768c - this.f24767b, 0);
    }

    public Charset a0() {
        if (a() >= 3) {
            byte[] bArr = this.f24766a;
            int i6 = this.f24767b;
            if (bArr[i6] == -17 && bArr[i6 + 1] == -69 && bArr[i6 + 2] == -65) {
                this.f24767b = i6 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f24766a;
        int i7 = this.f24767b;
        byte b7 = bArr2[i7];
        if (b7 == -2 && bArr2[i7 + 1] == -1) {
            this.f24767b = i7 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b7 != -1 || bArr2[i7 + 1] != -2) {
            return null;
        }
        this.f24767b = i7 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public int b() {
        return this.f24766a.length;
    }

    public void b0(int i6) {
        d0(b() < i6 ? new byte[i6] : this.f24766a, i6);
    }

    public void c0(byte[] bArr) {
        d0(bArr, bArr.length);
    }

    public void d(int i6) {
        if (i6 > b()) {
            this.f24766a = Arrays.copyOf(this.f24766a, i6);
        }
    }

    public void d0(byte[] bArr, int i6) {
        this.f24766a = bArr;
        this.f24768c = i6;
        this.f24767b = 0;
    }

    public void e0(int i6) {
        com.google.common.base.p.d(i6 >= 0 && i6 <= this.f24766a.length);
        this.f24768c = i6;
    }

    public byte[] f() {
        return this.f24766a;
    }

    public void f0(int i6) {
        com.google.common.base.p.d(i6 >= 0 && i6 <= this.f24768c);
        this.f24767b = i6;
    }

    public int g() {
        return this.f24767b;
    }

    public void g0(int i6) {
        f0(this.f24767b + i6);
    }

    public void h0() {
        while ((Q() & 128) != 0) {
        }
    }

    public int j() {
        return this.f24768c;
    }

    public char l() {
        return m(ByteOrder.BIG_ENDIAN, 0);
    }

    public int n(Charset charset) {
        int iO = o(charset);
        if (iO != 0) {
            return com.google.common.primitives.g.e(iO >>> 8);
        }
        return 1114112;
    }

    public int p() {
        if (a() >= 4) {
            int iZ = z();
            this.f24767b -= 4;
            return iZ;
        }
        throw new IndexOutOfBoundsException("position=" + this.f24767b + ", limit=" + this.f24768c);
    }

    public int q() {
        k(1);
        return this.f24766a[this.f24767b] & 255;
    }

    public int r() {
        if (a() >= 3) {
            int iT = T();
            this.f24767b -= 3;
            return iT;
        }
        throw new IndexOutOfBoundsException("position=" + this.f24767b + ", limit=" + this.f24768c);
    }

    public void t(d0 d0Var, int i6) {
        u(d0Var.f24749a, 0, i6);
        d0Var.p(0);
    }

    public void u(byte[] bArr, int i6, int i7) {
        k(i7);
        System.arraycopy(this.f24766a, this.f24767b, bArr, i6, i7);
        this.f24767b += i7;
    }

    public String w(char c7) {
        if (a() == 0) {
            return null;
        }
        int i6 = this.f24767b;
        while (i6 < this.f24768c && this.f24766a[i6] != c7) {
            i6++;
        }
        byte[] bArr = this.f24766a;
        int i7 = this.f24767b;
        String strI = t0.I(bArr, i7, i6 - i7);
        this.f24767b = i6;
        if (i6 < this.f24768c) {
            this.f24767b = i6 + 1;
        }
        return strI;
    }

    public double x() {
        return Double.longBitsToDouble(J());
    }

    public float y() {
        return Float.intBitsToFloat(z());
    }

    public int z() {
        k(4);
        byte[] bArr = this.f24766a;
        int i6 = this.f24767b;
        int i7 = i6 + 1;
        this.f24767b = i7;
        int i8 = (bArr[i6] & 255) << 24;
        int i9 = i6 + 2;
        this.f24767b = i9;
        int i10 = ((bArr[i7] & 255) << 16) | i8;
        int i11 = i6 + 3;
        this.f24767b = i11;
        int i12 = i10 | ((bArr[i9] & 255) << 8);
        this.f24767b = i6 + 4;
        return (bArr[i11] & 255) | i12;
    }

    public e0(int i6) {
        this.f24766a = new byte[i6];
        this.f24768c = i6;
    }

    public e0(byte[] bArr) {
        this.f24766a = bArr;
        this.f24768c = bArr.length;
    }

    public e0(byte[] bArr, int i6) {
        this.f24766a = bArr;
        this.f24768c = i6;
    }
}
