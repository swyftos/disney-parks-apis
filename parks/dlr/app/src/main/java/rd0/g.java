package rd0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class g extends r {
    private static final char[] c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
    static final int[] d;
    static final int e;
    private final StringBuilder a = new StringBuilder(20);
    private final int[] b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        d = iArr;
        e = iArr[47];
    }

    private static void h(CharSequence charSequence) throws com.google.zxing.d {
        int length = charSequence.length();
        i(charSequence, length - 2, 20);
        i(charSequence, length - 1, 15);
    }

    private static void i(CharSequence charSequence, int i, int i2) throws com.google.zxing.d {
        int iIndexOf = 0;
        int i3 = 1;
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i4)) * i3;
            i3++;
            if (i3 > i2) {
                i3 = 1;
            }
        }
        if (charSequence.charAt(i) != c[iIndexOf % 47]) {
            throw com.google.zxing.d.a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    private static String j(CharSequence charSequence) throws com.google.zxing.h {
        int i;
        char c2;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i2 >= length - 1) {
                    throw com.google.zxing.h.a();
                }
                i2++;
                char cCharAt2 = charSequence.charAt(i2);
                switch (cCharAt) {
                    case 'a':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw com.google.zxing.h.a();
                        }
                        i = cCharAt2 - '@';
                        c2 = (char) i;
                        sb.append(c2);
                        break;
                    case 'b':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i = cCharAt2 - 11;
                        } else if (cCharAt2 < 'K' || cCharAt2 > 'O') {
                            if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                i = cCharAt2 + '+';
                            } else if (cCharAt2 == 'U') {
                                c2 = 0;
                            } else if (cCharAt2 == 'V') {
                                c2 = '@';
                            } else if (cCharAt2 == 'W') {
                                c2 = '`';
                            } else {
                                if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                    throw com.google.zxing.h.a();
                                }
                                c2 = 127;
                            }
                            sb.append(c2);
                        } else {
                            i = cCharAt2 + 16;
                        }
                        c2 = (char) i;
                        sb.append(c2);
                        break;
                    case 'c':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i = cCharAt2 - ' ';
                            c2 = (char) i;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw com.google.zxing.h.a();
                            }
                            c2 = ':';
                        }
                        sb.append(c2);
                        break;
                    case ComposeSessionReplayConstants.Defaults.DEFAULT_PLACEHOLDER_SIZE /* 100 */:
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw com.google.zxing.h.a();
                        }
                        i = cCharAt2 + SafeJsonPrimitive.NULL_CHAR;
                        c2 = (char) i;
                        sb.append(c2);
                        break;
                    default:
                        c2 = 0;
                        sb.append(c2);
                        break;
                }
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb.toString();
    }

    private int[] k(id0.a aVar) throws com.google.zxing.m {
        int iK = aVar.k();
        int i = aVar.i(0);
        Arrays.fill(this.b, 0);
        int[] iArr = this.b;
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        int i3 = i;
        while (i < iK) {
            if (aVar.g(i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (m(iArr) == e) {
                        return new int[]{i3, i};
                    }
                    i3 += iArr[0] + iArr[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i4);
                    iArr[i4] = 0;
                    iArr[i2] = 0;
                    i2--;
                }
                iArr[i2] = 1;
                z = !z;
            }
            i++;
        }
        throw com.google.zxing.m.a();
    }

    private static char l(int i) throws com.google.zxing.m {
        int i2 = 0;
        while (true) {
            int[] iArr = d;
            if (i2 >= iArr.length) {
                throw com.google.zxing.m.a();
            }
            if (iArr[i2] == i) {
                return c[i2];
            }
            i2++;
        }
    }

    private static int m(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int iRound = Math.round((iArr[i4] * 9.0f) / i);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i4 & 1) == 0) {
                for (int i5 = 0; i5 < iRound; i5++) {
                    i3 = (i3 << 1) | 1;
                }
            } else {
                i3 <<= iRound;
            }
        }
        return i3;
    }

    @Override // rd0.r
    public com.google.zxing.r c(int i, id0.a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.d, com.google.zxing.h {
        int[] iArrK = k(aVar);
        int i2 = aVar.i(iArrK[1]);
        int iK = aVar.k();
        int[] iArr = this.b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.a;
        sb.setLength(0);
        while (true) {
            r.f(aVar, i2, iArr);
            int iM = m(iArr);
            if (iM < 0) {
                throw com.google.zxing.m.a();
            }
            char cL = l(iM);
            sb.append(cL);
            int i3 = i2;
            for (int i4 : iArr) {
                i3 += i4;
            }
            int i5 = aVar.i(i3);
            if (cL == '*') {
                sb.deleteCharAt(sb.length() - 1);
                int i6 = 0;
                for (int i7 : iArr) {
                    i6 += i7;
                }
                if (i5 == iK || !aVar.g(i5)) {
                    throw com.google.zxing.m.a();
                }
                if (sb.length() < 2) {
                    throw com.google.zxing.m.a();
                }
                h(sb);
                sb.setLength(sb.length() - 2);
                float f = i;
                com.google.zxing.r rVar = new com.google.zxing.r(j(sb), null, new com.google.zxing.t[]{new com.google.zxing.t((iArrK[1] + iArrK[0]) / 2.0f, f), new com.google.zxing.t(i2 + (i6 / 2.0f), f)}, com.google.zxing.a.CODE_93);
                rVar.i(com.google.zxing.s.SYMBOLOGY_IDENTIFIER, "]G0");
                return rVar;
            }
            i2 = i5;
        }
    }
}
