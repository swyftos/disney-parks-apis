package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u00020\u0010*\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0007*\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u0017\u001a\u00020\u0007*\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0017\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"\u001a?\u0010*\u001a\u0004\u0018\u00010\u0000*\u00020#2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020(0'H\u0080\bø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a'\u0010*\u001a\u0004\u0018\u00010\u0000*\u00020#2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$H\u0000¢\u0006\u0004\b*\u0010,\"\u0014\u0010-\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006/"}, d2 = {"Ljava/util/Date;", "Ljava/util/Calendar;", "toCalendar", "(Ljava/util/Date;)Ljava/util/Calendar;", "dayStart", "(Ljava/util/Date;)Ljava/util/Date;", "date", "", "daysToDate", "(Ljava/util/Date;Ljava/util/Date;)I", "Lcom/disney/wdpro/commons/x;", "startDate", RecommenderConstants.END_DATE, "", "isBetween", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;Ljava/util/Date;)Z", "", "toDate", "(Ljava/lang/Long;)Ljava/util/Date;", "time", "orTodayTrimedTime", "(Lcom/disney/wdpro/commons/x;Ljava/lang/Long;)J", "endTime", "daysBetweenTodayAnd", "(Lcom/disney/wdpro/commons/x;Ljava/lang/Long;)I", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;)I", "Ljava/util/TimeZone;", "newZone", "applyDefaultTimeZoneTo", "(Ljava/util/Date;Ljava/util/TimeZone;)Ljava/util/Date;", "isFutureDate", "(Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Z", "oldZone", "rawOffsetBetweenTimezones", "(Ljava/util/TimeZone;Ljava/util/TimeZone;)I", "Ljava/text/SimpleDateFormat;", "", "source", "errorMessage", "Lkotlin/Function1;", "", "action", "parseCatching", "(Ljava/text/SimpleDateFormat;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/Date;", "(Ljava/text/SimpleDateFormat;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "PARSE_ERROR_MESSAGE", "Ljava/lang/String;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateTimeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeUtils.kt\ncom/disney/wdpro/recommender/core/utils/DateTimeUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
public final class DateTimeUtilsKt {

    @NotNull
    public static final String PARSE_ERROR_MESSAGE = "==== Error parsing date string";

    @NotNull
    public static final Date applyDefaultTimeZoneTo(@NotNull Date date, @NotNull TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(timeZone, "newZone");
        long time = date.getTime();
        TimeZone timeZone2 = TimeZone.getDefault();
        Intrinsics.checkNotNullExpressionValue(timeZone2, "getDefault(...)");
        return new Date(time + ((long) rawOffsetBetweenTimezones(timeZone2, timeZone)));
    }

    @NotNull
    public static final Date dayStart(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Calendar calendar = toCalendar(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public static final int daysBetweenTodayAnd(@NotNull x xVar, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        if (l != null) {
            return xVar.f(xVar.w(), new Date(l.longValue()));
        }
        return 0;
    }

    public static final int daysToDate(@NotNull Date date, @NotNull Date date2) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(date2, "date");
        return (int) TimeUnit.MILLISECONDS.toDays(date2.getTime() - date.getTime());
    }

    public static final boolean isBetween(@NotNull x xVar, @NotNull Date date, @NotNull Date date2) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, "startDate");
        Intrinsics.checkNotNullParameter(date2, RecommenderConstants.END_DATE);
        Date time = xVar.i().getTime();
        return time.after(date) && time.before(date2);
    }

    public static final boolean isFutureDate(@NotNull Date date, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "time");
        return xVar.i().getTime().before(date);
    }

    public static final long orTodayTrimedTime(@NotNull x xVar, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        return l != null ? l.longValue() : xVar.w().getTime();
    }

    @Nullable
    public static final Date parseCatching(@NotNull SimpleDateFormat simpleDateFormat, @NotNull String str, @NotNull String str2, @NotNull Function1<? super Date, Unit> function1) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "source");
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        Intrinsics.checkNotNullParameter(function1, "action");
        Date catching = parseCatching(simpleDateFormat, str, str2);
        if (catching == null) {
            return null;
        }
        function1.invoke(catching);
        return catching;
    }

    public static /* synthetic */ Date parseCatching$default(SimpleDateFormat simpleDateFormat, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = PARSE_ERROR_MESSAGE;
        }
        Intrinsics.checkNotNullParameter(simpleDateFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "source");
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        Intrinsics.checkNotNullParameter(function1, "action");
        Date catching = parseCatching(simpleDateFormat, str, str2);
        if (catching == null) {
            return null;
        }
        function1.invoke(catching);
        return catching;
    }

    private static final int rawOffsetBetweenTimezones(TimeZone timeZone, TimeZone timeZone2) {
        return timeZone.getRawOffset() - timeZone2.getRawOffset();
    }

    @NotNull
    public static final Calendar toCalendar(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Intrinsics.checkNotNullExpressionValue(calendar, "also(...)");
        return calendar;
    }

    @Nullable
    public static final Date toDate(@Nullable Long l) {
        if (l != null) {
            return new Date(l.longValue());
        }
        return null;
    }

    public static final int daysBetweenTodayAnd(@NotNull x xVar, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        if (date != null) {
            return xVar.f(xVar.w(), date);
        }
        return 0;
    }

    @Nullable
    public static final Date parseCatching(@NotNull SimpleDateFormat simpleDateFormat, @NotNull String str, @NotNull String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(simpleDateFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "source");
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(simpleDateFormat.parse(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Date) obj;
    }

    public static /* synthetic */ Date parseCatching$default(SimpleDateFormat simpleDateFormat, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = PARSE_ERROR_MESSAGE;
        }
        return parseCatching(simpleDateFormat, str, str2);
    }
}
