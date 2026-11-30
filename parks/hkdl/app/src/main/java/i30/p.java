package i30;

import android.graphics.Rect;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class p {
    private byte[] data;
    private int height;
    private int width;

    public p(byte[] bArr, int i, int i2) {
        this.data = bArr;
        this.width = i;
        this.height = i2;
    }

    public static byte[] e(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 - 1;
        for (int i5 = 0; i5 < i3; i5++) {
            bArr2[i4] = bArr[i5];
            i4--;
        }
        return bArr2;
    }

    public static byte[] f(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 - 1;
        for (int i5 = 0; i5 < i; i5++) {
            for (int i6 = i2 - 1; i6 >= 0; i6--) {
                bArr2[i4] = bArr[(i6 * i) + i5];
                i4--;
            }
        }
        return bArr2;
    }

    public static byte[] g(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i * i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = i2 - 1; i5 >= 0; i5--) {
                bArr2[i3] = bArr[(i5 * i) + i4];
                i3++;
            }
        }
        return bArr2;
    }

    public p a(Rect rect, int i) {
        int iWidth = rect.width() / i;
        int iHeight = rect.height() / i;
        int i2 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        if (i == 1) {
            int i3 = (i2 * this.width) + rect.left;
            for (int i4 = 0; i4 < iHeight; i4++) {
                System.arraycopy(this.data, i3, bArr, i4 * iWidth, iWidth);
                i3 += this.width;
            }
        } else {
            int i5 = (i2 * this.width) + rect.left;
            for (int i6 = 0; i6 < iHeight; i6++) {
                int i7 = i6 * iWidth;
                int i8 = i5;
                for (int i9 = 0; i9 < iWidth; i9++) {
                    bArr[i7] = this.data[i8];
                    i8 += i;
                    i7++;
                }
                i5 += this.width * i;
            }
        }
        return new p(bArr, iWidth, iHeight);
    }

    public byte[] b() {
        return this.data;
    }

    public int c() {
        return this.height;
    }

    public int d() {
        return this.width;
    }

    public p h(int i) {
        if (i == 90) {
            return new p(g(this.data, this.width, this.height), this.height, this.width);
        }
        if (i != 180) {
            return i != 270 ? this : new p(f(this.data, this.width, this.height), this.height, this.width);
        }
        return new p(e(this.data, this.width, this.height), this.width, this.height);
    }
}
