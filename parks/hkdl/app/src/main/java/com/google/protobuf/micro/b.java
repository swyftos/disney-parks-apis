package com.google.protobuf.micro;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b {
    private final byte[] a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int i;
    private int h = Integer.MAX_VALUE;
    private int j = 64;
    private int k = 67108864;
    private final InputStream e = null;

    private b(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i2 + i;
        this.d = i;
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static b d(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }

    private void x() {
        int i = this.b + this.c;
        this.b = i;
        int i2 = this.g + i;
        int i3 = this.h;
        if (i2 <= i3) {
            this.c = 0;
            return;
        }
        int i4 = i2 - i3;
        this.c = i4;
        this.b = i - i4;
    }

    private boolean y(boolean z) throws IOException {
        int i = this.d;
        int i2 = this.b;
        if (i < i2) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i3 = this.g + i2;
        if (i3 == this.h) {
            if (z) {
                throw d.h();
            }
            return false;
        }
        this.g = i3;
        this.d = 0;
        InputStream inputStream = this.e;
        int i4 = inputStream == null ? -1 : inputStream.read(this.a);
        this.b = i4;
        if (i4 == 0 || i4 < -1) {
            throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.b + "\nThe InputStream implementation is buggy.");
        }
        if (i4 == -1) {
            this.b = 0;
            if (z) {
                throw d.h();
            }
            return false;
        }
        x();
        int i5 = this.g + this.b + this.c;
        if (i5 > this.k || i5 < 0) {
            throw d.g();
        }
        return true;
    }

    public void A() throws IOException {
        int iU;
        do {
            iU = u();
            if (iU == 0) {
                return;
            }
        } while (z(iU));
    }

    public void B(int i) throws IOException {
        if (i < 0) {
            throw d.e();
        }
        int i2 = this.g;
        int i3 = this.d;
        int i4 = i2 + i3 + i;
        int i5 = this.h;
        if (i4 > i5) {
            B((i5 - i2) - i3);
            throw d.h();
        }
        int i6 = this.b;
        int i7 = i6 - i3;
        if (i <= i7) {
            this.d = i3 + i;
            return;
        }
        this.g = i2 + i6;
        this.d = 0;
        this.b = 0;
        while (i7 < i) {
            InputStream inputStream = this.e;
            int iSkip = inputStream == null ? -1 : (int) inputStream.skip(i - i7);
            if (iSkip <= 0) {
                throw d.h();
            }
            i7 += iSkip;
            this.g += iSkip;
        }
    }

    public void a(int i) throws d {
        if (this.f != i) {
            throw d.a();
        }
    }

    public boolean c() throws IOException {
        return this.d == this.b && !y(false);
    }

    public void e(int i) {
        this.h = i;
        x();
    }

    public int f(int i) throws d {
        if (i < 0) {
            throw d.e();
        }
        int i2 = i + this.g + this.d;
        int i3 = this.h;
        if (i2 > i3) {
            throw d.h();
        }
        this.h = i2;
        x();
        return i3;
    }

    public boolean g() throws IOException {
        return q() != 0;
    }

    public a h() throws IOException {
        int iQ = q();
        int i = this.b;
        int i2 = this.d;
        if (iQ > i - i2 || iQ <= 0) {
            return a.a(n(iQ));
        }
        a aVarB = a.b(this.a, i2, iQ);
        this.d += iQ;
        return aVarB;
    }

    public double i() throws IOException {
        return Double.longBitsToDouble(p());
    }

    public int j() throws IOException {
        return q();
    }

    public long k() throws IOException {
        return r();
    }

    public void l(e eVar) throws IOException {
        int iQ = q();
        if (this.i >= this.j) {
            throw d.f();
        }
        int iF = f(iQ);
        this.i++;
        eVar.mergeFrom(this);
        a(0);
        this.i--;
        e(iF);
    }

    public byte m() throws IOException {
        if (this.d == this.b) {
            y(true);
        }
        byte[] bArr = this.a;
        int i = this.d;
        this.d = i + 1;
        return bArr[i];
    }

    public byte[] n(int i) throws IOException {
        if (i < 0) {
            throw d.e();
        }
        int i2 = this.g;
        int i3 = this.d;
        int i4 = i2 + i3 + i;
        int i5 = this.h;
        if (i4 > i5) {
            B((i5 - i2) - i3);
            throw d.h();
        }
        int i6 = this.b;
        int length = i6 - i3;
        if (i <= length) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.a, i3, bArr, 0, i);
            this.d += i;
            return bArr;
        }
        if (i >= 4096) {
            this.g = i2 + i6;
            this.d = 0;
            this.b = 0;
            int i7 = i - length;
            Vector vector = new Vector();
            while (i7 > 0) {
                int iMin = Math.min(i7, 4096);
                byte[] bArr2 = new byte[iMin];
                int i8 = 0;
                while (i8 < iMin) {
                    InputStream inputStream = this.e;
                    int i9 = inputStream == null ? -1 : inputStream.read(bArr2, i8, iMin - i8);
                    if (i9 == -1) {
                        throw d.h();
                    }
                    this.g += i9;
                    i8 += i9;
                }
                i7 -= iMin;
                vector.addElement(bArr2);
            }
            byte[] bArr3 = new byte[i];
            System.arraycopy(this.a, i3, bArr3, 0, length);
            for (int i10 = 0; i10 < vector.size(); i10++) {
                byte[] bArr4 = (byte[]) vector.elementAt(i10);
                System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
                length += bArr4.length;
            }
            return bArr3;
        }
        byte[] bArr5 = new byte[i];
        System.arraycopy(this.a, i3, bArr5, 0, length);
        this.d = this.b;
        y(true);
        while (true) {
            int i11 = i - length;
            int i12 = this.b;
            if (i11 <= i12) {
                System.arraycopy(this.a, 0, bArr5, length, i11);
                this.d = i11;
                return bArr5;
            }
            System.arraycopy(this.a, 0, bArr5, length, i12);
            int i13 = this.b;
            length += i13;
            this.d = i13;
            y(true);
        }
    }

    public int o() throws IOException {
        byte bM = m();
        byte bM2 = m();
        byte bM3 = m();
        return ((m() & 255) << 24) | (bM & 255) | ((bM2 & 255) << 8) | ((bM3 & 255) << 16);
    }

    public long p() throws IOException {
        byte bM = m();
        return ((((long) m()) & 255) << 8) | (((long) bM) & 255) | ((((long) m()) & 255) << 16) | ((((long) m()) & 255) << 24) | ((((long) m()) & 255) << 32) | ((((long) m()) & 255) << 40) | ((((long) m()) & 255) << 48) | ((((long) m()) & 255) << 56);
    }

    public int q() throws IOException {
        int i;
        byte bM = m();
        if (bM >= 0) {
            return bM;
        }
        int i2 = bM & 127;
        byte bM2 = m();
        if (bM2 >= 0) {
            i = bM2 << 7;
        } else {
            i2 |= (bM2 & 127) << 7;
            byte bM3 = m();
            if (bM3 >= 0) {
                i = bM3 << 14;
            } else {
                i2 |= (bM3 & 127) << 14;
                byte bM4 = m();
                if (bM4 < 0) {
                    int i3 = i2 | ((bM4 & 127) << 21);
                    byte bM5 = m();
                    int i4 = i3 | (bM5 << 28);
                    if (bM5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (m() < 0) {
                            }
                        }
                        throw d.d();
                    }
                    return i4;
                }
                i = bM4 << 21;
            }
        }
        return i | i2;
    }

    public long r() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bM = m();
            j |= ((long) (bM & 127)) << i;
            if ((bM & 128) == 0) {
                return j;
            }
        }
        throw d.d();
    }

    public int s() throws IOException {
        return b(q());
    }

    public String t() throws IOException {
        int iQ = q();
        int i = this.b;
        int i2 = this.d;
        if (iQ > i - i2 || iQ <= 0) {
            return new String(n(iQ), "UTF-8");
        }
        String str = new String(this.a, i2, iQ, "UTF-8");
        this.d += iQ;
        return str;
    }

    public int u() throws IOException {
        if (c()) {
            this.f = 0;
            return 0;
        }
        int iQ = q();
        this.f = iQ;
        if (iQ != 0) {
            return iQ;
        }
        throw d.b();
    }

    public int v() throws IOException {
        return q();
    }

    public long w() throws IOException {
        return r();
    }

    public boolean z(int i) throws IOException {
        int iB = f.b(i);
        if (iB == 0) {
            j();
            return true;
        }
        if (iB == 1) {
            p();
            return true;
        }
        if (iB == 2) {
            B(q());
            return true;
        }
        if (iB == 3) {
            A();
            a(f.c(f.a(i), 4));
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw d.c();
        }
        o();
        return true;
    }
}
