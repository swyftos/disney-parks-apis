package le0;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e extends r {
    static final int[] e = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};
    private final boolean a;
    private final boolean b;
    private final StringBuilder c;
    private final int[] d;

    public e() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    private static String h(CharSequence charSequence) throws vd0.h {
        int i;
        char c;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt == '+' || cCharAt == '$' || cCharAt == '%' || cCharAt == '/') {
                i2++;
                char cCharAt2 = charSequence.charAt(i2);
                if (cCharAt != '$') {
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            if (cCharAt != '/') {
                                c = 0;
                            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i = cCharAt2 - ' ';
                            } else {
                                if (cCharAt2 != 'Z') {
                                    throw vd0.h.a();
                                }
                                c = ':';
                            }
                        } else {
                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                throw vd0.h.a();
                            }
                            i = cCharAt2 + ' ';
                        }
                    } else if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                        i = cCharAt2 - '&';
                    } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                        i = cCharAt2 - 11;
                    } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                        i = cCharAt2 + 16;
                    } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                        i = cCharAt2 + '+';
                    } else if (cCharAt2 == 'U') {
                        c = 0;
                    } else if (cCharAt2 == 'V') {
                        c = '@';
                    } else if (cCharAt2 == 'W') {
                        c = '`';
                    } else {
                        if (cCharAt2 != 'X' && cCharAt2 != 'Y' && cCharAt2 != 'Z') {
                            throw vd0.h.a();
                        }
                        c = 127;
                    }
                    sb.append(c);
                } else {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        throw vd0.h.a();
                    }
                    i = cCharAt2 - '@';
                }
                c = (char) i;
                sb.append(c);
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb.toString();
    }

    private static int[] i(ce0.a aVar, int[] iArr) throws vd0.m {
        int iM = aVar.m();
        int iK = aVar.k(0);
        int length = iArr.length;
        boolean z = false;
        int i = 0;
        int i2 = iK;
        while (iK < iM) {
            if (aVar.h(iK) != z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i != length - 1) {
                    i++;
                } else {
                    if (k(iArr) == 148 && aVar.o(Math.max(0, i2 - ((iK - i2) / 2)), i2, false)) {
                        return new int[]{i2, iK};
                    }
                    i2 += iArr[0] + iArr[1];
                    int i3 = i - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i3);
                    iArr[i3] = 0;
                    iArr[i] = 0;
                    i--;
                }
                iArr[i] = 1;
                z = !z;
            }
            iK++;
        }
        throw vd0.m.a();
    }

    private static char j(int i) throws vd0.m {
        int i2 = 0;
        while (true) {
            int[] iArr = e;
            if (i2 >= iArr.length) {
                if (i == 148) {
                    return '*';
                }
                throw vd0.m.a();
            }
            if (iArr[i2] == i) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i2);
            }
            i2++;
        }
    }

    private static int k(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (true) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 : iArr) {
                if (i3 < i2 && i3 > i) {
                    i2 = i3;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = iArr[i7];
                if (i8 > i2) {
                    i5 |= 1 << ((length - 1) - i7);
                    i4++;
                    i6 += i8;
                }
            }
            if (i4 == 3) {
                for (int i9 = 0; i9 < length && i4 > 0; i9++) {
                    int i10 = iArr[i9];
                    if (i10 > i2) {
                        i4--;
                        if (i10 * 2 >= i6) {
                            return -1;
                        }
                    }
                }
                return i5;
            }
            if (i4 <= 3) {
                return -1;
            }
            i = i2;
        }
    }

    @Override // le0.r
    public vd0.q c(int i, ce0.a aVar, Map<vd0.e, ?> map) throws vd0.h, vd0.d, vd0.m {
        int[] iArr = this.d;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.c;
        sb.setLength(0);
        int[] iArrI = i(aVar, iArr);
        int iK = aVar.k(iArrI[1]);
        int iM = aVar.m();
        while (true) {
            r.f(aVar, iK, iArr);
            int iK2 = k(iArr);
            if (iK2 < 0) {
                throw vd0.m.a();
            }
            char cJ = j(iK2);
            sb.append(cJ);
            int i2 = iK;
            for (int i3 : iArr) {
                i2 += i3;
            }
            int iK3 = aVar.k(i2);
            if (cJ == '*') {
                sb.setLength(sb.length() - 1);
                int i4 = 0;
                for (int i5 : iArr) {
                    i4 += i5;
                }
                int i6 = (iK3 - iK) - i4;
                if (iK3 != iM && i6 * 2 < i4) {
                    throw vd0.m.a();
                }
                if (this.a) {
                    int length = sb.length() - 1;
                    int iIndexOf = 0;
                    for (int i7 = 0; i7 < length; i7++) {
                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.c.charAt(i7));
                    }
                    if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                        throw vd0.d.a();
                    }
                    sb.setLength(length);
                }
                if (sb.length() == 0) {
                    throw vd0.m.a();
                }
                float f = i;
                vd0.q qVar = new vd0.q(this.b ? h(sb) : sb.toString(), null, new vd0.s[]{new vd0.s((iArrI[1] + iArrI[0]) / 2.0f, f), new vd0.s(iK + (i4 / 2.0f), f)}, vd0.a.CODE_39);
                qVar.h(vd0.r.SYMBOLOGY_IDENTIFIER, "]A0");
                return qVar;
            }
            iK = iK3;
        }
    }

    public e(boolean z) {
        this(z, false);
    }

    public e(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = new StringBuilder(20);
        this.d = new int[9];
    }
}
