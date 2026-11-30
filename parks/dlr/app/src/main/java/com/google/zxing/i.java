package com.google.zxing;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class i extends j {
    private final j a;

    public i(j jVar) {
        super(jVar.getWidth(), jVar.getHeight());
        this.a = jVar;
    }

    @Override // com.google.zxing.j
    public j crop(int i, int i2, int i3, int i4) {
        return new i(this.a.crop(i, i2, i3, i4));
    }

    @Override // com.google.zxing.j
    public byte[] getMatrix() {
        byte[] matrix = this.a.getMatrix();
        int width = getWidth() * getHeight();
        byte[] bArr = new byte[width];
        for (int i = 0; i < width; i++) {
            bArr[i] = (byte) (255 - (matrix[i] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.j
    public byte[] getRow(int i, byte[] bArr) {
        byte[] row = this.a.getRow(i, bArr);
        int width = getWidth();
        for (int i2 = 0; i2 < width; i2++) {
            row[i2] = (byte) (255 - (row[i2] & 255));
        }
        return row;
    }

    @Override // com.google.zxing.j
    public j invert() {
        return this.a;
    }

    @Override // com.google.zxing.j
    public boolean isCropSupported() {
        return this.a.isCropSupported();
    }

    @Override // com.google.zxing.j
    public boolean isRotateSupported() {
        return this.a.isRotateSupported();
    }

    @Override // com.google.zxing.j
    public j rotateCounterClockwise() {
        return new i(this.a.rotateCounterClockwise());
    }

    @Override // com.google.zxing.j
    public j rotateCounterClockwise45() {
        return new i(this.a.rotateCounterClockwise45());
    }
}
