package p311xa;

import java.util.Calendar;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Ljava/util/Calendar;", "anotherCalendar", "", "b", "(Ljava/util/Calendar;Ljava/util/Calendar;)Z", "a", "", "c", "(Ljava/util/Calendar;Ljava/util/Calendar;)I", "e", "(Ljava/util/Calendar;)Ljava/util/Calendar;", "f", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5715e {
    public static final boolean a(Calendar calendar, Calendar anotherCalendar) {
        C4448t.f(calendar, "<this>");
        C4448t.f(anotherCalendar, "anotherCalendar");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        anotherCalendar.set(11, 0);
        anotherCalendar.set(12, 0);
        anotherCalendar.set(13, 0);
        anotherCalendar.set(14, 0);
        return calendar.after(anotherCalendar);
    }

    public static final boolean b(Calendar calendar, Calendar anotherCalendar) {
        C4448t.f(calendar, "<this>");
        C4448t.f(anotherCalendar, "anotherCalendar");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        anotherCalendar.set(11, 0);
        anotherCalendar.set(12, 0);
        anotherCalendar.set(13, 0);
        anotherCalendar.set(14, 0);
        return calendar.before(anotherCalendar);
    }

    public static final int c(Calendar calendar, Calendar anotherCalendar) {
        C4448t.f(calendar, "<this>");
        C4448t.f(anotherCalendar, "anotherCalendar");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        anotherCalendar.set(11, 0);
        anotherCalendar.set(12, 0);
        anotherCalendar.set(13, 0);
        anotherCalendar.set(14, 0);
        return (int) ((anotherCalendar.getTimeInMillis() - calendar.getTimeInMillis()) / ((long) 86400000));
    }

    public static final boolean d(Calendar calendar, Calendar anotherCalendar) {
        C4448t.f(calendar, "<this>");
        C4448t.f(anotherCalendar, "anotherCalendar");
        return calendar.get(1) == anotherCalendar.get(1) && calendar.get(2) == anotherCalendar.get(2) && calendar.get(5) == anotherCalendar.get(5);
    }

    public static final Calendar e(Calendar calendar) {
        C4448t.f(calendar, "<this>");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static final Calendar f(Calendar calendar) {
        C4448t.f(calendar, "<this>");
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar;
    }
}
