package com.disney.wdpro.recommender.services.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 S2\u00020\u0001:\u0001SJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010 \u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!JA\u0010\"\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH&¢\u0006\u0004\b(\u0010%J\u0017\u0010)\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH&¢\u0006\u0004\b)\u0010%J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH&¢\u0006\u0004\b+\u0010%J;\u00100\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b2\u00103J-\u00104\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010\r2\b\u0010.\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u00020\rH&¢\u0006\u0004\b7\u00108J-\u0010:\u001a\u0004\u0018\u00010\r2\b\u00106\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\u0006\u00109\u001a\u00020\nH&¢\u0006\u0004\b:\u0010;J'\u0010>\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010=\u001a\u00020\rH&¢\u0006\u0004\b>\u0010?J)\u0010C\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020F2\b\u0010E\u001a\u0004\u0018\u00010B2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u00020F2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020F2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\bK\u0010JJ\u0017\u0010L\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\bL\u0010%J\u0017\u0010N\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020MH&¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020MH&¢\u0006\u0004\bP\u0010OJ\u0017\u0010Q\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020MH&¢\u0006\u0004\bQ\u0010OJ\u0017\u0010R\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bR\u0010\u0005¨\u0006TÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "", "Ljava/util/Date;", RecommenderServiceConstants.DATE, "serverDayStart", "(Ljava/util/Date;)Ljava/util/Date;", "serverTodayStart", "()Ljava/util/Date;", "day1Date", "day2Date", "", "differenceBetweenDays", "(Ljava/util/Date;Ljava/util/Date;)I", "", "hh_mm_ss", "format", "", "getMillisFromHHmmss", "(Ljava/lang/String;Ljava/lang/String;)J", "parseServerDate", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "dateMillis", "Ljava/util/TimeZone;", "appliedTimeZone", "formatServerDate", "(JLjava/lang/String;Ljava/util/TimeZone;)Ljava/lang/String;", "dateInput", "dateFormat", "timeInput", "timeFormat", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "makeDateFromDateAndTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)Ljava/util/Date;", "safeMakeDateFromDateAndTime", "hh_mm_aa", "convertTimeHHmmaaToHHmmss", "(Ljava/lang/String;)Ljava/lang/String;", "convertTimeHHmmssToHHmmaa", "yyyy_mm_dd", "convertDateYyyyMmDdToMmmmDYyyy", "convertDateYyyyMmDdToMmmmD", "input", "convertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy", "startDate", "endDate", RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "differenceBetweenHoursFromDaysAndItsTimes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)I", "convertTimeHHmmaaToHHmm", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "determineSearchTimeWindowFromStartTime", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)Ljava/lang/Integer;", "dateString", "convertTimeStringtoTimeLong", "(Ljava/util/Date;Ljava/lang/String;)J", "incrementAmount", "incrementDate", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "timeInMillis", "displayFormat", "retrieveDisplayTimeFromTimeInMillis", "(Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;", RecommenderServiceConstants.START_DATE_TIME, RecommenderServiceConstants.END_DATE_TIME, "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "convertTimeInMillisToDateTimeRange", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", RecommenderServiceConstants.DATE_TIME_RANGE, "", "isExpired", "(Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/analytics/o;)Z", "isPast", "(Ljava/util/Date;Lcom/disney/wdpro/analytics/o;)Z", "isFutureDay", "sanitizeAnalyticsTimeDate", "Ljava/time/LocalDateTime;", "formatToMonthDay", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "formatToMonthDayYear", "formatTo12hrTime", "removeTimeFromDate", "Companion", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface IDateTimeUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String GENIE_DAY_DATE_SANS_YEAR_DISPLAY_FORMAT = "MMM d";

    @NotNull
    public static final String GENIE_DAY_DATE_YEAR_DISPLAY_FORMAT = "MMM d, yyyy";

    @NotNull
    public static final String GENIE_DAY_TIME_DISPLAY_FORMAT = "h:mm a";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils$Companion;", "", "<init>", "()V", "GENIE_DAY_DATE_YEAR_DISPLAY_FORMAT", "", "GENIE_DAY_DATE_SANS_YEAR_DISPLAY_FORMAT", "GENIE_DAY_TIME_DISPLAY_FORMAT", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String GENIE_DAY_DATE_SANS_YEAR_DISPLAY_FORMAT = "MMM d";

        @NotNull
        public static final String GENIE_DAY_DATE_YEAR_DISPLAY_FORMAT = "MMM d, yyyy";

        @NotNull
        public static final String GENIE_DAY_TIME_DISPLAY_FORMAT = "h:mm a";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ DateTimeRange convertTimeInMillisToDateTimeRange$default(IDateTimeUtils iDateTimeUtils, Long l, Long l2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertTimeInMillisToDateTimeRange");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            l2 = null;
        }
        return iDateTimeUtils.convertTimeInMillisToDateTimeRange(l, l2);
    }

    static /* synthetic */ String formatServerDate$default(IDateTimeUtils iDateTimeUtils, long j, String str, TimeZone timeZone, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatServerDate");
        }
        if ((i & 2) != 0) {
            str = RecommenderServiceConstants.ITINERARY_DATE_FORMAT;
        }
        return iDateTimeUtils.formatServerDate(j, str, timeZone);
    }

    static /* synthetic */ long getMillisFromHHmmss$default(IDateTimeUtils iDateTimeUtils, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMillisFromHHmmss");
        }
        if ((i & 2) != 0) {
            str2 = RecommenderServiceConstants.TIME_SERVER_FORMAT;
        }
        return iDateTimeUtils.getMillisFromHHmmss(str, str2);
    }

    static /* synthetic */ String incrementDate$default(IDateTimeUtils iDateTimeUtils, String str, String str2, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementDate");
        }
        if ((i2 & 2) != 0) {
            str2 = RecommenderServiceConstants.ITINERARY_DATE_FORMAT;
        }
        return iDateTimeUtils.incrementDate(str, str2, i);
    }

    static /* synthetic */ Date makeDateFromDateAndTime$default(IDateTimeUtils iDateTimeUtils, String str, String str2, String str3, String str4, o oVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeDateFromDateAndTime");
        }
        if ((i & 2) != 0) {
            str2 = RecommenderServiceConstants.ITINERARY_DATE_FORMAT;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str4 = RecommenderServiceConstants.TIME_DISPLAY_FORMAT;
        }
        return iDateTimeUtils.makeDateFromDateAndTime(str, str5, str3, str4, oVar);
    }

    static /* synthetic */ Date parseServerDate$default(IDateTimeUtils iDateTimeUtils, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseServerDate");
        }
        if ((i & 2) != 0) {
            str2 = RecommenderServiceConstants.ITINERARY_DATE_FORMAT;
        }
        return iDateTimeUtils.parseServerDate(str, str2);
    }

    static /* synthetic */ String retrieveDisplayTimeFromTimeInMillis$default(IDateTimeUtils iDateTimeUtils, Long l, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: retrieveDisplayTimeFromTimeInMillis");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            str = RecommenderServiceConstants.TIME_DISPLAY_FORMAT;
        }
        return iDateTimeUtils.retrieveDisplayTimeFromTimeInMillis(l, str);
    }

    static /* synthetic */ Date safeMakeDateFromDateAndTime$default(IDateTimeUtils iDateTimeUtils, String str, String str2, String str3, String str4, o oVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: safeMakeDateFromDateAndTime");
        }
        if ((i & 2) != 0) {
            str2 = RecommenderServiceConstants.ITINERARY_DATE_FORMAT;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str4 = RecommenderServiceConstants.TIME_DISPLAY_FORMAT;
        }
        return iDateTimeUtils.safeMakeDateFromDateAndTime(str, str5, str3, str4, oVar);
    }

    @NotNull
    String convertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy(@NotNull String input);

    @NotNull
    String convertDateYyyyMmDdToMmmmD(@NotNull String yyyy_mm_dd);

    @NotNull
    String convertDateYyyyMmDdToMmmmDYyyy(@NotNull String yyyy_mm_dd);

    @NotNull
    String convertTimeHHmmaaToHHmm(@Nullable String hh_mm_aa, @NotNull String format);

    @NotNull
    String convertTimeHHmmaaToHHmmss(@NotNull String hh_mm_aa);

    @NotNull
    String convertTimeHHmmssToHHmmaa(@NotNull String hh_mm_ss);

    @Nullable
    DateTimeRange convertTimeInMillisToDateTimeRange(@Nullable Long startDateTime, @Nullable Long endDateTime);

    long convertTimeStringtoTimeLong(@NotNull Date date, @NotNull String dateString);

    @Nullable
    Integer determineSearchTimeWindowFromStartTime(@Nullable String startDate, @Nullable String startTime, @NotNull o crashHelper);

    int differenceBetweenDays(@NotNull Date day1Date, @NotNull Date day2Date);

    int differenceBetweenHoursFromDaysAndItsTimes(@Nullable String startDate, @Nullable String endDate, @NotNull String startTime, @NotNull String endTime, @NotNull o crashHelper);

    @NotNull
    String formatServerDate(long dateMillis, @NotNull String format, @NotNull TimeZone appliedTimeZone);

    @NotNull
    String formatTo12hrTime(@NotNull LocalDateTime date);

    @NotNull
    String formatToMonthDay(@NotNull LocalDateTime date);

    @NotNull
    String formatToMonthDayYear(@NotNull LocalDateTime date);

    long getMillisFromHHmmss(@NotNull String hh_mm_ss, @NotNull String format);

    @Nullable
    String incrementDate(@Nullable String dateString, @NotNull String dateFormat, int incrementAmount);

    boolean isExpired(@Nullable DateTimeRange dateTimeRange, @NotNull o crashHelper);

    boolean isFutureDay(@Nullable Date date, @NotNull o crashHelper);

    boolean isPast(@Nullable Date date, @NotNull o crashHelper);

    @NotNull
    Date makeDateFromDateAndTime(@Nullable String dateInput, @NotNull String dateFormat, @Nullable String timeInput, @NotNull String timeFormat, @NotNull o crashHelper);

    @NotNull
    Date parseServerDate(@NotNull String date, @NotNull String format);

    @NotNull
    Date removeTimeFromDate(@NotNull Date date);

    @Nullable
    String retrieveDisplayTimeFromTimeInMillis(@Nullable Long timeInMillis, @NotNull String displayFormat);

    @Nullable
    Date safeMakeDateFromDateAndTime(@Nullable String dateInput, @NotNull String dateFormat, @Nullable String timeInput, @NotNull String timeFormat, @NotNull o crashHelper);

    @NotNull
    String sanitizeAnalyticsTimeDate(@NotNull String date);

    @NotNull
    Date serverDayStart(@NotNull Date date);

    @NotNull
    Date serverTodayStart();
}
