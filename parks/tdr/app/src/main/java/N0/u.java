package N0;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: ParsableBitArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3123d;

    public u() {
        this.f3120a = G.f3057f;
    }

    private void a() {
        int i5;
        int i6 = this.f3121b;
        C0574a.g(i6 >= 0 && (i6 < (i5 = this.f3123d) || (i6 == i5 && this.f3122c == 0)));
    }

    public int b() {
        return ((this.f3123d - this.f3121b) * 8) - this.f3122c;
    }

    public void c() {
        if (this.f3122c == 0) {
            return;
        }
        this.f3122c = 0;
        this.f3121b++;
        a();
    }

    public int d() {
        C0574a.g(this.f3122c == 0);
        return this.f3121b;
    }

    public int e() {
        return (this.f3121b * 8) + this.f3122c;
    }

    public void f(int i5, int i6) {
        if (i6 < 32) {
            i5 &= (1 << i6) - 1;
        }
        int iMin = Math.min(8 - this.f3122c, i6);
        int i7 = this.f3122c;
        int i8 = (8 - i7) - iMin;
        byte[] bArr = this.f3120a;
        int i9 = this.f3121b;
        byte b5 = (byte) (((65280 >> i7) | ((1 << i8) - 1)) & bArr[i9]);
        bArr[i9] = b5;
        int i10 = i6 - iMin;
        bArr[i9] = (byte) (b5 | ((i5 >>> i10) << i8));
        int i11 = i9 + 1;
        while (i10 > 8) {
            this.f3120a[i11] = (byte) (i5 >>> (i10 - 8));
            i10 -= 8;
            i11++;
        }
        int i12 = 8 - i10;
        byte[] bArr2 = this.f3120a;
        byte b6 = (byte) (bArr2[i11] & ((1 << i12) - 1));
        bArr2[i11] = b6;
        bArr2[i11] = (byte) (((i5 & ((1 << i10) - 1)) << i12) | b6);
        r(i6);
        a();
    }

    public boolean g() {
        boolean z4 = (this.f3120a[this.f3121b] & (128 >> this.f3122c)) != 0;
        q();
        return z4;
    }

    public int h(int i5) {
        int i6;
        if (i5 == 0) {
            return 0;
        }
        this.f3122c += i5;
        int i7 = 0;
        while (true) {
            i6 = this.f3122c;
            if (i6 <= 8) {
                break;
            }
            int i8 = i6 - 8;
            this.f3122c = i8;
            byte[] bArr = this.f3120a;
            int i9 = this.f3121b;
            this.f3121b = i9 + 1;
            i7 |= (bArr[i9] & 255) << i8;
        }
        byte[] bArr2 = this.f3120a;
        int i10 = this.f3121b;
        int i11 = ((-1) >>> (32 - i5)) & (i7 | ((bArr2[i10] & 255) >> (8 - i6)));
        if (i6 == 8) {
            this.f3122c = 0;
            this.f3121b = i10 + 1;
        }
        a();
        return i11;
    }

    public void i(byte[] bArr, int i5, int i6) {
        int i7 = (i6 >> 3) + i5;
        while (i5 < i7) {
            byte[] bArr2 = this.f3120a;
            int i8 = this.f3121b;
            int i9 = i8 + 1;
            this.f3121b = i9;
            byte b5 = bArr2[i8];
            int i10 = this.f3122c;
            byte b6 = (byte) (b5 << i10);
            bArr[i5] = b6;
            bArr[i5] = (byte) (((255 & bArr2[i9]) >> (8 - i10)) | b6);
            i5++;
        }
        int i11 = i6 & 7;
        if (i11 == 0) {
            return;
        }
        byte b7 = (byte) (bArr[i7] & (255 >> i11));
        bArr[i7] = b7;
        int i12 = this.f3122c;
        if (i12 + i11 > 8) {
            byte[] bArr3 = this.f3120a;
            int i13 = this.f3121b;
            this.f3121b = i13 + 1;
            bArr[i7] = (byte) (b7 | ((bArr3[i13] & 255) << i12));
            this.f3122c = i12 - 8;
        }
        int i14 = this.f3122c + i11;
        this.f3122c = i14;
        byte[] bArr4 = this.f3120a;
        int i15 = this.f3121b;
        bArr[i7] = (byte) (((byte) (((255 & bArr4[i15]) >> (8 - i14)) << (8 - i11))) | bArr[i7]);
        if (i14 == 8) {
            this.f3122c = 0;
            this.f3121b = i15 + 1;
        }
        a();
    }

    public long j(int i5) {
        return i5 <= 32 ? G.g1(h(i5)) : G.f1(h(i5 - 32), h(32));
    }

    public void k(byte[] bArr, int i5, int i6) {
        C0574a.g(this.f3122c == 0);
        System.arraycopy(this.f3120a, this.f3121b, bArr, i5, i6);
        this.f3121b += i6;
        a();
    }

    public String l(int i5, Charset charset) {
        byte[] bArr = new byte[i5];
        k(bArr, 0, i5);
        return new String(bArr, charset);
    }

    public void m(v vVar) {
        o(vVar.e(), vVar.g());
        p(vVar.f() * 8);
    }

    public void n(byte[] bArr) {
        o(bArr, bArr.length);
    }

    public void o(byte[] bArr, int i5) {
        this.f3120a = bArr;
        this.f3121b = 0;
        this.f3122c = 0;
        this.f3123d = i5;
    }

    public void p(int i5) {
        int i6 = i5 / 8;
        this.f3121b = i6;
        this.f3122c = i5 - (i6 * 8);
        a();
    }

    public void q() {
        int i5 = this.f3122c + 1;
        this.f3122c = i5;
        if (i5 == 8) {
            this.f3122c = 0;
            this.f3121b++;
        }
        a();
    }

    public void r(int i5) {
        int i6 = i5 / 8;
        int i7 = this.f3121b + i6;
        this.f3121b = i7;
        int i8 = this.f3122c + (i5 - (i6 * 8));
        this.f3122c = i8;
        if (i8 > 7) {
            this.f3121b = i7 + 1;
            this.f3122c = i8 - 8;
        }
        a();
    }

    public void s(int i5) {
        C0574a.g(this.f3122c == 0);
        this.f3121b += i5;
        a();
    }

    public u(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public u(byte[] bArr, int i5) {
        this.f3120a = bArr;
        this.f3123d = i5;
    }
}
