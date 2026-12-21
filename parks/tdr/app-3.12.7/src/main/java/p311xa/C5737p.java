package p311xa;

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
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.r;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0004\u001a\u0019\u0010\u000f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u0011\u0010\u0010\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010\"\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b$\u0010\t¨\u0006%"}, d2 = {"Ljava/util/Date;", "anotherDate", "", "l", "(Ljava/util/Date;Ljava/util/Date;)Z", "Landroid/content/Context;", "context", "", "m", "(Ljava/util/Date;Landroid/content/Context;)Ljava/lang/String;", "targetDate", "", "i", "(Ljava/util/Date;Ljava/util/Date;)I", "e", "d", "j", "(Ljava/util/Date;)Ljava/util/Date;", "k", "day", "a", "(Ljava/util/Date;I)Ljava/util/Date;", "minute", "b", "toDate", "", "h", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "endAt", "LPa/a;", "c", "(Ljava/util/Date;Ljava/util/Date;)LPa/a;", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "f", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/concurrent/TimeUnit;)Z", "g", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5737p {
    public static final Date a(Date date, int i10) {
        C4448t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, i10);
        Date time = calendar.getTime();
        C4448t.e(time, "getTime(...)");
        return time;
    }

    public static final Date b(Date date, int i10) {
        C4448t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(12, i10);
        Date time = calendar.getTime();
        C4448t.e(time, "getTime(...)");
        return time;
    }

    public static final a<Date> c(Date date, Date endAt) {
        C4448t.f(date, "<this>");
        C4448t.f(endAt, "endAt");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(10, -1);
        Date time = calendar.getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(endAt);
        calendar2.add(10, 1);
        Date time2 = calendar2.getTime();
        C4448t.c(time);
        C4448t.c(time2);
        return f.b(time, time2);
    }

    public static final boolean d(Date date, Date anotherDate) {
        C4448t.f(date, "<this>");
        C4448t.f(anotherDate, "anotherDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(anotherDate);
        C4448t.c(calendar);
        C4448t.c(calendar2);
        return C5715e.a(calendar, calendar2);
    }

    public static final boolean e(Date date, Date anotherDate) {
        C4448t.f(date, "<this>");
        C4448t.f(anotherDate, "anotherDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(anotherDate);
        C4448t.c(calendar);
        C4448t.c(calendar2);
        return C5715e.b(calendar, calendar2);
    }

    public static final boolean f(Date date, Date toDate, TimeUnit timeUnit) {
        C4448t.f(date, "<this>");
        C4448t.f(toDate, "toDate");
        C4448t.f(timeUnit, "timeUnit");
        long time = date.getTime();
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        return timeUnit.convert(time, timeUnit2) == timeUnit.convert(toDate.getTime(), timeUnit2);
    }

    public static final String g(Date date, Context context) {
        C4448t.f(date, "<this>");
        C4448t.f(context, "context");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getString(R$string.label_time_format_datetime), Locale.JAPAN);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(date);
        C4448t.e(str, "format(...)");
        return str;
    }

    public static final List<Date> h(Date date, Date toDate) {
        C4448t.f(date, "<this>");
        C4448t.f(toDate, "toDate");
        Date dateJ = j(date);
        int i10 = i(dateJ, j(toDate));
        if (i10 < 0) {
            return C4423q.k();
        }
        return i10 == 0 ? C4423q.e(dateJ) : r.a(dateJ, i10 + 1);
    }

    public static final int i(Date date, Date targetDate) {
        C4448t.f(date, "<this>");
        C4448t.f(targetDate, "targetDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(targetDate);
        C4448t.c(calendar);
        C4448t.c(calendar2);
        return C5715e.c(calendar, calendar2);
    }

    public static final Date j(Date date) {
        C4448t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        C4448t.c(calendar);
        C5715e.e(calendar);
        Date time = calendar.getTime();
        C4448t.e(time, "getTime(...)");
        return time;
    }

    public static final Date k(Date date) {
        C4448t.f(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        C4448t.c(calendar);
        C5715e.f(calendar);
        Date time = calendar.getTime();
        C4448t.e(time, "getTime(...)");
        return time;
    }

    public static final boolean l(Date date, Date anotherDate) {
        C4448t.f(date, "<this>");
        C4448t.f(anotherDate, "anotherDate");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(anotherDate);
        C4448t.c(calendar);
        C4448t.c(calendar2);
        return C5715e.d(calendar, calendar2);
    }

    public static final String m(Date date, Context context) {
        C4448t.f(date, "<this>");
        C4448t.f(context, "context");
        String string = context.getString(R$string.label_date_separated_by_hyphen);
        C4448t.e(string, "getString(...)");
        return O.a(date, string);
    }
}
