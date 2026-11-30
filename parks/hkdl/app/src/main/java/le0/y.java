package le0;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class y extends r {
    static final int[] d = {1, 1, 1};
    static final int[] e = {1, 1, 1, 1, 1};
    static final int[] f = {1, 1, 1, 1, 1, 1};
    static final int[][] g;
    static final int[][] h;
    private final StringBuilder a = new StringBuilder(20);
    private final x b = new x();
    private final m c = new m();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        g = iArr;
        int[][] iArr2 = new int[20][];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = g[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            h[i] = iArr4;
        }
    }

    protected y() {
    }

    static boolean i(CharSequence charSequence) throws vd0.h {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return r(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    static int j(ce0.a aVar, int[] iArr, int i, int[][] iArr2) throws vd0.m {
        r.f(aVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fE = r.e(iArr, iArr2[i3], 0.7f);
            if (fE < f2) {
                i2 = i3;
                f2 = fE;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw vd0.m.a();
    }

    static int[] n(ce0.a aVar, int i, boolean z, int[] iArr) throws vd0.m {
        return o(aVar, i, z, iArr, new int[iArr.length]);
    }

    private static int[] o(ce0.a aVar, int i, boolean z, int[] iArr, int[] iArr2) throws vd0.m {
        int iM = aVar.m();
        int iL = z ? aVar.l(i) : aVar.k(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = iL;
        while (iL < iM) {
            if (aVar.h(iL) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (r.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, iL};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            iL++;
        }
        throw vd0.m.a();
    }

    static int[] p(ce0.a aVar) throws vd0.m {
        int[] iArr = new int[d.length];
        int[] iArrO = null;
        boolean zO = false;
        int i = 0;
        while (!zO) {
            int[] iArr2 = d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrO = o(aVar, i, false, iArr2, iArr);
            int i2 = iArrO[0];
            int i3 = iArrO[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                zO = aVar.o(i4, i2, false);
            }
            i = i3;
        }
        return iArrO;
    }

    static int r(CharSequence charSequence) throws vd0.h {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw vd0.h.a();
            }
            i += iCharAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw vd0.h.a();
            }
            i3 += iCharAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // le0.r
    public vd0.q c(int i, ce0.a aVar, Map<vd0.e, ?> map) throws vd0.h, vd0.d, vd0.m {
        return m(i, aVar, p(aVar), map);
    }

    boolean h(String str) throws vd0.h {
        return i(str);
    }

    int[] k(ce0.a aVar, int i) throws vd0.m {
        return n(aVar, i, false, d);
    }

    protected abstract int l(ce0.a aVar, int[] iArr, StringBuilder sb) throws vd0.m;

    public vd0.q m(int i, ce0.a aVar, int[] iArr, Map<vd0.e, ?> map) throws vd0.h, vd0.d, vd0.m {
        int length;
        String strC;
        vd0.t tVar = map == null ? null : (vd0.t) map.get(vd0.e.NEED_RESULT_POINT_CALLBACK);
        if (tVar != null) {
            tVar.a(new vd0.s((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int iL = l(aVar, iArr, sb);
        if (tVar != null) {
            tVar.a(new vd0.s(iL, i));
        }
        int[] iArrK = k(aVar, iL);
        if (tVar != null) {
            tVar.a(new vd0.s((iArrK[0] + iArrK[1]) / 2.0f, i));
        }
        int i2 = iArrK[1];
        int i3 = (i2 - iArrK[0]) + i2;
        if (i3 >= aVar.m() || !aVar.o(i2, i3, false)) {
            throw vd0.m.a();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw vd0.h.a();
        }
        if (!h(string)) {
            throw vd0.d.a();
        }
        float f2 = (iArr[1] + iArr[0]) / 2.0f;
        float f3 = (iArrK[1] + iArrK[0]) / 2.0f;
        vd0.a aVarQ = q();
        float f4 = i;
        vd0.q qVar = new vd0.q(string, null, new vd0.s[]{new vd0.s(f2, f4), new vd0.s(f3, f4)}, aVarQ);
        try {
            vd0.q qVarA = this.b.a(i, aVar, iArrK[1]);
            qVar.h(vd0.r.UPC_EAN_EXTENSION, qVarA.f());
            qVar.g(qVarA.d());
            qVar.a(qVarA.e());
            length = qVarA.f().length();
        } catch (vd0.p unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(vd0.e.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    throw vd0.m.a();
                }
                if (length == iArr2[i4]) {
                    break;
                }
                i4++;
            }
        }
        if ((aVarQ == vd0.a.EAN_13 || aVarQ == vd0.a.UPC_A) && (strC = this.c.c(string)) != null) {
            qVar.h(vd0.r.POSSIBLE_COUNTRY, strC);
        }
        int i5 = aVarQ == vd0.a.EAN_8 ? 4 : 0;
        qVar.h(vd0.r.SYMBOLOGY_IDENTIFIER, "]E" + i5);
        return qVar;
    }

    abstract vd0.a q();
}
