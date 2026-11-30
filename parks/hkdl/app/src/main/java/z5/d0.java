package z5;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24752d;

    public d0() {
        this.f24749a = t0.f24896f;
    }

    private void a() {
        int i6;
        int i7 = this.f24750b;
        com.google.common.base.p.y(i7 >= 0 && (i7 < (i6 = this.f24752d) || (i7 == i6 && this.f24751c == 0)));
    }

    public int b() {
        return ((this.f24752d - this.f24750b) * 8) - this.f24751c;
    }

    public void c() {
        if (this.f24751c == 0) {
            return;
        }
        this.f24751c = 0;
        this.f24750b++;
        a();
    }

    public int d() {
        com.google.common.base.p.y(this.f24751c == 0);
        return this.f24750b;
    }

    public int e() {
        return (this.f24750b * 8) + this.f24751c;
    }

    public void f(int i6, int i7) {
        if (i7 < 32) {
            i6 &= (1 << i7) - 1;
        }
        int iMin = Math.min(8 - this.f24751c, i7);
        int i8 = this.f24751c;
        int i9 = (8 - i8) - iMin;
        byte[] bArr = this.f24749a;
        int i10 = this.f24750b;
        byte b7 = (byte) (((65280 >> i8) | ((1 << i9) - 1)) & bArr[i10]);
        bArr[i10] = b7;
        int i11 = i7 - iMin;
        bArr[i10] = (byte) (b7 | ((i6 >>> i11) << i9));
        int i12 = i10 + 1;
        while (i11 > 8) {
            this.f24749a[i12] = (byte) (i6 >>> (i11 - 8));
            i11 -= 8;
            i12++;
        }
        int i13 = 8 - i11;
        byte[] bArr2 = this.f24749a;
        byte b8 = (byte) (bArr2[i12] & ((1 << i13) - 1));
        bArr2[i12] = b8;
        bArr2[i12] = (byte) (((i6 & ((1 << i11) - 1)) << i13) | b8);
        r(i7);
        a();
    }

    public boolean g() {
        boolean z6 = (this.f24749a[this.f24750b] & (128 >> this.f24751c)) != 0;
        q();
        return z6;
    }

    public int h(int i6) {
        int i7;
        if (i6 == 0) {
            return 0;
        }
        this.f24751c += i6;
        int i8 = 0;
        while (true) {
            i7 = this.f24751c;
            if (i7 <= 8) {
                break;
            }
            int i9 = i7 - 8;
            this.f24751c = i9;
            byte[] bArr = this.f24749a;
            int i10 = this.f24750b;
            this.f24750b = i10 + 1;
            i8 |= (bArr[i10] & 255) << i9;
        }
        byte[] bArr2 = this.f24749a;
        int i11 = this.f24750b;
        int i12 = ((-1) >>> (32 - i6)) & (i8 | ((bArr2[i11] & 255) >> (8 - i7)));
        if (i7 == 8) {
            this.f24751c = 0;
            this.f24750b = i11 + 1;
        }
        a();
        return i12;
    }

    public void i(byte[] bArr, int i6, int i7) {
        int i8 = (i7 >> 3) + i6;
        while (i6 < i8) {
            byte[] bArr2 = this.f24749a;
            int i9 = this.f24750b;
            int i10 = i9 + 1;
            this.f24750b = i10;
            byte b7 = bArr2[i9];
            int i11 = this.f24751c;
            byte b8 = (byte) (b7 << i11);
            bArr[i6] = b8;
            bArr[i6] = (byte) (((255 & bArr2[i10]) >> (8 - i11)) | b8);
            i6++;
        }
        int i12 = i7 & 7;
        if (i12 == 0) {
            return;
        }
        byte b9 = (byte) (bArr[i8] & (255 >> i12));
        bArr[i8] = b9;
        int i13 = this.f24751c;
        if (i13 + i12 > 8) {
            byte[] bArr3 = this.f24749a;
            int i14 = this.f24750b;
            this.f24750b = i14 + 1;
            bArr[i8] = (byte) (b9 | ((bArr3[i14] & 255) << i13));
            this.f24751c = i13 - 8;
        }
        int i15 = this.f24751c + i12;
        this.f24751c = i15;
        byte[] bArr4 = this.f24749a;
        int i16 = this.f24750b;
        bArr[i8] = (byte) (((byte) (((255 & bArr4[i16]) >> (8 - i15)) << (8 - i12))) | bArr[i8]);
        if (i15 == 8) {
            this.f24751c = 0;
            this.f24750b = i16 + 1;
        }
        a();
    }

    public long j(int i6) {
        return i6 <= 32 ? t0.D1(h(i6)) : t0.C1(h(i6 - 32), h(32));
    }

    public void k(byte[] bArr, int i6, int i7) {
        com.google.common.base.p.y(this.f24751c == 0);
        System.arraycopy(this.f24749a, this.f24750b, bArr, i6, i7);
        this.f24750b += i7;
        a();
    }

    public String l(int i6, Charset charset) {
        byte[] bArr = new byte[i6];
        k(bArr, 0, i6);
        return new String(bArr, charset);
    }

    public void m(e0 e0Var) {
        o(e0Var.f(), e0Var.j());
        p(e0Var.g() * 8);
    }

    public void n(byte[] bArr) {
        o(bArr, bArr.length);
    }

    public void o(byte[] bArr, int i6) {
        this.f24749a = bArr;
        this.f24750b = 0;
        this.f24751c = 0;
        this.f24752d = i6;
    }

    public void p(int i6) {
        int i7 = i6 / 8;
        this.f24750b = i7;
        this.f24751c = i6 - (i7 * 8);
        a();
    }

    public void q() {
        int i6 = this.f24751c + 1;
        this.f24751c = i6;
        if (i6 == 8) {
            this.f24751c = 0;
            this.f24750b++;
        }
        a();
    }

    public void r(int i6) {
        int i7 = i6 / 8;
        int i8 = this.f24750b + i7;
        this.f24750b = i8;
        int i9 = this.f24751c + (i6 - (i7 * 8));
        this.f24751c = i9;
        if (i9 > 7) {
            this.f24750b = i8 + 1;
            this.f24751c = i9 - 8;
        }
        a();
    }

    public void s(int i6) {
        com.google.common.base.p.y(this.f24751c == 0);
        this.f24750b += i6;
        a();
    }

    public d0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public d0(byte[] bArr, int i6) {
        this.f24749a = bArr;
        this.f24752d = i6;
    }
}
