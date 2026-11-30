package rd0;

import com.looksery.sdk.touch.Gestures;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class a extends r {
    static final char[] d = "0123456789-$:/.+ABCD".toCharArray();
    static final int[] e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    private static final char[] f = {'A', 'B', 'C', 'D'};
    private final StringBuilder a = new StringBuilder(20);
    private int[] b = new int[80];
    private int c = 0;

    static boolean h(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    private void i(int i) {
        int[] iArr = this.b;
        int i2 = this.c;
        iArr[i2] = i;
        int i3 = i2 + 1;
        this.c = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.b = iArr2;
        }
    }

    private int j() throws com.google.zxing.m {
        for (int i = 1; i < this.c; i += 2) {
            int iL = l(i);
            if (iL != -1 && h(f, d[iL])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.b[i3];
                }
                if (i == 1 || this.b[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw com.google.zxing.m.a();
    }

    private void k(id0.a aVar) throws com.google.zxing.m {
        int i = 0;
        this.c = 0;
        int iJ = aVar.j(0);
        int iK = aVar.k();
        if (iJ >= iK) {
            throw com.google.zxing.m.a();
        }
        boolean z = true;
        while (iJ < iK) {
            if (aVar.g(iJ) != z) {
                i++;
            } else {
                i(i);
                z = !z;
                i = 1;
            }
            iJ++;
        }
        i(i);
    }

    private int l(int i) {
        int i2 = i + 7;
        if (i2 >= this.c) {
            return -1;
        }
        int[] iArr = this.b;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = Integer.MAX_VALUE;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = Gestures.TYPE_LONG_PRESS;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            i14 >>= 1;
            if (iArr[i + i16] > ((i16 & 1) == 0 ? i9 : i13)) {
                i15 |= i14;
            }
        }
        while (true) {
            int[] iArr2 = e;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }

    private void m(int i) throws com.google.zxing.m {
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.a.length() - 1;
        int i2 = i;
        int i3 = 0;
        while (true) {
            if (i3 > length) {
                break;
            }
            int i4 = e[this.a.charAt(i3)];
            for (int i5 = 6; i5 >= 0; i5--) {
                int i6 = (i5 & 1) + ((i4 & 1) * 2);
                iArr[i6] = iArr[i6] + this.b[i2 + i5];
                iArr2[i6] = iArr2[i6] + 1;
                i4 >>= 1;
            }
            i2 += 8;
            i3++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i7 = 0; i7 < 2; i7++) {
            fArr2[i7] = 0.0f;
            int i8 = i7 + 2;
            float f2 = iArr[i7] / iArr2[i7];
            int i9 = iArr[i8];
            int i10 = iArr2[i8];
            float f3 = (f2 + (i9 / i10)) / 2.0f;
            fArr2[i8] = f3;
            fArr[i7] = f3;
            fArr[i8] = ((i9 * 2.0f) + 1.5f) / i10;
        }
        int i11 = i;
        for (int i12 = 0; i12 <= length; i12++) {
            int i13 = e[this.a.charAt(i12)];
            for (int i14 = 6; i14 >= 0; i14--) {
                int i15 = (i14 & 1) + ((i13 & 1) * 2);
                float f4 = this.b[i11 + i14];
                if (f4 < fArr2[i15] || f4 > fArr[i15]) {
                    throw com.google.zxing.m.a();
                }
                i13 >>= 1;
            }
            i11 += 8;
        }
    }

    @Override // rd0.r
    public com.google.zxing.r c(int i, id0.a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m {
        int i2;
        Arrays.fill(this.b, 0);
        k(aVar);
        int iJ = j();
        this.a.setLength(0);
        int i3 = iJ;
        while (true) {
            int iL = l(i3);
            if (iL == -1) {
                throw com.google.zxing.m.a();
            }
            this.a.append((char) iL);
            i2 = i3 + 8;
            if ((this.a.length() > 1 && h(f, d[iL])) || i2 >= this.c) {
                break;
            }
            i3 = i2;
        }
        int i4 = i3 + 7;
        int i5 = this.b[i4];
        int i6 = 0;
        for (int i7 = -8; i7 < -1; i7++) {
            i6 += this.b[i2 + i7];
        }
        if (i2 < this.c && i5 < i6 / 2) {
            throw com.google.zxing.m.a();
        }
        m(iJ);
        for (int i8 = 0; i8 < this.a.length(); i8++) {
            StringBuilder sb = this.a;
            sb.setCharAt(i8, d[sb.charAt(i8)]);
        }
        char cCharAt = this.a.charAt(0);
        char[] cArr = f;
        if (!h(cArr, cCharAt)) {
            throw com.google.zxing.m.a();
        }
        StringBuilder sb2 = this.a;
        if (!h(cArr, sb2.charAt(sb2.length() - 1))) {
            throw com.google.zxing.m.a();
        }
        if (this.a.length() <= 3) {
            throw com.google.zxing.m.a();
        }
        if (map == null || !map.containsKey(com.google.zxing.e.RETURN_CODABAR_START_END)) {
            StringBuilder sb3 = this.a;
            sb3.deleteCharAt(sb3.length() - 1);
            this.a.deleteCharAt(0);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < iJ; i10++) {
            i9 += this.b[i10];
        }
        float f2 = i9;
        while (iJ < i4) {
            i9 += this.b[iJ];
            iJ++;
        }
        float f3 = i;
        com.google.zxing.r rVar = new com.google.zxing.r(this.a.toString(), null, new com.google.zxing.t[]{new com.google.zxing.t(f2, f3), new com.google.zxing.t(i9, f3)}, com.google.zxing.a.CODABAR);
        rVar.i(com.google.zxing.s.SYMBOLOGY_IDENTIFIER, "]F0");
        return rVar;
    }
}
