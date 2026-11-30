package we0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes36.dex */
public final class j {
    public static int a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = i;
        while (i2 < length && f(charSequence.charAt(i2))) {
            i2++;
        }
        return i2 - i;
    }

    public static String b(String str, m mVar, com.google.zxing.f fVar, com.google.zxing.f fVar2, boolean z) {
        c cVar = new c();
        int iE = 0;
        g[] gVarArr = {new a(), cVar, new n(), new o(), new f(), new b()};
        h hVar = new h(str);
        hVar.n(mVar);
        hVar.l(fVar, fVar2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.r((char) 236);
            hVar.m(2);
            hVar.f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.r((char) 237);
            hVar.m(2);
            hVar.f += 7;
        }
        if (z) {
            cVar.d(hVar);
            iE = hVar.e();
            hVar.j();
        }
        while (hVar.i()) {
            gVarArr[iE].a(hVar);
            if (hVar.e() >= 0) {
                iE = hVar.e();
                hVar.j();
            }
        }
        int iA = hVar.a();
        hVar.p();
        int iA2 = hVar.g().a();
        if (iA < iA2 && iE != 0 && iE != 5 && iE != 4) {
            hVar.r((char) 254);
        }
        StringBuilder sbB = hVar.b();
        if (sbB.length() < iA2) {
            sbB.append((char) 129);
        }
        while (sbB.length() < iA2) {
            sbB.append(r(sbB.length() + 1));
        }
        return hVar.b().toString();
    }

    private static int c(float[] fArr, int[] iArr, int i, byte[] bArr) {
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    private static int d(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    static void e(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    static boolean f(char c) {
        return c >= '0' && c <= '9';
    }

    static boolean g(char c) {
        return c >= 128 && c <= 255;
    }

    static boolean h(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    static boolean i(char c) {
        return c >= ' ' && c <= '^';
    }

    static boolean j(char c) {
        if (c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    static boolean k(char c) {
        if (m(c) || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    private static boolean l(char c) {
        return false;
    }

    private static boolean m(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    static int n(CharSequence charSequence, int i, int i2) {
        int iO = o(charSequence, i, i2);
        if (i2 == 3 && iO == 3) {
            int iMin = Math.min(i + 3, charSequence.length());
            while (i < iMin) {
                if (!k(charSequence.charAt(i))) {
                    return 0;
                }
                i++;
            }
        } else if (i2 == 4 && iO == 4) {
            int iMin2 = Math.min(i + 4, charSequence.length());
            while (i < iMin2) {
                if (!i(charSequence.charAt(i))) {
                    return 0;
                }
                i++;
            }
        }
        return iO;
    }

    static int o(CharSequence charSequence, int i, int i2) {
        float[] fArr;
        float f;
        int i3;
        if (i >= charSequence.length()) {
            return i2;
        }
        float f2 = 2.0f;
        float f3 = 1.0f;
        int i4 = 5;
        int i5 = 2;
        if (i2 == 0) {
            fArr = new float[]{CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i2] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i6 = 0;
        while (true) {
            int i7 = i + i6;
            float f4 = f2;
            if (i7 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iC = c(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iD = d(bArr);
                if (iArr[0] == iC) {
                    return 0;
                }
                if (iD == 1) {
                    if (bArr[i4] > 0) {
                        return i4;
                    }
                    if (bArr[4] > 0) {
                        return 4;
                    }
                    if (bArr[i5] > 0) {
                        return i5;
                    }
                    if (bArr[3] > 0) {
                        return 3;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i7);
            i6++;
            if (f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
                f = f3;
            } else if (g(cCharAt)) {
                f = f3;
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f4;
            } else {
                f = f3;
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f;
            }
            if (h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (j(cCharAt)) {
                fArr[i5] = fArr[i5] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[i5] = fArr[i5] + 2.6666667f;
            } else {
                fArr[i5] = fArr[i5] + 1.3333334f;
            }
            if (k(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (g(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (g(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (l(cCharAt)) {
                fArr[i4] = fArr[i4] + 4.0f;
            } else {
                fArr[i4] = fArr[i4] + f;
            }
            if (i6 >= 4) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                c(fArr, iArr, Integer.MAX_VALUE, bArr);
                i3 = i5;
                if (iArr[0] < q(iArr[i4], iArr[1], iArr[i5], iArr[3], iArr[4])) {
                    return 0;
                }
                int i8 = iArr[i4];
                if (i8 < iArr[0] || i8 + 1 < p(iArr[1], iArr[i3], iArr[3], iArr[4])) {
                    return i4;
                }
                if (iArr[4] + 1 < q(iArr[i4], iArr[1], iArr[i3], iArr[3], iArr[0])) {
                    return 4;
                }
                if (iArr[i3] + 1 < q(iArr[i4], iArr[1], iArr[4], iArr[3], iArr[0])) {
                    return i3;
                }
                if (iArr[3] + 1 < q(iArr[i4], iArr[1], iArr[4], iArr[i3], iArr[0])) {
                    return 3;
                }
                if (iArr[1] + 1 >= p(iArr[0], iArr[i4], iArr[4], iArr[i3])) {
                    continue;
                } else {
                    int i9 = iArr[1];
                    int i10 = iArr[3];
                    if (i9 < i10) {
                        return 1;
                    }
                    if (i9 == i10) {
                        for (int i11 = i + i6 + 1; i11 < charSequence.length(); i11++) {
                            char cCharAt2 = charSequence.charAt(i11);
                            if (m(cCharAt2)) {
                                return 3;
                            }
                            if (!k(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            } else {
                i3 = i5;
            }
            f2 = f4;
            f3 = f;
            i4 = i4;
            i5 = i3;
        }
    }

    private static int p(int i, int i2, int i3, int i4) {
        return Math.min(i, Math.min(i2, Math.min(i3, i4)));
    }

    private static int q(int i, int i2, int i3, int i4, int i5) {
        return Math.min(p(i, i2, i3, i4), i5);
    }

    private static char r(int i) {
        int i2 = (i * 149) % 253;
        int i3 = i2 + 130;
        if (i3 > 254) {
            i3 = i2 - 124;
        }
        return (char) i3;
    }
}
