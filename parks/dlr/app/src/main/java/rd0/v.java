package rd0;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class v {
    private final int[] a = new int[4];
    private final StringBuilder b = new StringBuilder();

    v() {
    }

    private int a(id0.a aVar, int[] iArr, StringBuilder sb) throws com.google.zxing.m {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iK = aVar.k();
        int iJ = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 2 && iJ < iK; i2++) {
            int iJ2 = y.j(aVar, iArr2, iJ, y.h);
            sb.append((char) ((iJ2 % 10) + 48));
            for (int i3 : iArr2) {
                iJ += i3;
            }
            if (iJ2 >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iJ = aVar.j(aVar.i(iJ));
            }
        }
        if (sb.length() != 2) {
            throw com.google.zxing.m.a();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iJ;
        }
        throw com.google.zxing.m.a();
    }

    private static Map<com.google.zxing.s, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.s.class);
        enumMap.put(com.google.zxing.s.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    com.google.zxing.r b(int i, id0.a aVar, int[] iArr) throws com.google.zxing.m {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<com.google.zxing.s, Object> mapC = c(string);
        float f = i;
        com.google.zxing.r rVar = new com.google.zxing.r(string, null, new com.google.zxing.t[]{new com.google.zxing.t((iArr[0] + iArr[1]) / 2.0f, f), new com.google.zxing.t(iA, f)}, com.google.zxing.a.UPC_EAN_EXTENSION);
        if (mapC != null) {
            rVar.h(mapC);
        }
        return rVar;
    }
}
