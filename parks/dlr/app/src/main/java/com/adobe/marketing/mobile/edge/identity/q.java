package com.adobe.marketing.mobile.edge.identity;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import ld.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class q {
    static String a(String str, String str2, String str3) {
        if (ae.m.a(str2) || ae.m.a(str3)) {
            return str;
        }
        String str4 = String.format("%s=%s", str2, str3);
        return ae.m.a(str) ? str4 : String.format("%s|%s", str, str4);
    }

    static String b(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        try {
            String strA = a(a(a(null, "TS", str), "MCMID", str2), "MCORGID", str3);
            sb2.append("adobe_mc");
            sb2.append("=");
            if (ae.m.a(strA)) {
                sb2.append("null");
            } else {
                sb2.append(URLEncoder.encode(strA, Charset.forName("UTF-8").name()));
            }
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            sb2.append("null");
            t.a("EdgeIdentity", "URLUtils", String.format("Failed to encode urlVariable string: %s", e), new Object[0]);
        }
        return sb2.toString();
    }
}
