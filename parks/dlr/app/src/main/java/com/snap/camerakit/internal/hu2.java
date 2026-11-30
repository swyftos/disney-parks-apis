package com.snap.camerakit.internal;

import java.io.EOFException;
import java.util.ArrayList;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hu2 {
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d A[LOOP:2: B:97:0x0117->B:99:0x011d, LOOP_END] */
    public static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) throws EOFException {
        byte b;
        int i4;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 32) != 0 ? false : z3;
        boolean z8 = (i3 & 64) != 0 ? false : z4;
        vc0.j(str, "<this>");
        int iCharCount = i5;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i6 = 43;
            int i7 = 32;
            byte b2 = -1;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z8) || rn.m(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && ((i4 = iCharCount + 2) >= length || str.charAt(iCharCount) != '%' || bf3.a(str.charAt(iCharCount + 1)) == -1 || bf3.a(str.charAt(i4)) == -1)))) || (iCodePointAt == 43 && z7)))) {
                ox3 ox3Var = new ox3();
                ox3Var.u(str, i5, iCharCount);
                ox3 ox3Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (z5 && (iCodePointAt2 == 9 || iCodePointAt2 == 10 || iCodePointAt2 == 12 || iCodePointAt2 == 13)) {
                        b = b2;
                    } else if (iCodePointAt2 == i6 && z7) {
                        String str3 = z5 ? "+" : "%2B";
                        ox3Var.u(str3, 0, str3.length());
                        b = -1;
                    } else if (iCodePointAt2 < i7 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && !z8) || rn.m(str2, (char) iCodePointAt2))) {
                        b = -1;
                        if (ox3Var2 == null) {
                            ox3Var2 = new ox3();
                        }
                        ox3Var2.A0(iCodePointAt2);
                        while (!ox3Var2.J0()) {
                            byte bK0 = ox3Var2.K0();
                            int i8 = bK0 & UByte.MAX_VALUE;
                            ox3Var.b0(37);
                            char[] cArr = g43.k;
                            ox3Var.b0(cArr[(i8 >> 4) & 15]);
                            ox3Var.b0(cArr[bK0 & 15]);
                        }
                    } else {
                        if (iCodePointAt2 != 37) {
                            b = -1;
                        } else {
                            if (!z5) {
                                b = -1;
                            } else if (z6) {
                                int i9 = iCharCount + 2;
                                if (i9 >= length || str.charAt(iCharCount) != '%') {
                                    b = -1;
                                } else {
                                    b = -1;
                                    if (bf3.a(str.charAt(iCharCount + 1)) == -1 || bf3.a(str.charAt(i9)) == -1) {
                                    }
                                }
                            } else {
                                b = -1;
                            }
                            if (ox3Var2 == null) {
                                ox3Var2 = new ox3();
                            }
                            ox3Var2.A0(iCodePointAt2);
                            while (!ox3Var2.J0()) {
                                byte bK1 = ox3Var2.K0();
                                int i10 = bK1 & UByte.MAX_VALUE;
                                ox3Var.b0(37);
                                char[] cArr2 = g43.k;
                                ox3Var.b0(cArr2[(i10 >> 4) & 15]);
                                ox3Var.b0(cArr2[bK1 & 15]);
                            }
                        }
                        ox3Var.A0(iCodePointAt2);
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    b2 = b;
                    i6 = 43;
                    i7 = 32;
                }
                return ox3Var.w(ox3Var.b, hn0.a);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i5, length);
        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String b(String str, int i, int i2, boolean z, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        vc0.j(str, "<this>");
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                ox3 ox3Var = new ox3();
                ox3Var.u(str, i, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iA = bf3.a(str.charAt(iCharCount + 1));
                        int iA2 = bf3.a(str.charAt(i4));
                        if (iA == -1 || iA2 == -1) {
                            ox3Var.A0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            ox3Var.b0((iA << 4) + iA2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        ox3Var.b0(32);
                        iCharCount++;
                    } else {
                        ox3Var.A0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return ox3Var.w(ox3Var.b, hn0.a);
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i, i2);
        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static ArrayList c(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iB = rn.b(str, '&', i, false, 4);
            if (iB == -1) {
                iB = str.length();
            }
            int iB2 = rn.b(str, '=', i, false, 4);
            if (iB2 == -1 || iB2 > iB) {
                String strSubstring = str.substring(i, iB);
                vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i, iB2);
                vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iB2 + 1, iB);
                vc0.i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
            }
            i = iB + 1;
        }
        return arrayList;
    }
}
