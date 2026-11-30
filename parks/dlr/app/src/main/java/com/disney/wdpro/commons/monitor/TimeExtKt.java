package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.commons.x;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\t\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a!\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0013\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0013\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u000e*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0010\u001a\u0019\u0010\u0017\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u0019\u0010\u0018\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0014\u001a\u0019\u0010\u0019\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0014\u001a\u0019\u0010\u001a\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0014\u001a\u0019\u0010\u001b\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 \u001a\u0011\u0010!\u001a\u00020\u000e*\u00020\u0000¢\u0006\u0004\b!\u0010\u0010\"\u0014\u0010\"\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010#\"\u0014\u0010%\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006&"}, d2 = {"Lcom/disney/wdpro/commons/x;", "", "getDateFormattedYYYYMMDD", "(Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "getDateFormattedHHMM", "getDateFormattedHMMA", "getNowFormattedDate", "Ljava/util/Date;", "date", "", "withinMinutes", "", "isWithinMinutes", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;I)Z", "Ljava/text/SimpleDateFormat;", "getWalkUpReservationServiceFormatter", "(Lcom/disney/wdpro/commons/x;)Ljava/text/SimpleDateFormat;", "Ljava/util/Calendar;", "calendar", "formatServiceDateWithSlashCalendar", "(Lcom/disney/wdpro/commons/x;Ljava/util/Calendar;)Ljava/lang/String;", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;)Ljava/lang/String;", "createFormatterForServiceDateWithSlash", "format24HourTimeCalendar", "formatShortTimeCalendar", "formatShortDayNameCalendar", "formatShortMonthCalendar", "isTomorrow", "(Lcom/disney/wdpro/commons/x;Ljava/util/Calendar;)Z", "", "thresholdInMillis", "isBeforeTimeInMillis", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;J)Z", "getCheckInStatusDateTimeFormatter", "SELF_CHECK_IN_SERVICE_CREATION_DATE_FORMAT", "Ljava/lang/String;", "SERVICE_YEAR_MONTH_DAY_WITH_SLASH", "GET_CHECK_IN_STATUS_DATE_FORMAT", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TimeExtKt {

    @NotNull
    private static final String GET_CHECK_IN_STATUS_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    @NotNull
    public static final String SELF_CHECK_IN_SERVICE_CREATION_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ssZ";

    @NotNull
    public static final String SERVICE_YEAR_MONTH_DAY_WITH_SLASH = "yyyy/MM/dd";

    @NotNull
    public static final SimpleDateFormat createFormatterForServiceDateWithSlash(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(SERVICE_YEAR_MONTH_DAY_WITH_SLASH);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final String format24HourTimeCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.b("HH:mm").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatServiceDateWithSlashCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return formatServiceDateWithSlashCalendar(xVar, time);
    }

    @NotNull
    public static final String formatShortDayNameCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.b("EEE").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatShortMonthCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.b("MMM d, yyyy").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatShortTimeCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.C().format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final SimpleDateFormat getCheckInStatusDateTimeFormatter(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(GET_CHECK_IN_STATUS_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final String getDateFormattedHHMM(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = xVar.b("HH:mm").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getDateFormattedHMMA(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = xVar.b("h:mm a").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getDateFormattedYYYYMMDD(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = xVar.b("YYYY-MM-dd").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getNowFormattedDate(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = xVar.b(SERVICE_YEAR_MONTH_DAY_WITH_SLASH).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final SimpleDateFormat getWalkUpReservationServiceFormatter(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(SELF_CHECK_IN_SERVICE_CREATION_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    public static final boolean isBeforeTimeInMillis(@NotNull x xVar, @NotNull Date date, long j) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return Math.abs(xVar.i().getTimeInMillis() - date.getTime()) < j;
    }

    public static final boolean isTomorrow(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Calendar calendarI = xVar.i();
        calendarI.add(5, 1);
        return calendarI.get(1) == calendar.get(1) && calendarI.get(6) == calendar.get(6);
    }

    public static final boolean isWithinMinutes(@NotNull x xVar, @NotNull Date date, int i) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return TimeUnit.MINUTES.convert(Math.abs(xVar.i().getTime().getTime() - date.getTime()), TimeUnit.MILLISECONDS) < ((long) i);
    }

    @NotNull
    public static final String formatServiceDateWithSlashCalendar(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        String str = createFormatterForServiceDateWithSlash(xVar).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
