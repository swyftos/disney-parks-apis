package com.snap.camerakit.internal;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class a33 extends dt2 {
    public final byte[] d;

    public a33(byte[] bArr) {
        bArr.getClass();
        this.d = bArr;
    }

    @Override // com.snap.camerakit.internal.cy3
    public final String d(Charset charset) {
        return new String(this.d, h(), size(), charset);
    }

    @Override // com.snap.camerakit.internal.cy3
    public void e(byte[] bArr, int i) {
        System.arraycopy(this.d, 0, bArr, 0, i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cy3) || size() != ((cy3) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof a33)) {
            return obj.equals(this);
        }
        a33 a33Var = (a33) obj;
        int i = this.a;
        int i2 = a33Var.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > a33Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > a33Var.size()) {
            StringBuilder sbA = k71.a("Ran off end of other: 0, ", size, ", ");
            sbA.append(a33Var.size());
            throw new IllegalArgumentException(sbA.toString());
        }
        byte[] bArr = this.d;
        byte[] bArr2 = a33Var.d;
        int iH = h() + size;
        int iH2 = h();
        int iH3 = a33Var.h();
        while (iH2 < iH) {
            if (bArr[iH2] != bArr2[iH3]) {
                return false;
            }
            iH2++;
            iH3++;
        }
        return true;
    }

    @Override // com.snap.camerakit.internal.cy3
    public byte f(int i) {
        return this.d[i];
    }

    @Override // com.snap.camerakit.internal.cy3
    public byte g(int i) {
        return this.d[i];
    }

    public int h() {
        return 0;
    }

    @Override // com.snap.camerakit.internal.cy3
    public int size() {
        return this.d.length;
    }
}
