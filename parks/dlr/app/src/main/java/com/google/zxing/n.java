package com.google.zxing;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class n extends j {
    private final byte[] a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    public n(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        if (z) {
            reverseHorizontal(i5, i6);
        }
    }

    private void reverseHorizontal(int i, int i2) {
        byte[] bArr = this.a;
        int i3 = (this.e * this.b) + this.d;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = (i / 2) + i3;
            int i6 = (i3 + i) - 1;
            int i7 = i3;
            while (i7 < i5) {
                byte b = bArr[i7];
                bArr[i7] = bArr[i6];
                bArr[i6] = b;
                i7++;
                i6--;
            }
            i4++;
            i3 += this.b;
        }
    }

    public int a() {
        return getHeight() / 2;
    }

    public int b() {
        return getWidth() / 2;
    }

    public int[] c() {
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int[] iArr = new int[width * height];
        byte[] bArr = this.a;
        int i = (this.e * this.b) + this.d;
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = i2 * width;
            for (int i4 = 0; i4 < width; i4++) {
                iArr[i3 + i4] = ((bArr[(i4 * 2) + i] & 255) * 65793) | (-16777216);
            }
            i += this.b * 2;
        }
        return iArr;
    }

    @Override // com.google.zxing.j
    public j crop(int i, int i2, int i3, int i4) {
        return new n(this.a, this.b, this.c, this.d + i, this.e + i2, i3, i4, false);
    }

    @Override // com.google.zxing.j
    public byte[] getMatrix() {
        int width = getWidth();
        int height = getHeight();
        int i = this.b;
        if (width == i && height == this.c) {
            return this.a;
        }
        int i2 = width * height;
        byte[] bArr = new byte[i2];
        int i3 = (this.e * i) + this.d;
        if (width == i) {
            System.arraycopy(this.a, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < height; i4++) {
            System.arraycopy(this.a, i3, bArr, i4 * width, width);
            i3 += this.b;
        }
        return bArr;
    }

    @Override // com.google.zxing.j
    public byte[] getRow(int i, byte[] bArr) {
        if (i < 0 || i >= getHeight()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i);
        }
        int width = getWidth();
        if (bArr == null || bArr.length < width) {
            bArr = new byte[width];
        }
        System.arraycopy(this.a, ((i + this.e) * this.b) + this.d, bArr, 0, width);
        return bArr;
    }

    @Override // com.google.zxing.j
    public boolean isCropSupported() {
        return true;
    }
}
