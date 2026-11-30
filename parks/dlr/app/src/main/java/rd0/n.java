package rd0;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class n extends r {
    private static final int[] b = {6, 8, 10, 12, 14};
    private static final int[] c = {1, 1, 1, 1};
    private static final int[][] d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    private static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    private int a = -1;

    private static int h(int[] iArr) throws com.google.zxing.m {
        int length = e.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float fE = r.e(iArr, e[i2], 0.5f);
            if (fE < f) {
                i = i2;
                f = fE;
            } else if (fE == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw com.google.zxing.m.a();
    }

    private int[] i(id0.a aVar) throws com.google.zxing.m {
        int[] iArrL;
        aVar.p();
        try {
            int iM = m(aVar);
            try {
                iArrL = l(aVar, iM, d[0]);
            } catch (com.google.zxing.m unused) {
                iArrL = l(aVar, iM, d[1]);
            }
            n(aVar, iArrL[0]);
            int i = iArrL[0];
            iArrL[0] = aVar.k() - iArrL[1];
            iArrL[1] = aVar.k() - i;
            aVar.p();
            return iArrL;
        } catch (Throwable th) {
            aVar.p();
            throw th;
        }
    }

    private static void j(id0.a aVar, int i, int i2, StringBuilder sb) throws com.google.zxing.m {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            r.f(aVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (h(iArr2) + 48));
            sb.append((char) (h(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    private int[] k(id0.a aVar) throws com.google.zxing.m {
        int[] iArrL = l(aVar, m(aVar), c);
        int i = iArrL[1];
        int i2 = iArrL[0];
        this.a = (i - i2) / 4;
        n(aVar, i2);
        return iArrL;
    }

    private static int[] l(id0.a aVar, int i, int[] iArr) throws com.google.zxing.m {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iK = aVar.k();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < iK) {
            if (aVar.g(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else {
                    if (r.e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i2, i};
                    }
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw com.google.zxing.m.a();
    }

    private static int m(id0.a aVar) throws com.google.zxing.m {
        int iK = aVar.k();
        int i = aVar.i(0);
        if (i != iK) {
            return i;
        }
        throw com.google.zxing.m.a();
    }

    private void n(id0.a aVar, int i) throws com.google.zxing.m {
        int iMin = Math.min(this.a * 10, i);
        for (int i2 = i - 1; iMin > 0 && i2 >= 0 && !aVar.g(i2); i2--) {
            iMin--;
        }
        if (iMin != 0) {
            throw com.google.zxing.m.a();
        }
    }

    @Override // rd0.r
    public com.google.zxing.r c(int i, id0.a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.h {
        boolean z;
        int[] iArrK = k(aVar);
        int[] iArrI = i(aVar);
        StringBuilder sb = new StringBuilder(20);
        j(aVar, iArrK[1], iArrI[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(com.google.zxing.e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (!z) {
            throw com.google.zxing.h.a();
        }
        float f = i;
        com.google.zxing.r rVar = new com.google.zxing.r(string, null, new com.google.zxing.t[]{new com.google.zxing.t(iArrK[1], f), new com.google.zxing.t(iArrI[0], f)}, com.google.zxing.a.ITF);
        rVar.i(com.google.zxing.s.SYMBOLOGY_IDENTIFIER, "]I0");
        return rVar;
    }
}
