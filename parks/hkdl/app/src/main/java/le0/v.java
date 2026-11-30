package le0;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class v {
    private final int[] a = new int[4];
    private final StringBuilder b = new StringBuilder();

    v() {
    }

    private int a(ce0.a aVar, int[] iArr, StringBuilder sb) throws vd0.m {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM = aVar.m();
        int iL = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 2 && iL < iM; i2++) {
            int iJ = y.j(aVar, iArr2, iL, y.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iL += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iL = aVar.l(aVar.k(iL));
            }
        }
        if (sb.length() != 2) {
            throw vd0.m.a();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iL;
        }
        throw vd0.m.a();
    }

    private static Map<vd0.r, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(vd0.r.class);
        enumMap.put(vd0.r.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    vd0.q b(int i, ce0.a aVar, int[] iArr) throws vd0.m {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<vd0.r, Object> mapC = c(string);
        float f = i;
        vd0.q qVar = new vd0.q(string, null, new vd0.s[]{new vd0.s((iArr[0] + iArr[1]) / 2.0f, f), new vd0.s(iA, f)}, vd0.a.UPC_EAN_EXTENSION);
        if (mapC != null) {
            qVar.g(mapC);
        }
        return qVar;
    }
}
