package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y92 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = Utils.Str.EMPTY_STRING;
    public String c = Utils.Str.EMPTY_STRING;
    public int e = -1;

    public y92() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add(Utils.Str.EMPTY_STRING);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final y92 a(g43 g43Var, String str) {
        int i;
        String str2;
        String str3;
        String strConcat;
        byte b;
        byte b2;
        int iB;
        String str4;
        String str5;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        String str6;
        boolean z;
        char c2;
        String str7;
        String strSubstring;
        char cCharAt;
        String str8 = str;
        byte[] bArr = bf3.a;
        int iE = bf3.e(str8, 0, str8.length());
        int iU = bf3.u(str8, iE, str8.length());
        byte b3 = -1;
        if (iU - iE >= 2) {
            char cCharAt2 = str8.charAt(iE);
            if ((vc0.a(cCharAt2, 97) >= 0 && vc0.a(cCharAt2, n36.SERVER_REQUEST_COF_FIELD_NUMBER) <= 0) || (vc0.a(cCharAt2, 65) >= 0 && vc0.a(cCharAt2, 90) <= 0)) {
                int i6 = iE + 1;
                while (true) {
                    if (i6 < iU) {
                        char cCharAt3 = str8.charAt(i6);
                        if (('a' <= cCharAt3 && cCharAt3 < '{') || (('A' <= cCharAt3 && cCharAt3 < '[') || (('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            i6++;
                        } else if (cCharAt3 == ':') {
                            i = i6;
                            break;
                        }
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        if (i != -1) {
            str2 = Constants.HTTPS_SCHEME;
            str3 = "this as java.lang.String…ing(startIndex, endIndex)";
            if (rn.p(str8, iE, "https:", 0, 6, true)) {
                this.a = str2;
                iE += 6;
                str8 = str;
            } else {
                str8 = str;
                if (!rn.p(str8, iE, "http:", 0, 5, true)) {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring2 = str8.substring(0, i);
                    vc0.i(strSubstring2, str3);
                    sb.append(strSubstring2);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
                this.a = Constants.HTTP_SCHEME;
                iE += 5;
            }
        } else {
            str2 = Constants.HTTPS_SCHEME;
            str3 = "this as java.lang.String…ing(startIndex, endIndex)";
            if (g43Var == null) {
                if (str8.length() > 6) {
                    int length = str8.length();
                    String strSubstring3 = str8.substring(0, 6 > length ? length : 6);
                    vc0.i(strSubstring3, str3);
                    strConcat = strSubstring3.concat("...");
                } else {
                    strConcat = str8;
                }
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + strConcat);
            }
            this.a = g43Var.a;
        }
        int i7 = iE;
        int i8 = 0;
        while (true) {
            b = 47;
            b2 = 92;
            if (i7 >= iU || !((cCharAt = str8.charAt(i7)) == '\\' || cCharAt == '/')) {
                break;
            }
            i8++;
            i7++;
        }
        byte b4 = 35;
        String str9 = Utils.Str.EMPTY_STRING;
        if (i8 >= 2 || g43Var == null || !vc0.f(g43Var.a, this.a)) {
            int i9 = iE + i8;
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                iB = bf3.b(i9, iU, str8, "@/\\?#");
                byte bCharAt = iB != iU ? str8.charAt(iB) : b3;
                if (bCharAt == b3 || bCharAt == b4 || bCharAt == b || bCharAt == b2 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z2) {
                        int i10 = i9;
                        i5 = iB;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.c);
                        sb2.append("%40");
                        str6 = str;
                        sb2.append(hu2.a(str6, i10, i5, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER));
                        this.c = sb2.toString();
                    } else {
                        int i11 = i9;
                        int iD = bf3.d(str8, ':', i11, iB);
                        String strA = hu2.a(str, i11, iD, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                        if (z3) {
                            strA = this.b + "%40" + strA;
                        }
                        this.b = strA;
                        if (iD != iB) {
                            int i12 = iD + 1;
                            i5 = iB;
                            this.c = hu2.a(str, i12, i5, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                            z = true;
                        } else {
                            i5 = iB;
                            z = z2;
                        }
                        str6 = str;
                        z2 = z;
                        z3 = true;
                    }
                    i9 = i5 + 1;
                    str8 = str6;
                    str9 = str9;
                    b = 47;
                    b2 = 92;
                    b4 = 35;
                    b3 = -1;
                }
            }
            str4 = str9;
            int i13 = i9;
            iE = iB;
            str5 = str8;
            int i14 = i13;
            while (true) {
                if (i14 >= iE) {
                    i2 = iE;
                    break;
                }
                char cCharAt4 = str5.charAt(i14);
                if (cCharAt4 == '[') {
                    do {
                        i14++;
                        if (i14 >= iE) {
                            break;
                        }
                    } while (str5.charAt(i14) != ']');
                } else if (cCharAt4 == ':') {
                    i2 = i14;
                    break;
                }
                i14++;
            }
            int i15 = i2 + 1;
            if (i15 < iE) {
                this.d = ep1.a(hu2.b(str5, i13, i2, false, 4));
                try {
                    i4 = Integer.parseInt(hu2.a(str5, i15, iE, Utils.Str.EMPTY_STRING, false, false, false, false, n36.BITMOJI_APP_SETTINGS_CONTACTS_EVENT_FIELD_NUMBER));
                    if (1 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i4;
                if (i4 == -1) {
                    StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring4 = str5.substring(i15, iE);
                    vc0.i(strSubstring4, str3);
                    sb3.append(strSubstring4);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
                c = '\"';
            } else {
                c = '\"';
                this.d = ep1.a(hu2.b(str5, i13, i2, false, 4));
                String str10 = this.a;
                vc0.d(str10);
                if (str10.equals(Constants.HTTP_SCHEME)) {
                    i3 = 80;
                } else {
                    i3 = str10.equals(str2) ? n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER : -1;
                }
                this.e = i3;
            }
            if (this.d == null) {
                StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                String strSubstring5 = str5.substring(i13, i2);
                vc0.i(strSubstring5, str3);
                sb4.append(strSubstring5);
                sb4.append(c);
                throw new IllegalArgumentException(sb4.toString().toString());
            }
        } else {
            if (g43Var.b.length() == 0) {
                strSubstring = Utils.Str.EMPTY_STRING;
            } else {
                int length2 = g43Var.a.length() + 3;
                String str11 = g43Var.i;
                strSubstring = g43Var.i.substring(length2, bf3.b(length2, str11.length(), str11, ":@"));
                vc0.i(strSubstring, str3);
            }
            this.b = strSubstring;
            this.c = g43Var.a();
            this.d = g43Var.d;
            this.e = g43Var.e;
            this.f.clear();
            this.f.addAll(g43Var.c());
            if (iE == iU || str8.charAt(iE) == '#') {
                String strD = g43Var.d();
                this.g = strD != null ? hu2.c(hu2.a(strD, 0, 0, " \"'<>#", true, false, true, false, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_START_FIELD_NUMBER)) : null;
            }
            str5 = str8;
            str4 = Utils.Str.EMPTY_STRING;
        }
        int iB2 = bf3.b(iE, iU, str5, "?#");
        if (iE != iB2) {
            char cCharAt5 = str5.charAt(iE);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                str7 = str4;
                this.f.clear();
                this.f.add(str7);
                iE++;
            } else {
                ArrayList arrayList = this.f;
                str7 = str4;
                arrayList.set(arrayList.size() - 1, str7);
            }
            loop2: while (true) {
                int i16 = iE;
                while (true) {
                    if (i16 >= iB2) {
                        break loop2;
                    }
                    iE = bf3.b(i16, iB2, str5, "/\\");
                    boolean z4 = iE < iB2;
                    String strA2 = hu2.a(str5, i16, iE, " \"<>^`{}|/\\?#", true, false, false, false, n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                    if (!strA2.equals(".") && !strA2.equalsIgnoreCase("%2e")) {
                        if (strA2.equals("..") || strA2.equalsIgnoreCase("%2e.") || strA2.equalsIgnoreCase(".%2e") || strA2.equalsIgnoreCase("%2e%2e")) {
                            ArrayList arrayList2 = this.f;
                            if (((String) arrayList2.remove(arrayList2.size() - 1)).length() != 0 || this.f.isEmpty()) {
                                this.f.add(str7);
                            } else {
                                ArrayList arrayList3 = this.f;
                                arrayList3.set(arrayList3.size() - 1, str7);
                            }
                        } else {
                            ArrayList arrayList4 = this.f;
                            if (((CharSequence) arrayList4.get(arrayList4.size() - 1)).length() == 0) {
                                ArrayList arrayList5 = this.f;
                                arrayList5.set(arrayList5.size() - 1, strA2);
                            } else {
                                this.f.add(strA2);
                            }
                            if (z4) {
                                this.f.add(str7);
                            }
                        }
                    }
                    if (z4) {
                        i16 = iE + 1;
                    }
                }
            }
        }
        if (iB2 >= iU || str5.charAt(iB2) != '?') {
            c2 = '#';
        } else {
            c2 = '#';
            int iD2 = bf3.d(str5, '#', iB2, iU);
            this.g = hu2.c(hu2.a(str5, iB2 + 1, iD2, " \"'<>#", true, false, true, false, n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FROM_CREATE_FIELD_NUMBER));
            iB2 = iD2;
        }
        if (iB2 < iU && str5.charAt(iB2) == c2) {
            this.h = hu2.a(str5, iB2 + 1, iU, Utils.Str.EMPTY_STRING, true, false, false, true, n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER);
        }
        return this;
    }

    public final g43 b() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strB = hu2.b(this.b, 0, 0, false, 7);
        String strB2 = hu2.b(this.c, 0, 0, false, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int i = this.e;
        if (i == -1) {
            String str3 = this.a;
            vc0.d(str3);
            i = str3.equals(Constants.HTTP_SCHEME) ? 80 : str3.equals(Constants.HTTPS_SCHEME) ? n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER : -1;
        }
        ArrayList arrayList2 = this.f;
        int i2 = i;
        ArrayList arrayList3 = new ArrayList(t26.e(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(hu2.b((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.g;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(arrayList4.size());
            for (String str4 : arrayList4) {
                arrayList5.add(str4 != null ? hu2.b(str4, 0, 0, true, 3) : null);
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        String str5 = this.h;
        return new g43(str, strB, strB2, str2, i2, arrayList3, arrayList, str5 != null ? hu2.b(str5, 0, 0, false, 7) : null, toString());
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (rn.m(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = this.e;
        int i2 = -1;
        if (i != -1 || this.a != null) {
            if (i == -1) {
                String str3 = this.a;
                vc0.d(str3);
                i = str3.equals(Constants.HTTP_SCHEME) ? 80 : str3.equals(Constants.HTTPS_SCHEME) ? 443 : -1;
            }
            String str4 = this.a;
            if (str4 == null) {
                sb.append(':');
                sb.append(i);
            } else {
                if (str4.equals(Constants.HTTP_SCHEME)) {
                    i2 = 80;
                } else if (str4.equals(Constants.HTTPS_SCHEME)) {
                    i2 = 443;
                }
                if (i != i2) {
                    sb.append(':');
                    sb.append(i);
                }
            }
        }
        ArrayList arrayList = this.f;
        vc0.j(arrayList, "<this>");
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append('/');
            sb.append((String) arrayList.get(i3));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            vc0.d(arrayList2);
            ua2 ua2VarA = qy1.a(qy1.b(0, arrayList2.size()), 2);
            int i4 = ua2VarA.a;
            int i5 = ua2VarA.b;
            int i6 = ua2VarA.c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    String str5 = (String) arrayList2.get(i4);
                    String str6 = (String) arrayList2.get(i4 + 1);
                    if (i4 > 0) {
                        sb.append('&');
                    }
                    sb.append(str5);
                    if (str6 != null) {
                        sb.append('=');
                        sb.append(str6);
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        String string = sb.toString();
        vc0.i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
