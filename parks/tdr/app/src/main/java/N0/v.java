package N0;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: ParsableByteArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f3124d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f3125e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final v5.v<Charset> f3126f = v5.v.E(u5.d.a, u5.d.c, u5.d.f, u5.d.d, u5.d.e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f3127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3129c;

    public v() {
        this.f3127a = G.f3057f;
    }

    private void W(Charset charset) {
        if (m(charset, f3124d) == '\r') {
            m(charset, f3125e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    private int d(Charset charset) {
        int i5;
        byte[] bArr;
        if (charset.equals(u5.d.c) || charset.equals(u5.d.a)) {
            i5 = 1;
        } else {
            if (!charset.equals(u5.d.f) && !charset.equals(u5.d.e) && !charset.equals(u5.d.d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i5 = 2;
        }
        int i6 = this.f3128b;
        while (true) {
            int i7 = this.f3129c;
            if (i6 >= i7 - (i5 - 1)) {
                return i7;
            }
            if ((!charset.equals(u5.d.c) && !charset.equals(u5.d.a)) || !G.E0(this.f3127a[i6])) {
                if (charset.equals(u5.d.f) || charset.equals(u5.d.d)) {
                    byte[] bArr2 = this.f3127a;
                    if (bArr2[i6] != 0 || !G.E0(bArr2[i6 + 1])) {
                        if (charset.equals(u5.d.e)) {
                            bArr = this.f3127a;
                            if (bArr[i6 + 1] != 0 || !G.E0(bArr[i6])) {
                            }
                        }
                        i6 += i5;
                    }
                } else {
                    if (charset.equals(u5.d.e)) {
                        bArr = this.f3127a;
                        if (bArr[i6 + 1] != 0) {
                            continue;
                        }
                    }
                    i6 += i5;
                }
            }
            return i6;
        }
    }

    private int i(Charset charset) {
        byte bA;
        char c5;
        int i5 = 1;
        if ((charset.equals(u5.d.c) || charset.equals(u5.d.a)) && a() >= 1) {
            bA = (byte) y5.b.a(y5.i.b(this.f3127a[this.f3128b]));
        } else {
            if ((charset.equals(u5.d.f) || charset.equals(u5.d.d)) && a() >= 2) {
                byte[] bArr = this.f3127a;
                int i6 = this.f3128b;
                c5 = y5.b.c(bArr[i6], bArr[i6 + 1]);
            } else {
                if (!charset.equals(u5.d.e) || a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f3127a;
                int i7 = this.f3128b;
                c5 = y5.b.c(bArr2[i7 + 1], bArr2[i7]);
            }
            bA = (byte) c5;
            i5 = 2;
        }
        return (y5.b.a(bA) << 16) + i5;
    }

    private char m(Charset charset, char[] cArr) {
        int i5 = i(charset);
        if (i5 == 0) {
            return (char) 0;
        }
        char c5 = (char) (i5 >> 16);
        if (!y5.b.b(cArr, c5)) {
            return (char) 0;
        }
        this.f3128b += i5 & 65535;
        return c5;
    }

    public long A() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        long j5 = (((long) bArr[i5]) & 255) << 56;
        int i7 = i5 + 2;
        this.f3128b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 48);
        int i8 = i5 + 3;
        this.f3128b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 40);
        int i9 = i5 + 4;
        this.f3128b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 32);
        int i10 = i5 + 5;
        this.f3128b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 24);
        int i11 = i5 + 6;
        this.f3128b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 16);
        int i12 = i5 + 7;
        this.f3128b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        this.f3128b = i5 + 8;
        return (((long) bArr[i12]) & 255) | j11;
    }

    public String B() {
        return n((char) 0);
    }

    public String C(int i5) {
        if (i5 == 0) {
            return "";
        }
        int i6 = this.f3128b;
        int i7 = (i6 + i5) - 1;
        String strH = G.H(this.f3127a, i6, (i7 >= this.f3129c || this.f3127a[i7] != 0) ? i5 : i5 - 1);
        this.f3128b += i5;
        return strH;
    }

    public short D() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = (bArr[i5] & 255) << 8;
        this.f3128b = i5 + 2;
        return (short) ((bArr[i6] & 255) | i7);
    }

    public String E(int i5) {
        return F(i5, u5.d.c);
    }

    public String F(int i5, Charset charset) {
        String str = new String(this.f3127a, this.f3128b, i5, charset);
        this.f3128b += i5;
        return str;
    }

    public int G() {
        return H() | (H() << 21) | (H() << 14) | (H() << 7);
    }

    public int H() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        this.f3128b = i5 + 1;
        return bArr[i5] & 255;
    }

    public int I() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = (bArr[i5] & 255) << 8;
        this.f3128b = i5 + 2;
        int i8 = (bArr[i6] & 255) | i7;
        this.f3128b = i5 + 4;
        return i8;
    }

    public long J() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        long j5 = (((long) bArr[i5]) & 255) << 24;
        int i7 = i5 + 2;
        this.f3128b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i5 + 3;
        this.f3128b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 8);
        this.f3128b = i5 + 4;
        return (((long) bArr[i8]) & 255) | j7;
    }

    public int K() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = (bArr[i5] & 255) << 16;
        int i8 = i5 + 2;
        this.f3128b = i8;
        int i9 = ((bArr[i6] & 255) << 8) | i7;
        this.f3128b = i5 + 3;
        return (bArr[i8] & 255) | i9;
    }

    public int L() {
        int iQ = q();
        if (iQ >= 0) {
            return iQ;
        }
        throw new IllegalStateException("Top bit not zero: " + iQ);
    }

    public long M() {
        long jA = A();
        if (jA >= 0) {
            return jA;
        }
        throw new IllegalStateException("Top bit not zero: " + jA);
    }

    public int N() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = (bArr[i5] & 255) << 8;
        this.f3128b = i5 + 2;
        return (bArr[i6] & 255) | i7;
    }

    public long O() {
        int i5;
        int i6;
        long j5 = this.f3127a[this.f3128b];
        int i7 = 7;
        while (true) {
            if (i7 >= 0) {
                int i8 = 1 << i7;
                if ((((long) i8) & j5) == 0) {
                    if (i7 < 6) {
                        j5 &= (long) (i8 - 1);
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
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j5);
        }
        for (i5 = 1; i5 < i6; i5++) {
            byte b5 = this.f3127a[this.f3128b + i5];
            if ((b5 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j5);
            }
            j5 = (j5 << 6) | ((long) (b5 & 63));
        }
        this.f3128b += i6;
        return j5;
    }

    public Charset P() {
        if (a() >= 3) {
            byte[] bArr = this.f3127a;
            int i5 = this.f3128b;
            if (bArr[i5] == -17 && bArr[i5 + 1] == -69 && bArr[i5 + 2] == -65) {
                this.f3128b = i5 + 3;
                return u5.d.c;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f3127a;
        int i6 = this.f3128b;
        byte b5 = bArr2[i6];
        if (b5 == -2 && bArr2[i6 + 1] == -1) {
            this.f3128b = i6 + 2;
            return u5.d.d;
        }
        if (b5 != -1 || bArr2[i6 + 1] != -2) {
            return null;
        }
        this.f3128b = i6 + 2;
        return u5.d.e;
    }

    public void Q(int i5) {
        S(b() < i5 ? new byte[i5] : this.f3127a, i5);
    }

    public void R(byte[] bArr) {
        S(bArr, bArr.length);
    }

    public void S(byte[] bArr, int i5) {
        this.f3127a = bArr;
        this.f3129c = i5;
        this.f3128b = 0;
    }

    public void T(int i5) {
        C0574a.a(i5 >= 0 && i5 <= this.f3127a.length);
        this.f3129c = i5;
    }

    public void U(int i5) {
        C0574a.a(i5 >= 0 && i5 <= this.f3129c);
        this.f3128b = i5;
    }

    public void V(int i5) {
        U(this.f3128b + i5);
    }

    public int a() {
        return this.f3129c - this.f3128b;
    }

    public int b() {
        return this.f3127a.length;
    }

    public void c(int i5) {
        if (i5 > b()) {
            this.f3127a = Arrays.copyOf(this.f3127a, i5);
        }
    }

    public byte[] e() {
        return this.f3127a;
    }

    public int f() {
        return this.f3128b;
    }

    public int g() {
        return this.f3129c;
    }

    public char h(Charset charset) {
        C0574a.b(f3126f.contains(charset), "Unsupported charset: " + charset);
        return (char) (i(charset) >> 16);
    }

    public int j() {
        return this.f3127a[this.f3128b] & 255;
    }

    public void k(u uVar, int i5) {
        l(uVar.f3120a, 0, i5);
        uVar.p(0);
    }

    public void l(byte[] bArr, int i5, int i6) {
        System.arraycopy(this.f3127a, this.f3128b, bArr, i5, i6);
        this.f3128b += i6;
    }

    public String n(char c5) {
        if (a() == 0) {
            return null;
        }
        int i5 = this.f3128b;
        while (i5 < this.f3129c && this.f3127a[i5] != c5) {
            i5++;
        }
        byte[] bArr = this.f3127a;
        int i6 = this.f3128b;
        String strH = G.H(bArr, i6, i5 - i6);
        this.f3128b = i5;
        if (i5 < this.f3129c) {
            this.f3128b = i5 + 1;
        }
        return strH;
    }

    public double o() {
        return Double.longBitsToDouble(A());
    }

    public float p() {
        return Float.intBitsToFloat(q());
    }

    public int q() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = (bArr[i5] & 255) << 24;
        int i8 = i5 + 2;
        this.f3128b = i8;
        int i9 = ((bArr[i6] & 255) << 16) | i7;
        int i10 = i5 + 3;
        this.f3128b = i10;
        int i11 = i9 | ((bArr[i8] & 255) << 8);
        this.f3128b = i5 + 4;
        return (bArr[i10] & 255) | i11;
    }

    public int r() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = ((bArr[i5] & 255) << 24) >> 8;
        int i8 = i5 + 2;
        this.f3128b = i8;
        int i9 = ((bArr[i6] & 255) << 8) | i7;
        this.f3128b = i5 + 3;
        return (bArr[i8] & 255) | i9;
    }

    public String s() {
        return t(u5.d.c);
    }

    public String t(Charset charset) {
        C0574a.b(f3126f.contains(charset), "Unsupported charset: " + charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(u5.d.a)) {
            P();
        }
        String strF = F(d(charset) - this.f3128b, charset);
        if (this.f3128b == this.f3129c) {
            return strF;
        }
        W(charset);
        return strF;
    }

    public int u() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = bArr[i5] & 255;
        int i8 = i5 + 2;
        this.f3128b = i8;
        int i9 = ((bArr[i6] & 255) << 8) | i7;
        int i10 = i5 + 3;
        this.f3128b = i10;
        int i11 = i9 | ((bArr[i8] & 255) << 16);
        this.f3128b = i5 + 4;
        return ((bArr[i10] & 255) << 24) | i11;
    }

    public long v() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        long j5 = ((long) bArr[i5]) & 255;
        int i7 = i5 + 2;
        this.f3128b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 8);
        int i8 = i5 + 3;
        this.f3128b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i5 + 4;
        this.f3128b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 24);
        int i10 = i5 + 5;
        this.f3128b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 32);
        int i11 = i5 + 6;
        this.f3128b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 40);
        int i12 = i5 + 7;
        this.f3128b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        this.f3128b = i5 + 8;
        return ((((long) bArr[i12]) & 255) << 56) | j11;
    }

    public short w() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = bArr[i5] & 255;
        this.f3128b = i5 + 2;
        return (short) (((bArr[i6] & 255) << 8) | i7);
    }

    public long x() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        long j5 = ((long) bArr[i5]) & 255;
        int i7 = i5 + 2;
        this.f3128b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 8);
        int i8 = i5 + 3;
        this.f3128b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        this.f3128b = i5 + 4;
        return ((((long) bArr[i8]) & 255) << 24) | j7;
    }

    public int y() {
        int iU = u();
        if (iU >= 0) {
            return iU;
        }
        throw new IllegalStateException("Top bit not zero: " + iU);
    }

    public int z() {
        byte[] bArr = this.f3127a;
        int i5 = this.f3128b;
        int i6 = i5 + 1;
        this.f3128b = i6;
        int i7 = bArr[i5] & 255;
        this.f3128b = i5 + 2;
        return ((bArr[i6] & 255) << 8) | i7;
    }

    public v(int i5) {
        this.f3127a = new byte[i5];
        this.f3129c = i5;
    }

    public v(byte[] bArr) {
        this.f3127a = bArr;
        this.f3129c = bArr.length;
    }

    public v(byte[] bArr, int i5) {
        this.f3127a = bArr;
        this.f3129c = i5;
    }
}
