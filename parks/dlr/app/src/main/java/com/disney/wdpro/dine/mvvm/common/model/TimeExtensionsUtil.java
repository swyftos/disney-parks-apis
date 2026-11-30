package com.disney.wdpro.dine.mvvm.common.model;

import android.content.Context;
import android.text.format.DateFormat;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.model.TimeSliderItem;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.google.common.collect.t2;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.time.DurationKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\b\u001a\u0019\u0010\f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\b\u001a\u0019\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\b\u001a\u0019\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0016\u001a\u0019\u0010\u001b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0014\u001a\u0011\u0010\u001c\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0016\u001a+\u0010!\u001a\u00020\u0001*\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010#\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b#\u0010\b\u001a\u0019\u0010#\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0014\u001a\u0011\u0010$\u001a\u00020\u0017*\u00020\u0000¢\u0006\u0004\b$\u0010\u0019\u001a\u0019\u0010%\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u0014\u001a\u0019\u0010&\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b&\u0010\b\u001a\u0019\u0010&\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b&\u0010\u0014\u001a\u0011\u0010'\u001a\u00020\u0017*\u00020\u0000¢\u0006\u0004\b'\u0010\u0019\u001a\u0019\u0010(\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010,\u001a\u00020\u0017*\u00020\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-\u001a\u0011\u0010.\u001a\u00020\u0017*\u00020\u0000¢\u0006\u0004\b.\u0010\u0019\u001a%\u00101\u001a\u00020\u0003*\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u00012\b\u00100\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b1\u00102\u001a\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020403*\u00020\u0000¢\u0006\u0004\b5\u00106\u001a!\u0010:\u001a\u00020\u0001*\u00020\u00002\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u001e¢\u0006\u0004\b:\u0010;\u001a!\u0010=\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u001e¢\u0006\u0004\b=\u0010>\"\u0014\u0010?\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010@\"\u0014\u0010A\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010B\"\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010B\"\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010B\"\u0014\u0010E\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010@\"\u0014\u0010F\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010@\"\u0014\u0010G\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010@\"\u0014\u0010H\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010@\"\u0014\u0010I\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010@¨\u0006J"}, d2 = {"Lcom/disney/wdpro/commons/x;", "Ljava/util/Calendar;", "calendar", "", "isTomorrow", "(Lcom/disney/wdpro/commons/x;Ljava/util/Calendar;)Z", "", "formatShortDayNameCalendar", "(Lcom/disney/wdpro/commons/x;Ljava/util/Calendar;)Ljava/lang/String;", "formatShortMonthCalendar", "format24HourTimeCalendar", "formatServicesDateCalendar", "formatServicesTimeCalendar", "formatShortTimeCalendar", "Ljava/util/Date;", "requestedDate", "isLessThanADay", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;)Z", DineCrashHelper.DINE_RESERVATION_DATE, "formatShortMonthDate", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;)Ljava/lang/String;", "getNowFormattedDate", "(Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Ljava/text/SimpleDateFormat;", "getDateFormatYYYYMMDD", "(Lcom/disney/wdpro/commons/x;)Ljava/text/SimpleDateFormat;", "getDateFormattedYYYYMMDD", "getDateFormattedYYYYMMDDDate", "getDateFormattedHHMM", "calendarDate", "", "hours", "minutes", "buildDateTimeCalendar", "(Lcom/disney/wdpro/commons/x;Ljava/util/Calendar;II)Ljava/util/Calendar;", "formatServiceDateWithSlashCalendar", "createFormatterForServiceDateWithSlash", "formatDateForDiningReservationTime", "formatServiceDateWithHyphenCalendar", "createFormatterForServiceDateWithHyphen", "convertToCalendar", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;)Ljava/util/Calendar;", "Landroid/content/Context;", "context", "getShortTimeFormatterBasedOnSystemSettings", "(Lcom/disney/wdpro/commons/x;Landroid/content/Context;)Ljava/text/SimpleDateFormat;", "getShortTwentyFourHoursTimeFormatter", "cal1", "cal2", "areContiguous", "(Lcom/disney/wdpro/commons/x;Ljava/util/Calendar;Ljava/util/Calendar;)Z", "", "Lcom/disney/wdpro/dine/model/TimeSliderItem;", "getDefaultAvailableTimes", "(Lcom/disney/wdpro/commons/x;)Ljava/util/Set;", "", "timeInMillis", "delta", "deltaHours", "(Lcom/disney/wdpro/commons/x;JI)Ljava/util/Calendar;", "withinMinutes", "isWithinMinutes", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;I)Z", "DAY_IN_MILLIS", "I", "SERVICE_YEAR_MONTH_DAY_WITH_SLASH", "Ljava/lang/String;", "SERVICE_YEAR_MONTH_DAY_WITH_HYPHEN", "TWENTY_FOUR_HOURS_FORMAT", "THIRTY_MINUTES", "DEFAULT_AVAILABLE_TIME_START_HOUR", "DEFAULT_AVAILABLE_TIME_START_MINUTE", "DEFAULT_AVAILABLE_TIME_END_HOUR", "DEFAULT_AVAILABLE_TIME_END_MINUTE", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "TimeExtensionsUtil")
@SourceDebugExtension({"SMAP\nTimeExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/TimeExtensionsUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
public final class TimeExtensionsUtil {
    public static final int DAY_IN_MILLIS = 86400000;
    public static final int DEFAULT_AVAILABLE_TIME_END_HOUR = 20;
    public static final int DEFAULT_AVAILABLE_TIME_END_MINUTE = 30;
    public static final int DEFAULT_AVAILABLE_TIME_START_HOUR = 9;
    public static final int DEFAULT_AVAILABLE_TIME_START_MINUTE = 0;

    @NotNull
    public static final String SERVICE_YEAR_MONTH_DAY_WITH_HYPHEN = "yyyy-MM-dd";

    @NotNull
    public static final String SERVICE_YEAR_MONTH_DAY_WITH_SLASH = "yyyy/MM/dd";
    public static final int THIRTY_MINUTES = 30;

    @NotNull
    public static final String TWENTY_FOUR_HOURS_FORMAT = "HH:mm";

    public static final boolean areContiguous(@NotNull x xVar, @Nullable Calendar calendar, @Nullable Calendar calendar2) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        return (calendar == null || calendar2 == null || Math.abs(xVar.f(calendar.getTime(), calendar2.getTime())) > 1) ? false : true;
    }

    @NotNull
    public static final Calendar buildDateTimeCalendar(@NotNull x xVar, @Nullable Calendar calendar, int i, int i2) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        if (calendar == null) {
            Calendar calendarI = xVar.i();
            Intrinsics.checkNotNullExpressionValue(calendarI, "getCalendar(...)");
            return calendarI;
        }
        Calendar calendarI2 = xVar.i();
        Intrinsics.checkNotNull(calendarI2);
        CalendarExtensionsKt.setYear(calendarI2, CalendarExtensionsKt.getYear(calendar));
        CalendarExtensionsKt.setMonth(calendarI2, CalendarExtensionsKt.getMonth(calendar));
        CalendarExtensionsKt.setDay(calendarI2, CalendarExtensionsKt.getDay(calendar));
        CalendarExtensionsKt.setHours(calendarI2, i);
        CalendarExtensionsKt.setMinutes(calendarI2, i2);
        CalendarExtensionsKt.setSeconds(calendarI2, 0);
        CalendarExtensionsKt.setMillis(calendarI2, 0);
        Intrinsics.checkNotNullExpressionValue(calendarI2, "apply(...)");
        return calendarI2;
    }

    @NotNull
    public static final Calendar convertToCalendar(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        Calendar calendarI = xVar.i();
        calendarI.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return calendarI;
    }

    @NotNull
    public static final SimpleDateFormat createFormatterForServiceDateWithHyphen(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b("yyyy-MM-dd");
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final SimpleDateFormat createFormatterForServiceDateWithSlash(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(SERVICE_YEAR_MONTH_DAY_WITH_SLASH);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final Calendar deltaHours(@NotNull x xVar, long j, int i) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Object objClone = xVar.i().clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        calendar.setTimeInMillis(j);
        calendar.add(11, i);
        return calendar;
    }

    @NotNull
    public static final String format24HourTimeCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.b(TWENTY_FOUR_HOURS_FORMAT).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatDateForDiningReservationTime(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        String str = xVar.m().format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatServiceDateWithHyphenCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return formatServiceDateWithHyphenCalendar(xVar, time);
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
    public static final String formatServicesDateCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.y().format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatServicesTimeCalendar(@NotNull x xVar, @NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        String str = xVar.z().format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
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
    public static final String formatShortMonthDate(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        Calendar calendarI = xVar.i();
        calendarI.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendarI, "apply(...)");
        return formatShortMonthCalendar(xVar, calendarI);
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
    public static final SimpleDateFormat getDateFormatYYYYMMDD(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b("YYYY-MM-dd");
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final String getDateFormattedHHMM(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = xVar.b(TWENTY_FOUR_HOURS_FORMAT).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getDateFormattedYYYYMMDD(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = getDateFormatYYYYMMDD(xVar).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String getDateFormattedYYYYMMDDDate(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        String str = getDateFormatYYYYMMDD(xVar).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final Set<TimeSliderItem> getDefaultAvailableTimes(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        TreeSet treeSetO = t2.o();
        Calendar calendarI = xVar.i();
        calendarI.set(11, 9);
        calendarI.set(12, 0);
        Calendar calendarI2 = xVar.i();
        calendarI2.set(11, 20);
        calendarI2.set(12, 30);
        do {
            Object objClone = calendarI.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
            treeSetO.add(new TimeSliderItem(new TimeIntervalDineTime((Calendar) objClone)));
            calendarI.add(12, 30);
        } while (calendarI.before(calendarI2));
        treeSetO.add(new TimeSliderItem(new TimeIntervalDineTime(calendarI2)));
        Intrinsics.checkNotNull(treeSetO);
        return treeSetO;
    }

    @NotNull
    public static final String getNowFormattedDate(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String str = xVar.b(SERVICE_YEAR_MONTH_DAY_WITH_SLASH).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final SimpleDateFormat getShortTimeFormatterBasedOnSystemSettings(@NotNull x xVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (DateFormat.is24HourFormat(context)) {
            SimpleDateFormat simpleDateFormatB = xVar.b(TWENTY_FOUR_HOURS_FORMAT);
            Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
            return simpleDateFormatB;
        }
        SimpleDateFormat simpleDateFormatC = xVar.C();
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatC, "getShortTimeFormatter(...)");
        return simpleDateFormatC;
    }

    @NotNull
    public static final SimpleDateFormat getShortTwentyFourHoursTimeFormatter(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(TWENTY_FOUR_HOURS_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    public static final boolean isLessThanADay(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, "requestedDate");
        return Math.abs(date.getTime() - xVar.i().getTime().getTime()) < DurationKt.MILLIS_IN_DAY;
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
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        return TimeUnit.MINUTES.convert(Math.abs(xVar.i().getTime().getTime() - date.getTime()), TimeUnit.MILLISECONDS) < ((long) i);
    }

    @NotNull
    public static final String formatServiceDateWithHyphenCalendar(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        String str = createFormatterForServiceDateWithHyphen(xVar).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public static final String formatServiceDateWithSlashCalendar(@NotNull x xVar, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, DineCrashHelper.DINE_RESERVATION_DATE);
        String str = createFormatterForServiceDateWithSlash(xVar).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
