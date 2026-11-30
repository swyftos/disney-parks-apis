package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.ext.TimeExtKt;
import com.disney.wdpro.recommender.RecommenderBlankDateException;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.newrelic.agent.android.NewRelic;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010$\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J=\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010)J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010)J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u0010)J;\u00104\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\u00112\b\u00101\u001a\u0004\u0018\u00010\u00112\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b6\u00107J-\u00108\u001a\u0004\u0018\u00010\u000e2\b\u00100\u001a\u0004\u0018\u00010\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0011H\u0010¢\u0006\u0004\b>\u0010)J+\u0010A\u001a\u0004\u0018\u00010\u00112\b\u0010:\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u0004\u0018\u00010\u00112\b\u0010C\u001a\u0004\u0018\u00010\u00142\u0006\u0010D\u001a\u00020\u0011H\u0016¢\u0006\u0004\bE\u0010FJ%\u0010J\u001a\u0004\u0018\u00010I2\b\u0010G\u001a\u0004\u0018\u00010\u00142\b\u0010H\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010I2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010OJ!\u0010P\u001a\u00020M2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020M2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bR\u0010QJ\u0017\u0010S\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010)J\u0017\u0010U\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020TH\u0016¢\u0006\u0004\bW\u0010VJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020TH\u0016¢\u0006\u0004\bX\u0010VJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bY\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010Z¨\u0006["}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Date;", "date", "serverDayStart", "(Ljava/util/Date;)Ljava/util/Date;", "serverTodayStart", "()Ljava/util/Date;", "day1Date", "day2Date", "", "differenceBetweenDays", "(Ljava/util/Date;Ljava/util/Date;)I", "", "hh_mm_ss", "format", "", "getMillisFromHHmmss", "(Ljava/lang/String;Ljava/lang/String;)J", "parseServerDate", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "dateMillis", "Ljava/util/TimeZone;", "appliedTimeZone", "formatServerDate", "(JLjava/lang/String;Ljava/util/TimeZone;)Ljava/lang/String;", "dateInput", "dateFormat", "timeInput", "timeFormat", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "makeDateFromDateAndTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)Ljava/util/Date;", "safeMakeDateFromDateAndTime", "hh_mm_aa", "convertTimeHHmmaaToHHmmss", "(Ljava/lang/String;)Ljava/lang/String;", "convertTimeHHmmssToHHmmaa", "yyyy_mm_dd", "convertDateYyyyMmDdToMmmmDYyyy", "convertDateYyyyMmDdToMmmmD", "input", "convertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy", "startDate", RecommenderConstants.END_DATE, "startTime", "endTime", "differenceBetweenHoursFromDaysAndItsTimes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)I", "convertTimeHHmmaaToHHmm", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "determineSearchTimeWindowFromStartTime", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)Ljava/lang/Integer;", "dateString", "convertTimeStringtoTimeLong", "(Ljava/util/Date;Ljava/lang/String;)J", "timeString", "normalizeAmPm$recommender_lib_release", "normalizeAmPm", "incrementAmount", "incrementDate", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "timeInMillis", "displayFormat", "retrieveDisplayTimeFromTimeInMillis", "(Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;", "startDateTime", "endDateTime", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "convertTimeInMillisToDateTimeRange", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "dateTimeRange", "", "isExpired", "(Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/analytics/o;)Z", "isPast", "(Ljava/util/Date;Lcom/disney/wdpro/analytics/o;)Z", "isFutureDay", "sanitizeAnalyticsTimeDate", "Ljava/time/LocalDateTime;", "formatToMonthDay", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "formatToMonthDayYear", "formatTo12hrTime", "removeTimeFromDate", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateTimeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeUtils.kt\ncom/disney/wdpro/recommender/core/utils/DateTimeUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
public class DateTimeUtils implements IDateTimeUtils {
    public static final int $stable = 8;

    @NotNull
    private final x time;

    @Inject
    public DateTimeUtils(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    @NotNull
    public String convertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            if (input.length() <= 0) {
                return "";
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy", this.time.r());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderConstants.ITINERARY_DAY_OF_WEEK_DISPLAY_FORMAT, this.time.r());
            Date date = simpleDateFormat.parse(input);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            String str = simpleDateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            NewRelic.recordHandledException(e);
            return "";
        }
    }

    @NotNull
    public String convertDateYyyyMmDdToMmmmD(@NotNull String yyyy_mm_dd) {
        Intrinsics.checkNotNullParameter(yyyy_mm_dd, "yyyy_mm_dd");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", this.time.r());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderConstants.ITINERARY_DATE_SANS_YEAR_DISPLAY_FORMAT, this.time.r());
            Date date = simpleDateFormat.parse(yyyy_mm_dd);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            String str = simpleDateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            NewRelic.recordHandledException(e);
            return "";
        }
    }

    @NotNull
    public String convertDateYyyyMmDdToMmmmDYyyy(@NotNull String yyyy_mm_dd) {
        Intrinsics.checkNotNullParameter(yyyy_mm_dd, "yyyy_mm_dd");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", this.time.r());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderConstants.ITINERARY_DATE_DISPLAY_FORMAT, this.time.r());
            Date date = simpleDateFormat.parse(yyyy_mm_dd);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            String str = simpleDateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            NewRelic.recordHandledException(e);
            return "";
        }
    }

    @NotNull
    public String convertTimeHHmmaaToHHmm(@Nullable String hh_mm_aa, @NotNull String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, this.time.r());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HHmm", this.time.r());
        Date date = null;
        if (Intrinsics.areEqual(format, "hh:mma")) {
            hh_mm_aa = hh_mm_aa != null ? sanitizeAnalyticsTimeDate(hh_mm_aa) : null;
        }
        if (hh_mm_aa != null) {
            try {
                if (hh_mm_aa.length() != 0) {
                    date = simpleDateFormat.parse(hh_mm_aa);
                }
            } catch (ParseException e) {
                NewRelic.recordHandledException(e);
                return "";
            } catch (Exception e2) {
                NewRelic.recordHandledException(e2);
                return "";
            }
        }
        if (date == null) {
            String str = simpleDateFormat2.format(x.v());
            Intrinsics.checkNotNull(str);
            return str;
        }
        String str2 = simpleDateFormat2.format(date);
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @NotNull
    public String convertTimeHHmmaaToHHmmss(@NotNull String hh_mm_aa) {
        Intrinsics.checkNotNullParameter(hh_mm_aa, "hh_mm_aa");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            Date date = simpleDateFormat.parse(hh_mm_aa);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            String str = simpleDateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            NewRelic.recordHandledException(e);
            return "";
        }
    }

    @NotNull
    public String convertTimeHHmmssToHHmmaa(@NotNull String hh_mm_ss) {
        Intrinsics.checkNotNullParameter(hh_mm_ss, "hh_mm_ss");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
            Date date = simpleDateFormat.parse(hh_mm_ss);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            String str = simpleDateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            NewRelic.recordHandledException(e);
            return "";
        }
    }

    @Nullable
    public DateTimeRange convertTimeInMillisToDateTimeRange(@Nullable Long startDateTime, @Nullable Long endDateTime) {
        String serverDate;
        String serverDate2;
        if (startDateTime != null) {
            long jLongValue = startDateTime.longValue();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            serverDate = formatServerDate(jLongValue, "yyyy-MM-dd", timeZoneF);
        } else {
            serverDate = null;
        }
        if (endDateTime != null) {
            long jLongValue2 = endDateTime.longValue();
            TimeZone timeZoneF2 = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF2, "getTimeZone(...)");
            serverDate2 = formatServerDate(jLongValue2, "yyyy-MM-dd", timeZoneF2);
        } else {
            serverDate2 = null;
        }
        String strRetrieveDisplayTimeFromTimeInMillis$default = startDateTime != null ? IDateTimeUtils.retrieveDisplayTimeFromTimeInMillis$default(this, Long.valueOf(startDateTime.longValue()), (String) null, 2, (Object) null) : null;
        String strRetrieveDisplayTimeFromTimeInMillis$default2 = endDateTime != null ? IDateTimeUtils.retrieveDisplayTimeFromTimeInMillis$default(this, Long.valueOf(endDateTime.longValue()), (String) null, 2, (Object) null) : null;
        if ((serverDate == null || StringsKt.isBlank(serverDate)) && ((serverDate2 == null || StringsKt.isBlank(serverDate2)) && ((strRetrieveDisplayTimeFromTimeInMillis$default == null || StringsKt.isBlank(strRetrieveDisplayTimeFromTimeInMillis$default)) && (strRetrieveDisplayTimeFromTimeInMillis$default2 == null || StringsKt.isBlank(strRetrieveDisplayTimeFromTimeInMillis$default2))))) {
            return null;
        }
        return new DateTimeRange(serverDate, serverDate2, strRetrieveDisplayTimeFromTimeInMillis$default, strRetrieveDisplayTimeFromTimeInMillis$default2);
    }

    public long convertTimeStringtoTimeLong(@NotNull Date date, @NotNull String dateString) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        if (StringsKt.isBlank(dateString)) {
            return this.time.i().getTimeInMillis();
        }
        Date dateR = this.time.R(date);
        List listSplit$default = StringsKt.split$default(normalizeAmPm$recommender_lib_release(dateString), new String[]{RecommenderConstants.SPACE}, false, 0, 6, (Object) null);
        int i = Integer.parseInt((String) StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{RecommenderConstants.COLON}, false, 0, 6, (Object) null).get(0));
        int i2 = Integer.parseInt((String) StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{RecommenderConstants.COLON}, false, 0, 6, (Object) null).get(1));
        if (Intrinsics.areEqual(listSplit$default.get(1), "PM")) {
            i += 12;
        }
        return this.time.a(this.time.a(dateR, 10, i), 12, i2).getTime();
    }

    @Nullable
    public Integer determineSearchTimeWindowFromStartTime(@Nullable String startDate, @Nullable String startTime, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (startTime != null) {
            try {
                return Integer.valueOf((int) (((IDateTimeUtils.makeDateFromDateAndTime$default(this, startDate, (String) null, startTime, (String) null, crashHelper, 10, (Object) null).getTime() - this.time.i().getTimeInMillis()) / ((long) RecommenderConstants.RECOMMENDATION_VIEW_TYPE)) / ((long) 60)));
            } catch (ParseException e) {
                crashHelper.recordHandledException(new RecommenderBlankDateException(e.getMessage()));
            } catch (Exception e2) {
                crashHelper.recordHandledException(new RecommenderBlankDateException(e2.getMessage()));
                return null;
            }
        }
        return null;
    }

    public int differenceBetweenDays(@NotNull Date day1Date, @NotNull Date day2Date) {
        Intrinsics.checkNotNullParameter(day1Date, "day1Date");
        Intrinsics.checkNotNullParameter(day2Date, "day2Date");
        return (int) TimeUnit.MILLISECONDS.toDays(Math.abs(serverDayStart(day1Date).getTime() - serverDayStart(day2Date).getTime()));
    }

    public int differenceBetweenHoursFromDaysAndItsTimes(@Nullable String startDate, @Nullable String endDate, @NotNull String startTime, @NotNull String endTime, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return (int) ((IDateTimeUtils.makeDateFromDateAndTime$default(this, endDate, (String) null, endTime, (String) null, crashHelper, 10, (Object) null).getTime() - IDateTimeUtils.makeDateFromDateAndTime$default(this, startDate, (String) null, startTime, (String) null, crashHelper, 10, (Object) null).getTime()) / ((long) RecommenderConstants.MILLISECONDS_PER_HOUR));
    }

    @NotNull
    public String formatServerDate(long dateMillis, @NotNull String format, @NotNull TimeZone appliedTimeZone) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(appliedTimeZone, "appliedTimeZone");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, this.time.r());
        simpleDateFormat.setTimeZone(appliedTimeZone);
        String str = simpleDateFormat.format(new Date(dateMillis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public String formatTo12hrTime(@NotNull LocalDateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = DateTimeFormatter.ofPattern("h:mm a").format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public String formatToMonthDay(@NotNull LocalDateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        try {
            String str = DateTimeFormatter.ofPattern(RecommenderConstants.ITINERARY_DATE_SANS_YEAR_DISPLAY_FORMAT).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (ParseException e) {
            Objects.toString(date);
            try {
                NewRelic.recordHandledException(e);
                return "";
            } catch (Exception e2) {
                e2.toString();
                return "";
            }
        }
    }

    @NotNull
    public String formatToMonthDayYear(@NotNull LocalDateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        try {
            String str = DateTimeFormatter.ofPattern(RecommenderConstants.ITINERARY_DATE_DISPLAY_FORMAT).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (NullPointerException e) {
            Objects.toString(date);
            NewRelic.recordHandledException(e);
            return "";
        } catch (ParseException e2) {
            Objects.toString(date);
            NewRelic.recordHandledException(e2);
            return "";
        }
    }

    public long getMillisFromHHmmss(@NotNull String hh_mm_ss, @NotNull String format) {
        Intrinsics.checkNotNullParameter(hh_mm_ss, "hh_mm_ss");
        Intrinsics.checkNotNullParameter(format, "format");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            Date date = simpleDateFormat.parse(hh_mm_ss);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (ParseException e) {
            NewRelic.recordHandledException(e);
            return 0L;
        }
    }

    @Nullable
    public String incrementDate(@Nullable String dateString, @NotNull String dateFormat, int incrementAmount) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        if (dateString == null) {
            return null;
        }
        long time = parseServerDate(dateString, dateFormat).getTime();
        Calendar calendar = Calendar.getInstance(this.time.r());
        calendar.setTimeInMillis(time);
        calendar.add(6, incrementAmount);
        long timeInMillis = calendar.getTimeInMillis();
        TimeZone timeZoneF = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        return formatServerDate(timeInMillis, "yyyy-MM-dd", timeZoneF);
    }

    public boolean isExpired(@Nullable DateTimeRange dateTimeRange, @NotNull o crashHelper) {
        String endTime;
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (dateTimeRange != null) {
            String endDate = dateTimeRange.getEndDate();
            if (endDate == null || StringsKt.isBlank(endDate) || (endTime = dateTimeRange.getEndTime()) == null || StringsKt.isBlank(endTime)) {
                crashHelper.recordHandledException(new RecommenderBlankDateException("End Date or End time is blank in isExpired. End Date " + dateTimeRange.getEndDate() + ". End Time: " + dateTimeRange.getEndTime()));
            }
            Date dateMakeDateFromDateAndTime = makeDateFromDateAndTime(dateTimeRange.getEndDate(), "yyyy-MM-dd", dateTimeRange.getEndTime(), ParkTimeData.TIME_DISPLAY_FORMAT, crashHelper);
            if (dateTimeRange.getEndDate() != null && dateTimeRange.getEndTime() == null) {
                return isPast(dateMakeDateFromDateAndTime, crashHelper) && !this.time.L(dateMakeDateFromDateAndTime.getTime());
            }
            if (dateTimeRange.getEndTime() != null || dateTimeRange.getEndDate() != null) {
                return isPast(dateMakeDateFromDateAndTime, crashHelper);
            }
        }
        return false;
    }

    public boolean isFutureDay(@Nullable Date date, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (date != null) {
            return removeTimeFromDate(makeDateFromDateAndTime(TimeExtKt.getDateFormattedYYYYMMDD(this.time), "yyyy-MM-dd", TimeExtKt.getDateFormattedHMMA(this.time), ParkTimeData.TIME_DISPLAY_FORMAT, crashHelper)).before(removeTimeFromDate(date));
        }
        return false;
    }

    public boolean isPast(@Nullable Date date, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (date != null) {
            return makeDateFromDateAndTime(null, "yyyy-MM-dd", null, ParkTimeData.TIME_DISPLAY_FORMAT, crashHelper).after(date);
        }
        return false;
    }

    @NotNull
    public Date makeDateFromDateAndTime(@Nullable String dateInput, @NotNull String dateFormat, @Nullable String timeInput, @NotNull String timeFormat, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (dateInput == null) {
            long time = serverTodayStart().getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            dateInput = formatServerDate(time, "yyyy-MM-dd", timeZoneF);
        }
        long time2 = parseServerDate(dateInput, dateFormat).getTime();
        long millisFromHHmmss = 0;
        if (timeInput != null) {
            if (StringsKt.isBlank(timeInput)) {
                crashHelper.recordHandledException(new RecommenderBlankDateException("Time Input is blank in makeDateFromDateAndTime: " + timeInput));
            } else {
                millisFromHHmmss = getMillisFromHHmmss(timeInput, timeFormat);
            }
        }
        return new Date(time2 + millisFromHHmmss);
    }

    @NotNull
    public String normalizeAmPm$recommender_lib_release(@NotNull String timeString) {
        Intrinsics.checkNotNullParameter(timeString, "timeString");
        String strReplace$default = StringsKt.replace$default(StringUtils.removeSpaces(timeString), RecommenderConstants.POINT, "", false, 4, (Object) null);
        if (StringsKt.endsWith(strReplace$default, "pm", true)) {
            return StringsKt.trim(StringsKt.dropLast(strReplace$default, 2)).toString() + " PM";
        }
        if (!StringsKt.endsWith(strReplace$default, "am", true)) {
            return timeString;
        }
        return StringsKt.trim(StringsKt.dropLast(strReplace$default, 2)).toString() + " AM";
    }

    @NotNull
    public Date parseServerDate(@NotNull String date, @NotNull String format) throws ParseException {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(format, "format");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format, this.time.r());
        simpleDateFormat.setTimeZone(this.time.F());
        Date date2 = simpleDateFormat.parse(date);
        Intrinsics.checkNotNullExpressionValue(date2, "let(...)");
        return date2;
    }

    @NotNull
    public Date removeTimeFromDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = DateTimeUtilsKt.toCalendar(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @Nullable
    public String retrieveDisplayTimeFromTimeInMillis(@Nullable Long timeInMillis, @NotNull String displayFormat) {
        Intrinsics.checkNotNullParameter(displayFormat, "displayFormat");
        if (timeInMillis == null) {
            return null;
        }
        long jLongValue = timeInMillis.longValue();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(displayFormat, this.time.r());
        simpleDateFormat.setTimeZone(this.time.F());
        return simpleDateFormat.format(this.time.j(jLongValue));
    }

    @Nullable
    public Date safeMakeDateFromDateAndTime(@Nullable String dateInput, @NotNull String dateFormat, @Nullable String timeInput, @NotNull String timeFormat, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        try {
            return makeDateFromDateAndTime(dateInput, dateFormat, timeInput, timeFormat, crashHelper);
        } catch (ParseException unused) {
            crashHelper.recordHandledException(new RecommenderBlankDateException("DateTimeUtils.safeMakeDateFromDateAndTime: Something is wrong with the formatting, possibly a time like 3:50 was passed as a date. dateInput: " + dateInput + ", dateFormat: " + dateFormat + ", timeInput: " + timeInput + ", timeFormat: " + timeFormat + ", crashHelper: " + crashHelper));
            return null;
        }
    }

    @NotNull
    public String sanitizeAnalyticsTimeDate(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return StringsKt.replace$default(StringUtils.removeSpaces(date), RecommenderConstants.POINT, "", false, 4, (Object) null);
    }

    @NotNull
    public Date serverDayStart(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance(this.time.F());
        calendar.setTimeInMillis(date.getTime());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @NotNull
    public Date serverTodayStart() {
        Calendar calendar = Calendar.getInstance(this.time.F());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }
}
