package h6;

import com.assaabloy.seos.access.apdu.ApduCommand;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b0 {
    public byte[] a;
    private int b;
    private int c;
    private int d;

    public b0() {
        this.a = q0.f;
    }

    private void a() {
        int i;
        int i2 = this.b;
        com.google.common.base.s.y(i2 >= 0 && (i2 < (i = this.d) || (i2 == i && this.c == 0)));
    }

    public int b() {
        return ((this.d - this.b) * 8) - this.c;
    }

    public void c() {
        if (this.c == 0) {
            return;
        }
        this.c = 0;
        this.b++;
        a();
    }

    public int d() {
        com.google.common.base.s.y(this.c == 0);
        return this.b;
    }

    public int e() {
        return (this.b * 8) + this.c;
    }

    public void f(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int iMin = Math.min(8 - this.c, i2);
        int i3 = this.c;
        int i4 = (8 - i3) - iMin;
        byte[] bArr = this.a;
        int i5 = this.b;
        byte b = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        bArr[i5] = b;
        int i10 = i2 - iMin;
        bArr[i5] = (byte) (b | ((i >>> i10) << i4));
        int i11 = i5 + 1;
        while (i10 > 8) {
            this.a[i11] = (byte) (i >>> (i10 - 8));
            i10 -= 8;
            i11++;
        }
        int i12 = 8 - i10;
        byte[] bArr2 = this.a;
        byte b2 = (byte) (bArr2[i11] & ((1 << i12) - 1));
        bArr2[i11] = b2;
        bArr2[i11] = (byte) (((i & ((1 << i10) - 1)) << i12) | b2);
        r(i2);
        a();
    }

    public boolean g() {
        boolean z = (this.a[this.b] & (128 >> this.c)) != 0;
        q();
        return z;
    }

    public int h(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.c += i;
        int i3 = 0;
        while (true) {
            i2 = this.c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.c = i4;
            byte[] bArr = this.a;
            int i5 = this.b;
            this.b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.a;
        int i10 = this.b;
        int i11 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i10] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.c = 0;
            this.b = i10 + 1;
        }
        a();
        return i11;
    }

    public void i(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.a;
            int i4 = this.b;
            int i5 = i4 + 1;
            this.b = i5;
            byte b = bArr2[i4];
            int i10 = this.c;
            byte b2 = (byte) (b << i10);
            bArr[i] = b2;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i10)) | b2);
            i++;
        }
        int i11 = i2 & 7;
        if (i11 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (ApduCommand.APDU_DATA_MAX_LENGTH >> i11));
        bArr[i3] = b3;
        int i12 = this.c;
        if (i12 + i11 > 8) {
            byte[] bArr3 = this.a;
            int i13 = this.b;
            this.b = i13 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i13] & 255) << i12));
            this.c = i12 - 8;
        }
        int i14 = this.c + i11;
        this.c = i14;
        byte[] bArr4 = this.a;
        int i15 = this.b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i15]) >> (8 - i14)) << (8 - i11))) | bArr[i3]);
        if (i14 == 8) {
            this.c = 0;
            this.b = i15 + 1;
        }
        a();
    }

    public long j(int i) {
        return i <= 32 ? q0.z1(h(i)) : q0.y1(h(i - 32), h(32));
    }

    public void k(byte[] bArr, int i, int i2) {
        com.google.common.base.s.y(this.c == 0);
        System.arraycopy(this.a, this.b, bArr, i, i2);
        this.b += i2;
        a();
    }

    public String l(int i, Charset charset) {
        byte[] bArr = new byte[i];
        k(bArr, 0, i);
        return new String(bArr, charset);
    }

    public void m(c0 c0Var) {
        o(c0Var.f(), c0Var.j());
        p(c0Var.g() * 8);
    }

    public void n(byte[] bArr) {
        o(bArr, bArr.length);
    }

    public void o(byte[] bArr, int i) {
        this.a = bArr;
        this.b = 0;
        this.c = 0;
        this.d = i;
    }

    public void p(int i) {
        int i2 = i / 8;
        this.b = i2;
        this.c = i - (i2 * 8);
        a();
    }

    public void q() {
        int i = this.c + 1;
        this.c = i;
        if (i == 8) {
            this.c = 0;
            this.b++;
        }
        a();
    }

    public void r(int i) {
        int i2 = i / 8;
        int i3 = this.b + i2;
        this.b = i3;
        int i4 = this.c + (i - (i2 * 8));
        this.c = i4;
        if (i4 > 7) {
            this.b = i3 + 1;
            this.c = i4 - 8;
        }
        a();
    }

    public void s(int i) {
        com.google.common.base.s.y(this.c == 0);
        this.b += i;
        a();
    }

    public b0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public b0(byte[] bArr, int i) {
        this.a = bArr;
        this.d = i;
    }
}
