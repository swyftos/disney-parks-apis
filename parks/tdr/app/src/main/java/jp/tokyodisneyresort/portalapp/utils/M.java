package jp.tokyodisneyresort.portalapp.utils;

import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljava/util/Date;", "", "format", "a", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "c", "(Ljava/lang/String;)Ljava/util/Date;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class M {
    public static final String a(Date date, String format) {
        C1346t.f(date, "<this>");
        C1346t.f(format, "format");
        if (C1274c0.a.c()) {
            String str = new SimpleDateFormat(format, Locale.JAPAN).format(date);
            C1346t.c(str);
            return str;
        }
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, locale);
        DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
        dateFormatSymbols.setAmPmStrings(new String[]{"a.m.", "p.m."});
        simpleDateFormat.setDateFormatSymbols(dateFormatSymbols);
        String str2 = simpleDateFormat.format(date);
        C1346t.c(str2);
        return str2;
    }

    public static final Date b(String str, String format) throws ParseException {
        C1346t.f(str, "<this>");
        C1346t.f(format, "format");
        Date date = new SimpleDateFormat(format, Locale.JAPAN).parse(str);
        C1346t.e(date, "parse(...)");
        return date;
    }

    public static final Date c(String str) {
        C1346t.f(str, "<this>");
        return b(str, "yyyy-M-d");
    }
}
