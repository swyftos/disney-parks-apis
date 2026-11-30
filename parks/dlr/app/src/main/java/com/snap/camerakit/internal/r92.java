package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class r92 {
    static {
        new yn3(by0.b("\"\\")).c = "\"\\";
        new yn3(by0.b("\t ,=")).c = "\t ,=";
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:167:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01af  */
    public static final void a(yj3 yj3Var, g43 g43Var, ff ffVar) {
        List listUnmodifiableList;
        List listUnmodifiableList2;
        List list;
        int i;
        long j;
        int i2;
        String str;
        v83 v83Var;
        String strSubstring;
        String str2 = ".";
        vc0.j(yj3Var, "<this>");
        vc0.j(g43Var, "url");
        vc0.j(ffVar, "headers");
        if (yj3Var == yj3.a) {
            return;
        }
        Pattern pattern = v83.j;
        int length = ffVar.a.length / 2;
        int i3 = 0;
        ArrayList arrayList = null;
        for (int i4 = 0; i4 < length; i4++) {
            if ("Set-Cookie".equalsIgnoreCase(ffVar.a[i4 * 2])) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(ffVar.e(i4));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            vc0.i(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        } else {
            listUnmodifiableList = y7.a;
        }
        List list2 = listUnmodifiableList;
        int size = list2.size();
        int i5 = 0;
        ArrayList arrayList2 = null;
        while (i5 < size) {
            String str3 = (String) list2.get(i5);
            vc0.j(str3, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = bf3.a;
            int iD = bf3.d(str3, ';', i3, str3.length());
            int iD2 = bf3.d(str3, '=', i3, iD);
            if (iD2 == iD) {
                list = list2;
                i = size;
                i2 = i3;
                str2 = str2;
            } else {
                int iE = bf3.e(str3, i3, iD2);
                String strSubstring2 = str3.substring(iE, bf3.u(str3, iE, iD2));
                vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                if (strSubstring2.length() == 0) {
                    list = list2;
                    i = size;
                } else {
                    int length2 = strSubstring2.length();
                    list = list2;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length2) {
                            i = size;
                            i6 = -1;
                            break;
                        }
                        char cCharAt = strSubstring2.charAt(i6);
                        i = size;
                        if (vc0.a(cCharAt, 31) <= 0 || vc0.a(cCharAt, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) >= 0) {
                            break;
                        }
                        i6++;
                        size = i;
                    }
                    if (i6 == -1) {
                        int iE2 = bf3.e(str3, iD2 + 1, iD);
                        String strSubstring3 = str3.substring(iE2, bf3.u(str3, iE2, iD));
                        vc0.i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                        int length3 = strSubstring3.length();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= length3) {
                                i7 = -1;
                                break;
                            }
                            char cCharAt2 = strSubstring3.charAt(i7);
                            if (vc0.a(cCharAt2, 31) <= 0 || vc0.a(cCharAt2, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) >= 0) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        if (i7 == -1) {
                            int i8 = iD + 1;
                            int length4 = str3.length();
                            long jB = 253402300799999L;
                            String str4 = null;
                            String strSubstring4 = null;
                            long j2 = -1;
                            boolean z = false;
                            boolean z2 = false;
                            boolean z3 = true;
                            boolean z4 = false;
                            while (true) {
                                long j3 = LongCompanionObject.MAX_VALUE;
                                if (i8 < length4) {
                                    String str5 = strSubstring3;
                                    int iD3 = bf3.d(str3, ';', i8, length4);
                                    int i9 = length4;
                                    int iD4 = bf3.d(str3, '=', i8, iD3);
                                    int iE3 = bf3.e(str3, i8, iD4);
                                    String strSubstring5 = str3.substring(iE3, bf3.u(str3, iE3, iD4));
                                    vc0.i(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                                    if (iD4 < iD3) {
                                        int iE4 = bf3.e(str3, iD4 + 1, iD3);
                                        strSubstring = str3.substring(iE4, bf3.u(str3, iE4, iD3));
                                        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    } else {
                                        strSubstring = Utils.Str.EMPTY_STRING;
                                    }
                                    if (strSubstring5.equalsIgnoreCase("expires")) {
                                        try {
                                            jB = bz2.b(strSubstring.length(), strSubstring);
                                            z4 = true;
                                        } catch (NumberFormatException | IllegalArgumentException unused) {
                                        }
                                    } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                        try {
                                            j2 = Long.parseLong(strSubstring);
                                            if (j2 <= 0) {
                                                j2 = Long.MIN_VALUE;
                                            }
                                        } catch (NumberFormatException e) {
                                            Pattern patternCompile = Pattern.compile("-?\\d+");
                                            vc0.i(patternCompile, "compile(pattern)");
                                            if (!patternCompile.matcher(strSubstring).matches()) {
                                                throw e;
                                            }
                                            if (rn.r(strSubstring, "-", false)) {
                                                j2 = Long.MIN_VALUE;
                                            } else {
                                                j2 = Long.MAX_VALUE;
                                            }
                                        }
                                        z4 = true;
                                    } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                        if (strSubstring.endsWith(str2)) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        String strA = ep1.a(rn.t(strSubstring, str2));
                                        if (strA == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str4 = strA;
                                        z3 = false;
                                    } else if (strSubstring5.equalsIgnoreCase(Constants.resourcePathKey)) {
                                        strSubstring4 = strSubstring;
                                    } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                        z = true;
                                    } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                        z2 = true;
                                    }
                                    i8 = iD3 + 1;
                                    length4 = i9;
                                    strSubstring3 = str5;
                                } else {
                                    String str6 = strSubstring3;
                                    if (j2 == Long.MIN_VALUE) {
                                        str2 = str2;
                                        j = Long.MIN_VALUE;
                                    } else if (j2 != -1) {
                                        if (j2 <= 9223372036854775L) {
                                            j3 = j2 * ((long) 1000);
                                        }
                                        long j4 = jCurrentTimeMillis + j3;
                                        j = (j4 < jCurrentTimeMillis || j4 > 253402300799999L) ? 253402300799999L : j4;
                                    } else {
                                        str2 = str2;
                                        j = jB;
                                    }
                                    String str7 = g43Var.d;
                                    if (str4 == null) {
                                        str4 = str7;
                                    } else if (!vc0.f(str7, str4)) {
                                        vc0.j(str7, "<this>");
                                        vc0.j(str4, "suffix");
                                        if (str7.endsWith(str4) && str7.charAt((str7.length() - str4.length()) - 1) == '.') {
                                            qy3 qy3Var = bf3.e;
                                            qy3Var.getClass();
                                            if (!qy3Var.a.matcher(str7).matches()) {
                                            }
                                        }
                                    }
                                    if (str7.length() == str4.length() || l23.g.a(str4) != null) {
                                        i2 = 0;
                                        if (strSubstring4 == null || !rn.r(strSubstring4, Constants.SEPARATOR, false)) {
                                            String strB = g43Var.b();
                                            int iF = rn.f(strB, '/', 0, 6);
                                            if (iF != 0) {
                                                strSubstring4 = strB.substring(0, iF);
                                                vc0.i(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                                                str = strSubstring4;
                                            } else {
                                                str = Constants.SEPARATOR;
                                            }
                                        } else {
                                            str = strSubstring4;
                                        }
                                        v83Var = new v83(strSubstring2, str6, j, str4, str, z, z2, z4, z3);
                                    }
                                }
                            }
                        }
                        i2 = 0;
                    }
                    if (v83Var != null) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(v83Var);
                    }
                    i5++;
                    str2 = str2;
                    i3 = i2;
                    list2 = list;
                    size = i;
                }
                str2 = str2;
                i2 = 0;
            }
            v83Var = null;
            if (v83Var != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(v83Var);
            }
            i5++;
            str2 = str2;
            i3 = i2;
            list2 = list;
            size = i;
        }
        if (arrayList2 != null) {
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
            vc0.i(listUnmodifiableList2, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            listUnmodifiableList2 = y7.a;
        }
        listUnmodifiableList2.isEmpty();
    }

    public static final boolean b(z20 z20Var) {
        if (vc0.f(z20Var.a.b, HybridContentServer.WebRequestMethodType.HEAD)) {
            return false;
        }
        int i = z20Var.d;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && bf3.f(z20Var) == -1 && !"chunked".equalsIgnoreCase(z20.a(z20Var, "Transfer-Encoding"))) ? false : true;
    }
}
