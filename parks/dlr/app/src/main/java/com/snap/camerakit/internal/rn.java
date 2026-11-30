package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rn extends bx5 {
    public static int b(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        vc0.j(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? e(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final int c(CharSequence charSequence, String str, int i, boolean z) {
        vc0.j(charSequence, "<this>");
        vc0.j(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        ev2 ev2Var = new ev2(i, length);
        if (charSequence instanceof String) {
            int i2 = ev2Var.b;
            int i3 = ev2Var.c;
            if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
                return -1;
            }
            int i4 = i;
            while (true) {
                String str2 = str;
                boolean z2 = z;
                if (p(str2, 0, (String) charSequence, i4, str.length(), z2)) {
                    return i4;
                }
                if (i4 == i2) {
                    return -1;
                }
                i4 += i3;
                str = str2;
                z = z2;
            }
        } else {
            boolean z3 = z;
            int i5 = ev2Var.b;
            int i6 = ev2Var.c;
            if ((i6 <= 0 || i > i5) && (i6 >= 0 || i5 > i)) {
                return -1;
            }
            int i7 = i;
            while (true) {
                boolean z4 = z3;
                CharSequence charSequence2 = charSequence;
                z3 = z4;
                if (o(str, 0, charSequence2, i7, str.length(), z4)) {
                    return i7;
                }
                if (i7 == i5) {
                    return -1;
                }
                i7 += i6;
                charSequence = charSequence2;
            }
        }
    }

    public static /* synthetic */ int d(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return c(charSequence, str, i, z);
    }

    public static final int e(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int i2;
        vc0.j(charSequence, "<this>");
        boolean z2 = true;
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        ev2 ev2Var = new ev2(i, charSequence.length() - 1);
        int i3 = ev2Var.b;
        int i4 = ev2Var.c;
        if (i4 <= 0 ? i < i3 : i > i3) {
            z2 = false;
        }
        if (!z2) {
            i = i3;
        }
        while (z2) {
            if (i != i3) {
                i2 = i + i4;
            } else {
                if (!z2) {
                    throw new NoSuchElementException();
                }
                i2 = i;
                z2 = false;
            }
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (zc0.b(c, cCharAt, z)) {
                    return i;
                }
            }
            i = i2;
        }
        return -1;
    }

    public static int f(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            vc0.j(str, "<this>");
            i = str.length() - 1;
        }
        vc0.j(str, "<this>");
        return str.lastIndexOf(c, i);
    }

    public static pz5 g(String str, String[] strArr, boolean z, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(ue5.a(i, "Limit must be non-negative, but was ").toString());
        }
        List listAsList = Arrays.asList(strArr);
        vc0.i(listAsList, "asList(this)");
        return new pz5(str, 0, i, new m3(listAsList, z));
    }

    public static String h(String str, String str2, String str3) {
        vc0.j(str, "<this>");
        vc0.j(str2, "oldValue");
        int iC = c(str, str2, 0, false);
        if (iC < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iC);
            sb.append(str3);
            i2 = iC + length;
            if (iC >= str.length()) {
                break;
            }
            iC = c(str, str2, iC + i, false);
        } while (iC > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        vc0.i(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static final List i(String str, String str2, boolean z, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(ue5.a(i, "Limit must be non-negative, but was ").toString());
        }
        int length = 0;
        int iC = c(str, str2, 0, z);
        if (iC == -1 || i == 1) {
            List listSingletonList = Collections.singletonList(str.toString());
            vc0.i(listSingletonList, "singletonList(element)");
            return listSingletonList;
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(str.subSequence(length, iC).toString());
            length = str2.length() + iC;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iC = c(str, str2, length, z);
        } while (iC != -1);
        arrayList.add(str.subSequence(length, str.length()).toString());
        return arrayList;
    }

    public static List j(String str, char[] cArr) {
        vc0.j(str, "<this>");
        if (cArr.length == 1) {
            return i(str, String.valueOf(cArr[0]), false, 0);
        }
        vj vjVar = new vj(new pz5(str, 0, 0, new v66(cArr, false)));
        ArrayList arrayList = new ArrayList(t26.e(vjVar, 10));
        Iterator it = vjVar.iterator();
        while (true) {
            jp5 jp5Var = (jp5) it;
            if (!jp5Var.hasNext()) {
                return arrayList;
            }
            ev2 ev2Var = (ev2) jp5Var.next();
            vc0.j(ev2Var, "range");
            arrayList.add(str.subSequence(ev2Var.a, ev2Var.b + 1).toString());
        }
    }

    public static List k(String str, String[] strArr) {
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return i(str, str2, false, 0);
            }
        }
        vj vjVar = new vj(g(str, strArr, false, 0));
        ArrayList arrayList = new ArrayList(t26.e(vjVar, 10));
        Iterator it = vjVar.iterator();
        while (true) {
            jp5 jp5Var = (jp5) it;
            if (!jp5Var.hasNext()) {
                return arrayList;
            }
            ev2 ev2Var = (ev2) jp5Var.next();
            vc0.j(ev2Var, "range");
            arrayList.add(str.subSequence(ev2Var.a, ev2Var.b + 1).toString());
        }
    }

    public static boolean l(CharSequence charSequence) {
        vc0.j(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable ev2Var = new ev2(0, charSequence.length() - 1);
            if (!(ev2Var instanceof Collection) || !((Collection) ev2Var).isEmpty()) {
                Iterator it = ev2Var.iterator();
                while (true) {
                    tk2 tk2Var = (tk2) it;
                    if (!tk2Var.c) {
                        break;
                    }
                    char cCharAt = charSequence.charAt(tk2Var.a());
                    if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean m(CharSequence charSequence, char c) {
        vc0.j(charSequence, "<this>");
        return b(charSequence, c, 0, false, 2) >= 0;
    }

    public static boolean n(CharSequence charSequence, String str) {
        vc0.j(charSequence, "<this>");
        return d(charSequence, str, 0, false, 2) >= 0;
    }

    public static final boolean o(String str, int i, CharSequence charSequence, int i2, int i3, boolean z) {
        vc0.j(str, "<this>");
        vc0.j(charSequence, "other");
        if (i2 < 0 || i < 0 || i > str.length() - i3 || i2 > charSequence.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!zc0.b(str.charAt(i + i4), charSequence.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean p(String str, int i, String str2, int i2, int i3, boolean z) {
        vc0.j(str, "<this>");
        vc0.j(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static boolean q(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static boolean r(String str, String str2, boolean z) {
        vc0.j(str, "<this>");
        vc0.j(str2, "prefix");
        return !z ? str.startsWith(str2) : p(str, 0, str2, 0, str2.length(), z);
    }

    public static Integer s(String str) {
        int i;
        boolean z;
        int i2;
        vc0.j(str, "<this>");
        zc0.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        int i4 = -2147483647;
        if (vc0.a(cCharAt, 48) < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i4 = IntCompanionObject.MIN_VALUE;
                i = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                i = 1;
                z = false;
            }
        } else {
            i = 0;
            z = false;
        }
        int i5 = -59652323;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + iDigit) {
                return null;
            }
            i3 = i2 - iDigit;
            i++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    public static String t(String str, String str2) {
        vc0.j(str, "<this>");
        vc0.j(str2, "prefix");
        if (!z(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        vc0.i(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static boolean u(CharSequence charSequence, String str) {
        vc0.j(str, "<this>");
        vc0.j(charSequence, "suffix");
        return charSequence instanceof String ? str.endsWith((String) charSequence) : o(str, str.length() - charSequence.length(), charSequence, 0, charSequence.length(), false);
    }

    public static CharSequence v(String str) {
        vc0.j(str, "<this>");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char cCharAt = str.charAt(!z ? i : length);
            boolean z2 = Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt);
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }

    public static String w(CharSequence charSequence, String str) {
        vc0.j(str, "<this>");
        vc0.j(charSequence, "suffix");
        if (!u(charSequence, str)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String x(String str, String str2) {
        int iD = d(str, str2, 0, false, 6);
        if (iD == -1) {
            return str;
        }
        int length = str2.length() + iD;
        int length2 = str.length();
        if (length2 >= length) {
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) str, 0, length);
            sb.append((CharSequence) Utils.Str.EMPTY_STRING);
            sb.append((CharSequence) str, length2, str.length());
            return sb.toString();
        }
        throw new IndexOutOfBoundsException("End index (" + length2 + ") is less than start index (" + length + ").");
    }

    public static boolean z(String str, String str2) {
        vc0.j(str, "<this>");
        vc0.j(str2, "prefix");
        return r(str, str2, false);
    }
}
