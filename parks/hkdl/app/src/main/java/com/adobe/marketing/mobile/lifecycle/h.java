package com.adobe.marketing.mobile.lifecycle;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class h {
    static String a(Date date) {
        return b(date, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    }

    private static String b(Date date, String str) {
        if (date == null) {
            return "";
        }
        if (td.m.a(str)) {
            str = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
        }
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, new Locale(locale.getLanguage(), locale.getCountry(), "POSIX"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(date);
    }

    static String c(Locale locale) {
        if (locale == null) {
            return null;
        }
        return locale.toString().replace('_', '-');
    }

    static String d(Locale locale) {
        if (locale == null) {
            return null;
        }
        return locale.toLanguageTag();
    }

    static String e(ed.j jVar) {
        if (jVar == null) {
            return null;
        }
        String strE = jVar.e();
        String strV = jVar.v();
        return String.format("%s%s", !td.m.a(strE) ? String.format("%s", strE) : "", td.m.a(strV) ? "" : String.format(" (%s)", strV));
    }
}
