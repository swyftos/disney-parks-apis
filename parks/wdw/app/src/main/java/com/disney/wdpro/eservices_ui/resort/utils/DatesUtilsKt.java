package com.disney.wdpro.eservices_ui.resort.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0005\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005\u001a\u001a\u0010\t\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\f"}, d2 = {"formatToGMT", "", "Ljava/util/Date;", "formatServerToGMT", "nextDayFromCalendar", "Ljava/util/Calendar;", "isEqualTo", "", "date", "isDateBetween", CountdownAnalyticsUtils.START_DATE_KEY, "endDate", "resort-ui_keyRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DatesUtilsKt {
    @Nullable
    public static final Date formatServerToGMT(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new SimpleDateFormat("dd MMM yyyy kk:mm:ss", Locale.US).parse(date.toGMTString());
    }

    @NotNull
    public static final String formatToGMT(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean isDateBetween(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull Calendar calendar3) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        Intrinsics.checkNotNullParameter(calendar2, CountdownAnalyticsUtils.START_DATE_KEY);
        Intrinsics.checkNotNullParameter(calendar3, "endDate");
        Calendar calendar4 = Calendar.getInstance();
        calendar4.set(calendar2.get(1), calendar2.get(2), nextDayFromCalendar(calendar2).get(5));
        Calendar calendar5 = Calendar.getInstance();
        calendar5.set(calendar3.get(1), calendar3.get(2), calendar3.get(5));
        Calendar calendar6 = Calendar.getInstance();
        calendar6.set(1, calendar.get(1));
        calendar6.set(2, calendar.get(2));
        calendar6.set(5, calendar.get(5));
        long timeInMillis = calendar4.getTimeInMillis();
        long timeInMillis2 = calendar5.getTimeInMillis();
        long timeInMillis3 = calendar6.getTimeInMillis();
        return timeInMillis <= timeInMillis3 && timeInMillis3 <= timeInMillis2;
    }

    public static final boolean isEqualTo(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        Intrinsics.checkNotNullParameter(calendar2, "date");
        Calendar calendar3 = Calendar.getInstance();
        Calendar calendar4 = Calendar.getInstance();
        calendar3.set(1, calendar.get(1));
        calendar3.set(2, calendar.get(2));
        calendar3.set(5, calendar.get(5));
        calendar4.set(1, calendar2.get(1));
        calendar4.set(2, calendar2.get(2));
        calendar4.set(5, calendar2.get(5));
        return Intrinsics.areEqual(calendar3, calendar4);
    }

    @NotNull
    public static final Calendar nextDayFromCalendar(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendar.getTime());
        calendar2.add(6, 1);
        Intrinsics.checkNotNull(calendar2);
        return calendar2;
    }
}
