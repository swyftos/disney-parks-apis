package com.snap.camerakit.internal;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class z45 {
    /* JADX WARN: Code duplicated, block: B:108:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0069 A[EDGE_INSN: B:109:0x0069->B:22:0x0069 BREAK  A[LOOP:2: B:16:0x004b->B:20:0x005c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c A[LOOP:2: B:16:0x004b->B:20:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:72:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0192  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b7  */
    public static we5 a(ff ffVar) {
        int i;
        int length;
        int length2;
        int i2;
        String string;
        String string2;
        int length3;
        ff ffVar2 = ffVar;
        int length4 = ffVar2.a.length / 2;
        int i3 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iC = -1;
        int iC2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iC3 = -1;
        int iC4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i3 < length4) {
            String str2 = ffVar2.a[i3 * 2];
            String strE = ffVar2.e(i3);
            if (rn.q(str2, "Cache-Control")) {
                if (str == null) {
                    str = strE;
                }
                i = 0;
                while (i < strE.length()) {
                    length = strE.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = length4;
                            length2 = strE.length();
                            break;
                        }
                        i2 = length4;
                        if (rn.m("=,;", strE.charAt(length2))) {
                            break;
                        }
                        length2++;
                        length4 = i2;
                    }
                    String strSubstring = strE.substring(i, length2);
                    vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = rn.v(strSubstring).toString();
                    if (length2 != strE.length() || strE.charAt(length2) == ',' || strE.charAt(length2) == ';') {
                        i = length2 + 1;
                        string2 = null;
                    } else {
                        int i4 = length2 + 1;
                        byte[] bArr = bf3.a;
                        int length5 = strE.length();
                        while (true) {
                            if (i4 >= length5) {
                                length3 = strE.length();
                                break;
                            }
                            char cCharAt = strE.charAt(i4);
                            int i5 = i4;
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                length3 = i5;
                                break;
                            }
                            i4 = i5 + 1;
                        }
                        if (length3 >= strE.length() || strE.charAt(length3) != '\"') {
                            int length6 = strE.length();
                            int length7 = length3;
                            while (true) {
                                if (length7 >= length6) {
                                    length7 = strE.length();
                                    break;
                                }
                                int i6 = length6;
                                if (rn.m(",;", strE.charAt(length7))) {
                                    break;
                                }
                                length7++;
                                length6 = i6;
                            }
                            String strSubstring2 = strE.substring(length3, length7);
                            vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            string2 = rn.v(strSubstring2).toString();
                            i = length7;
                        } else {
                            int i7 = length3 + 1;
                            int iB = rn.b(strE, '\"', i7, false, 4);
                            string2 = strE.substring(i7, iB);
                            vc0.i(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                            i = iB + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iC = bf3.c(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iC2 = bf3.c(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iC3 = bf3.c(IntCompanionObject.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iC4 = bf3.c(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z9 = true;
                    }
                    length4 = i2;
                    i3 = i3;
                }
                i3++;
                ffVar2 = ffVar;
                length4 = length4;
            } else {
                if (rn.q(str2, "Pragma")) {
                }
                i3++;
                ffVar2 = ffVar;
                length4 = length4;
            }
            z = false;
            i = 0;
            while (i < strE.length()) {
                length = strE.length();
                length2 = i;
                while (true) {
                    if (length2 < length) {
                        i2 = length4;
                        length2 = strE.length();
                        break;
                    }
                    i2 = length4;
                    if (rn.m("=,;", strE.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    length4 = i2;
                }
                String strSubstring3 = strE.substring(i, length2);
                vc0.i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                string = rn.v(strSubstring3).toString();
                if (length2 != strE.length()) {
                    i = length2 + 1;
                    string2 = null;
                } else {
                    i = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(string)) {
                    iC = bf3.c(-1, string2);
                } else if ("s-maxage".equalsIgnoreCase(string)) {
                    iC2 = bf3.c(-1, string2);
                } else if ("private".equalsIgnoreCase(string)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(string)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(string)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(string)) {
                    iC3 = bf3.c(IntCompanionObject.MAX_VALUE, string2);
                } else if ("min-fresh".equalsIgnoreCase(string)) {
                    iC4 = bf3.c(-1, string2);
                } else if ("only-if-cached".equalsIgnoreCase(string)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(string)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(string)) {
                    z9 = true;
                }
                length4 = i2;
                i3 = i3;
            }
            i3++;
            ffVar2 = ffVar;
            length4 = length4;
        }
        return new we5(z2, z3, iC, iC2, z4, z5, z6, iC3, iC4, z7, z8, z9, !z ? null : str);
    }
}
