package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class gp3 {
    public static gr a(String str) {
        gr grVarB = b(str);
        if (grVarB != null) {
            return grVarB;
        }
        throw new IllegalArgumentException(t74.a("Uri ", str, " has not supported protocol"));
    }

    public static gr b(String str) {
        String strSubstring;
        if (str != null && !rn.l(str)) {
            if (rn.r(str, Constants.HTTP_SCHEME.concat(":"), true)) {
                return new z96(str);
            }
            if (rn.r(str, Constants.HTTPS_SCHEME.concat(":"), true)) {
                return new t6(str);
            }
            if (rn.r(str, "snapchat".concat(":"), true)) {
                return new nz3(str);
            }
            if (rn.r(str, "lns".concat(":"), true)) {
                return new lm4(str);
            }
            if (rn.r(str, "file".concat(":"), true)) {
                return new gw4(str);
            }
            if (rn.r(str, "android.resource".concat(":"), true)) {
                return new h65(str);
            }
            if (!rn.r(str, "content".concat(":"), true)) {
                return null;
            }
            if (!rn.r(str, "content".concat(":"), true)) {
                throw new IllegalArgumentException(t74.a("Cannot create Uri.Mixed.Content from [", str, "] without content protocol"));
            }
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    strSubstring = str;
                    break;
                }
                if (str.charAt(i) == ':') {
                    strSubstring = str.substring(0, i);
                    vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    break;
                }
                i++;
            }
            String strT = rn.t(str, strSubstring.concat(":"));
            if (!rn.r(strT, "//", false)) {
                strT = null;
            }
            String str2 = Utils.Str.EMPTY_STRING;
            if (strT != null) {
                int length2 = strT.length();
                if (2 <= length2) {
                    length2 = 2;
                }
                String strSubstring2 = strT.substring(length2);
                vc0.i(strSubstring2, "this as java.lang.String).substring(startIndex)");
                int length3 = strSubstring2.length();
                for (int i2 = 0; i2 < length3; i2++) {
                    if (strSubstring2.charAt(i2) == '/') {
                        strSubstring2 = strSubstring2.substring(0, i2);
                        vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        break;
                    }
                }
                String str3 = strSubstring2.length() != 0 ? strSubstring2 : null;
                if (str3 != null) {
                    String str4 = "//" + str3 + '/';
                    if (str4 != null) {
                        str2 = str4;
                    }
                }
            }
            return new bq5(str2, rn.t(str, strSubstring + ':' + str2));
        }
        return ea4.a;
    }
}
