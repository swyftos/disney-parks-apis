package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sy1 extends a33 {
    public final int e;
    public final int f;

    public sy1(byte[] bArr, int i, int i2) {
        super(bArr);
        cy3.a(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // com.snap.camerakit.internal.a33, com.snap.camerakit.internal.cy3
    public final void e(byte[] bArr, int i) {
        System.arraycopy(this.d, this.e, bArr, 0, i);
    }

    @Override // com.snap.camerakit.internal.a33, com.snap.camerakit.internal.cy3
    public final byte f(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.d[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ue5.a(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.snap.camerakit.internal.a33, com.snap.camerakit.internal.cy3
    public final byte g(int i) {
        return this.d[this.e + i];
    }

    @Override // com.snap.camerakit.internal.a33
    public final int h() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.a33, com.snap.camerakit.internal.cy3
    public final int size() {
        return this.f;
    }
}
