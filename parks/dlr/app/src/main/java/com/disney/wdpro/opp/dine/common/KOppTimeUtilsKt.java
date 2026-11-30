package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.commons.x;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0013\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0082\u0004¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001c\u001a\u00020\u000e*\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010 \u001a\u00020\u001f*\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#\"\u0014\u0010%\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#\"\u0014\u0010&\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010#\"\u0014\u0010'\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010#\"\u0014\u0010(\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010#¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commons/x;", "Ljava/text/SimpleDateFormat;", "getShortTwentyFourHoursTimeFormatterForDestination", "(Lcom/disney/wdpro/commons/x;)Ljava/text/SimpleDateFormat;", "getOrderRecyclerDateFormat", "getCampaignStateDateFormat", "getMealPeriodDateFormat", "getOrderPullToRefreshDateFormat", OppStringUtils.EMPTY_STRING, "getDateTimeGMT", "(Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "menuStartTime", "rangeStartTime", "rangeEndTime", OppStringUtils.EMPTY_STRING, "isCurrentTimeInMealPeriodBetweenRange", "(Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "Ljava/util/Date;", "providedDate", "isProvidedTimeInMealPeriodBetweenRange", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", OppStringUtils.EMPTY_STRING, "other", "Lkotlin/ranges/IntRange;", "inclusiveRangeTo", "(II)Lkotlin/ranges/IntRange;", "dateString", "dateFormat", "isToday", "(Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/text/SimpleDateFormat;)Z", "date", OppStringUtils.EMPTY_STRING, "secondsSince", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;)J", "TWENTY_FOUR_HOURS_FORMAT", "Ljava/lang/String;", "ORDER_RECYCLER_DATE_FORMAT", "CAMPAIGN_STATE_DATE_FORMAT", "MEAL_PERIOD_DATE_FORMAT", "ORDER_PULL_TO_REFRESH_DATE_FORMAT", "ORDER_DATE_TIME_GMT_FORMAT", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KOppTimeUtilsKt {

    @NotNull
    private static final String CAMPAIGN_STATE_DATE_FORMAT = "dd-MM-yyyy";

    @NotNull
    private static final String MEAL_PERIOD_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    private static final String ORDER_DATE_TIME_GMT_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'GMT'Z";

    @NotNull
    private static final String ORDER_PULL_TO_REFRESH_DATE_FORMAT = "MMM d, yyyy 'at' HH:mm a";

    @NotNull
    private static final String ORDER_RECYCLER_DATE_FORMAT = "MMMM dd";

    @NotNull
    private static final String TWENTY_FOUR_HOURS_FORMAT = "HH:mm";

    @NotNull
    public static final SimpleDateFormat getCampaignStateDateFormat(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(CAMPAIGN_STATE_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @Nullable
    public static final String getDateTimeGMT(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(ORDER_DATE_TIME_GMT_FORMAT);
        if (simpleDateFormatB != null) {
            return simpleDateFormatB.format(xVar.i().getTime());
        }
        return null;
    }

    @NotNull
    public static final SimpleDateFormat getMealPeriodDateFormat(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(MEAL_PERIOD_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final SimpleDateFormat getOrderPullToRefreshDateFormat(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(ORDER_PULL_TO_REFRESH_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final SimpleDateFormat getOrderRecyclerDateFormat(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(ORDER_RECYCLER_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    @NotNull
    public static final SimpleDateFormat getShortTwentyFourHoursTimeFormatterForDestination(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b("HH:mm");
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }

    private static final IntRange inclusiveRangeTo(int i, int i2) {
        return new IntRange(i, i2);
    }

    public static final boolean isCurrentTimeInMealPeriodBetweenRange(@NotNull x xVar, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "menuStartTime");
        Intrinsics.checkNotNullParameter(str2, "rangeStartTime");
        Intrinsics.checkNotNullParameter(str3, "rangeEndTime");
        Date time = xVar.i().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return isProvidedTimeInMealPeriodBetweenRange(xVar, time, str, str2, str3);
    }

    public static final boolean isProvidedTimeInMealPeriodBetweenRange(@NotNull x xVar, @NotNull Date date, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(date, "providedDate");
        Intrinsics.checkNotNullParameter(str, "menuStartTime");
        Intrinsics.checkNotNullParameter(str2, "rangeStartTime");
        Intrinsics.checkNotNullParameter(str3, "rangeEndTime");
        try {
            OppTime oppTimeSplit24HourFormatTime = OppDineUtils.split24HourFormatTime(str);
            OppTime oppTimeSplit24HourFormatTime2 = OppDineUtils.split24HourFormatTime(str2);
            OppTime oppTimeSplit24HourFormatTime3 = OppDineUtils.split24HourFormatTime(str3);
            if (oppTimeSplit24HourFormatTime != null && oppTimeSplit24HourFormatTime2 != null && oppTimeSplit24HourFormatTime3 != null) {
                if (oppTimeSplit24HourFormatTime3.getHours() < oppTimeSplit24HourFormatTime2.getHours()) {
                    oppTimeSplit24HourFormatTime3.increaseHoursByOneDay();
                } else {
                    if (oppTimeSplit24HourFormatTime2.getHours() < oppTimeSplit24HourFormatTime.getHours()) {
                        oppTimeSplit24HourFormatTime2.increaseHoursByOneDay();
                    }
                    if (oppTimeSplit24HourFormatTime3.getHours() < oppTimeSplit24HourFormatTime.getHours()) {
                        oppTimeSplit24HourFormatTime3.increaseHoursByOneDay();
                    }
                }
                Calendar calendarI = xVar.i();
                calendarI.setTime(date);
                int i = calendarI.get(11);
                int i2 = calendarI.get(12);
                if (i < oppTimeSplit24HourFormatTime.getHours()) {
                    i += 24;
                }
                int i3 = (i * 60) + i2;
                IntRange intRangeInclusiveRangeTo = inclusiveRangeTo(oppTimeSplit24HourFormatTime2.getTimeInMinutes(), oppTimeSplit24HourFormatTime3.getTimeInMinutes());
                int first = intRangeInclusiveRangeTo.getFirst();
                if (i3 <= intRangeInclusiveRangeTo.getLast() && first <= i3) {
                    return true;
                }
            }
        } catch (ParseException unused) {
        }
        return false;
    }

    public static final boolean isToday(@NotNull x xVar, @Nullable String str, @NotNull SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(simpleDateFormat, "dateFormat");
        if (str != null && str.length() != 0) {
            try {
                Date date = simpleDateFormat.parse(str);
                Calendar calendarI = xVar.i();
                calendarI.setTime(date);
                Calendar calendarI2 = xVar.i();
                if (calendarI2.get(1) == calendarI.get(1) && calendarI2.get(2) == calendarI.get(2) && calendarI2.get(5) == calendarI.get(5)) {
                    return true;
                }
            } catch (ParseException unused) {
            }
        }
        return false;
    }

    public static final long secondsSince(@NotNull x xVar, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        if (date == null) {
            return -1L;
        }
        long timeInMillis = xVar.i().getTimeInMillis() - date.getTime();
        if (timeInMillis >= 0) {
            return TimeUnit.MILLISECONDS.toSeconds(timeInMillis);
        }
        return -1L;
    }
}
