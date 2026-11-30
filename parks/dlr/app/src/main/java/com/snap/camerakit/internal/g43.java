package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g43 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final ArrayList g;
    public final String h;
    public final String i;
    public final boolean j;

    public g43(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        vc0.j(str, "scheme");
        vc0.j(str4, "host");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = str.equals(Constants.HTTPS_SCHEME);
    }

    public final String a() {
        if (this.c.length() == 0) {
            return Utils.Str.EMPTY_STRING;
        }
        String strSubstring = this.i.substring(rn.b(this.i, ':', this.a.length() + 3, false, 4) + 1, rn.b(this.i, '@', 0, false, 6));
        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int iB = rn.b(this.i, '/', this.a.length() + 3, false, 4);
        String str = this.i;
        String strSubstring = this.i.substring(iB, bf3.b(iB, str.length(), str, "?#"));
        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int iB = rn.b(this.i, '/', this.a.length() + 3, false, 4);
        String str = this.i;
        int iB2 = bf3.b(iB, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iB < iB2) {
            int i = iB + 1;
            int iD = bf3.d(this.i, '/', i, iB2);
            String strSubstring = this.i.substring(i, iD);
            vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iB = iD;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        int iB = rn.b(this.i, '?', 0, false, 6) + 1;
        String str = this.i;
        String strSubstring = this.i.substring(iB, bf3.d(str, '#', iB, str.length()));
        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        y92 y92VarA;
        try {
            y92VarA = new y92().a(this, "/...");
        } catch (IllegalArgumentException unused) {
            y92VarA = null;
        }
        vc0.d(y92VarA);
        y92VarA.b = hu2.a(Utils.Str.EMPTY_STRING, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, n36.LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER);
        y92VarA.c = hu2.a(Utils.Str.EMPTY_STRING, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, n36.LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER);
        return y92VarA.b().i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof g43) && vc0.f(((g43) obj).i, this.i);
    }

    public final URI f() {
        String strSubstring;
        String strSubstring2;
        String strReplaceAll;
        y92 y92Var = new y92();
        y92Var.a = this.a;
        if (this.b.length() == 0) {
            strSubstring = Utils.Str.EMPTY_STRING;
        } else {
            int length = this.a.length() + 3;
            String str = this.i;
            strSubstring = this.i.substring(length, bf3.b(length, str.length(), str, ":@"));
            vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        y92Var.b = strSubstring;
        y92Var.c = a();
        y92Var.d = this.d;
        int i = this.e;
        String str2 = this.a;
        vc0.j(str2, "scheme");
        y92Var.e = i != (str2.equals(Constants.HTTP_SCHEME) ? 80 : str2.equals(Constants.HTTPS_SCHEME) ? n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER : -1) ? this.e : -1;
        y92Var.f.clear();
        y92Var.f.addAll(c());
        String strD = d();
        y92Var.g = strD != null ? hu2.c(hu2.a(strD, 0, 0, " \"'<>#", true, false, true, false, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_START_FIELD_NUMBER)) : null;
        if (this.h == null) {
            strSubstring2 = null;
        } else {
            strSubstring2 = this.i.substring(rn.b(this.i, '#', 0, false, 6) + 1);
            vc0.i(strSubstring2, "this as java.lang.String).substring(startIndex)");
        }
        y92Var.h = strSubstring2;
        String str3 = y92Var.d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            vc0.i(patternCompile, "compile(pattern)");
            strReplaceAll = patternCompile.matcher(str3).replaceAll(Utils.Str.EMPTY_STRING);
            vc0.i(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        } else {
            strReplaceAll = null;
        }
        y92Var.d = strReplaceAll;
        int size = y92Var.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList arrayList = y92Var.f;
            arrayList.set(i2, hu2.a((String) arrayList.get(i2), 0, 0, "[]", true, true, false, false, n36.PUSH_NOTIFICATION_STARTED_IN_MESH_FIELD_NUMBER));
        }
        ArrayList arrayList2 = y92Var.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str4 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str4 != null ? hu2.a(str4, 0, 0, "\\^`{|}", true, true, true, false, n36.BITMOJI_APP_SHOP_CONFIRM_CUSTOMIZATIONS_FIELD_NUMBER) : null);
            }
        }
        String str5 = y92Var.h;
        y92Var.h = str5 != null ? hu2.a(str5, 0, 0, " \"#<>\\^`{|}", true, true, false, true, n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER) : null;
        String string = y92Var.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                vc0.i(patternCompile2, "compile(pattern)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll(Utils.Str.EMPTY_STRING);
                vc0.i(strReplaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
                URI uriCreate = URI.create(strReplaceAll2);
                vc0.i(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
