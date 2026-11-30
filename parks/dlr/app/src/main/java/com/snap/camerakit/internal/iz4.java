package com.snap.camerakit.internal;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iz4 extends yn3 {
    public final transient byte[][] e;
    public final transient int[] f;

    public iz4(byte[][] bArr, int[] iArr) {
        super(yn3.d.a);
        this.e = bArr;
        this.f = iArr;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final byte a(int i) {
        ya1.a(this.f[this.e.length - 1], i, 1L);
        int iA = z01.a(this, i);
        int i2 = iA == 0 ? 0 : this.f[iA - 1];
        int[] iArr = this.f;
        byte[][] bArr = this.e;
        return bArr[iA][(i - i2) + iArr[bArr.length + iA]];
    }

    @Override // com.snap.camerakit.internal.yn3
    public final yn3 c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = this.e.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(this.e[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        vc0.d(bArrDigest);
        return new yn3(bArrDigest);
    }

    @Override // com.snap.camerakit.internal.yn3
    public final String d() {
        throw null;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final void e(ox3 ox3Var, int i) {
        vc0.j(ox3Var, "buffer");
        int iA = z01.a(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int i3 = iA == 0 ? 0 : this.f[iA - 1];
            int[] iArr = this.f;
            int i4 = iArr[iA] - i3;
            int i5 = iArr[this.e.length + iA];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            kd4 kd4Var = new kd4(this.e[iA], i6, i6 + iMin, true, false);
            kd4 kd4Var2 = ox3Var.a;
            if (kd4Var2 == null) {
                kd4Var.g = kd4Var;
                kd4Var.f = kd4Var;
                ox3Var.a = kd4Var;
            } else {
                kd4 kd4Var3 = kd4Var2.g;
                vc0.d(kd4Var3);
                kd4Var3.b(kd4Var);
            }
            i2 += iMin;
            iA++;
        }
        ox3Var.b += (long) i;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yn3)) {
            return false;
        }
        yn3 yn3Var = (yn3) obj;
        return yn3Var.h() == h() && g(h(), yn3Var);
    }

    @Override // com.snap.camerakit.internal.yn3
    public final boolean f(int i, int i2, int i3, byte[] bArr) {
        vc0.j(bArr, "other");
        if (i >= 0 && i <= h() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iA = z01.a(this, i);
            while (i < i4) {
                int i5 = iA == 0 ? 0 : this.f[iA - 1];
                int[] iArr = this.f;
                int i6 = iArr[iA] - i5;
                int i7 = iArr[this.e.length + iA];
                int iMin = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr2 = this.e[iA];
                vc0.j(bArr2, "a");
                for (int i9 = 0; i9 < iMin; i9++) {
                    if (bArr2[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                iA++;
            }
            return true;
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final boolean g(int i, yn3 yn3Var) {
        vc0.j(yn3Var, "other");
        if (h() - i >= 0) {
            int iA = z01.a(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = iA == 0 ? 0 : this.f[iA - 1];
                int[] iArr = this.f;
                int i5 = iArr[iA] - i4;
                int i6 = iArr[this.e.length + iA];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (yn3Var.f(i3, (i2 - i4) + i6, iMin, this.e[iA])) {
                    i3 += iMin;
                    i2 += iMin;
                    iA++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final int h() {
        return this.f[this.e.length - 1];
    }

    @Override // com.snap.camerakit.internal.yn3
    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int length = this.e.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr = this.e[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.b = i3;
        return i3;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final String i() {
        return new yn3(l()).i();
    }

    @Override // com.snap.camerakit.internal.yn3
    public final byte[] j() {
        return l();
    }

    @Override // com.snap.camerakit.internal.yn3
    public final yn3 k() {
        return new yn3(l()).k();
    }

    @Override // com.snap.camerakit.internal.yn3
    public final byte[] l() {
        byte[] bArr = new byte[h()];
        int length = this.e.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.f;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            byte[] bArr2 = this.e[i];
            int i6 = i5 - i3;
            vc0.j(bArr2, "<this>");
            System.arraycopy(bArr2, i4, bArr, i2, (i4 + i6) - i4);
            i2 += i6;
            i++;
            i3 = i5;
        }
        return bArr;
    }

    @Override // com.snap.camerakit.internal.yn3
    public final String toString() {
        return new yn3(l()).toString();
    }
}
