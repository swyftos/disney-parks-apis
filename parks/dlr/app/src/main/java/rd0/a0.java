package rd0;

import com.newrelic.agent.android.api.v1.Defaults;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class a0 extends y {
    private static final int[] j = {1, 1, 1, 1, 1, 1};
    static final int[][] k = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};
    private final int[] i = new int[4];

    public static String s(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c = cArr[5];
        switch (c) {
            case '0':
            case '1':
            case Defaults.STACK_TRACE_LIMIT /* 50 */:
                sb.append(cArr, 0, 2);
                sb.append(c);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }

    private static void t(StringBuilder sb, int i) throws com.google.zxing.m {
        for (int i2 = 0; i2 <= 1; i2++) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (i == k[i2][i3]) {
                    sb.insert(0, (char) (i2 + 48));
                    sb.append((char) (i3 + 48));
                    return;
                }
            }
        }
        throw com.google.zxing.m.a();
    }

    @Override // rd0.y
    protected boolean h(String str) throws com.google.zxing.h {
        return super.h(s(str));
    }

    @Override // rd0.y
    protected int[] k(id0.a aVar, int i) throws com.google.zxing.m {
        return y.n(aVar, i, true, j);
    }

    @Override // rd0.y
    protected int l(id0.a aVar, int[] iArr, StringBuilder sb) throws com.google.zxing.m {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iK = aVar.k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < iK; i3++) {
            int iJ = y.j(aVar, iArr2, i, y.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (iJ >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        t(sb, i2);
        return i;
    }

    @Override // rd0.y
    com.google.zxing.a q() {
        return com.google.zxing.a.UPC_E;
    }
}
