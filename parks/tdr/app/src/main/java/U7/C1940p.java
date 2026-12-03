package U7;

import Pa.a;
import Pa.f;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0004\u001a\u0019\u0010\u000f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u0011\u0010\u0010\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010\"\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b$\u0010\t¨\u0006%"}, d2 = {"Ljava/util/Date;", "anotherDate", "", "l", "(Ljava/util/Date;Ljava/util/Date;)Z", "Landroid/content/Context;", "context", "", "m", "(Ljava/util/Date;Landroid/content/Context;)Ljava/lang/String;", "targetDate", "", "i", "(Ljava/util/Date;Ljava/util/Date;)I", "e", "d", "j", "(Ljava/util/Date;)Ljava/util/Date;", "k", "day", "a", "(Ljava/util/Date;I)Ljava/util/Date;", "minute", "b", "toDate", "", "h", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "endAt", "LPa/a;", "c", "(Ljava/util/Date;Ljava/util/Date;)LPa/a;", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "f", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/concurrent/TimeUnit;)Z", "g", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1940p {
    public static final Date a(Date date, int i) {
        C1346t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, i);
        Date time = calendar.getTime();
        C1346t.e(time, "getTime(...)");
        return time;
    }

    public static final Date b(Date date, int i) {
        C1346t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, i);
        Date time = calendar.getTime();
        C1346t.e(time, "getTime(...)");
        return time;
    }

    public static final a<Date> c(Date date, Date endAt) {
        C1346t.f(date, "<this>");
        C1346t.f(endAt, "endAt");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(10, -1);
        Date time = calendar.getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(endAt);
        calendar2.add(10, 1);
        Date time2 = calendar2.getTime();
        C1346t.c(time);
        C1346t.c(time2);
        return f.b(time, time2);
    }

    public static final boolean d(Date date, Date anotherDate) {
        C1346t.f(date, "<this>");
        C1346t.f(anotherDate, "anotherDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(anotherDate);
        C1346t.c(calendar);
        C1346t.c(calendar2);
        return C1921e.a(calendar, calendar2);
    }

    public static final boolean e(Date date, Date anotherDate) {
        C1346t.f(date, "<this>");
        C1346t.f(anotherDate, "anotherDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(anotherDate);
        C1346t.c(calendar);
        C1346t.c(calendar2);
        return C1921e.b(calendar, calendar2);
    }

    public static final boolean f(Date date, Date toDate, TimeUnit timeUnit) {
        C1346t.f(date, "<this>");
        C1346t.f(toDate, "toDate");
        C1346t.f(timeUnit, "timeUnit");
        long time = date.getTime();
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        return timeUnit.convert(time, timeUnit2) == timeUnit.convert(toDate.getTime(), timeUnit2);
    }

    public static final String g(Date date, Context context) {
        C1346t.f(date, "<this>");
        C1346t.f(context, "context");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getString(R.string.label_time_format_datetime), Locale.JAPAN);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(date);
        C1346t.e(str, "format(...)");
        return str;
    }

    public static final List<Date> h(Date date, Date toDate) {
        C1346t.f(date, "<this>");
        C1346t.f(toDate, "toDate");
        Date dateJ = j(date);
        int i = i(dateJ, j(toDate));
        if (i < 0) {
            return C1321q.k();
        }
        return i == 0 ? C1321q.e(dateJ) : C1294p.a(dateJ, i + 1);
    }

    public static final int i(Date date, Date targetDate) {
        C1346t.f(date, "<this>");
        C1346t.f(targetDate, "targetDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(targetDate);
        C1346t.c(calendar);
        C1346t.c(calendar2);
        return C1921e.c(calendar, calendar2);
    }

    public static final Date j(Date date) {
        C1346t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        C1346t.c(calendar);
        C1921e.e(calendar);
        Date time = calendar.getTime();
        C1346t.e(time, "getTime(...)");
        return time;
    }

    public static final Date k(Date date) {
        C1346t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        C1346t.c(calendar);
        C1921e.f(calendar);
        Date time = calendar.getTime();
        C1346t.e(time, "getTime(...)");
        return time;
    }

    public static final boolean l(Date date, Date anotherDate) {
        C1346t.f(date, "<this>");
        C1346t.f(anotherDate, "anotherDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(anotherDate);
        C1346t.c(calendar);
        C1346t.c(calendar2);
        return C1921e.d(calendar, calendar2);
    }

    public static final String m(Date date, Context context) {
        C1346t.f(date, "<this>");
        C1346t.f(context, "context");
        String string = context.getString(R.string.label_date_separated_by_hyphen);
        C1346t.e(string, "getString(...)");
        return M.a(date, string);
    }
}
