package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.DateUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AtHomeDateUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001d\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0007J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0007J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010#\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010.\u001a\u00020\u0005H\u0007J\u0012\u0010/\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u00100\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u00101\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u00102\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0007J\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005042\b\u00105\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u00106J\u001a\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u00052\u0006\u00109\u001a\u00020\u0005H\u0007J\u001c\u0010:\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u0005H\u0007J*\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050<2\b\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u00052\u0006\u0010=\u001a\u00020>H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010$\u001a\u00020\u00178FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0003\u001a\u0004\b&\u0010\u001aR\u001a\u0010'\u001a\u00020\u00178FX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0003\u001a\u0004\b)\u0010\u001aR\u001a\u0010*\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010-¨\u0006?"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/AtHomeDateUtils;", "", "<init>", "()V", "PATTERN_VOYAGE_DISPLAY_DATE", "", "PATTERN_VOYAGE_DISPLAY_DATE_MAY", "PATTERN_VOYAGE_CURRENT_DATE", "PATTERN_DISPLAY_COMPLETE_DATE", "PATTERN_DISPLAY_DATE_TIME", "PATTERN_DISPLAY_TIME_DATE", "PATTERN_ANALYTICS_DATE", "CONVERTED_DATE_FORMAT", "MAY_MONTH", "ITINERARY_CURRENT_TIME", "PATTERN_LONG_MONTH", "PATTERN_SHORT_MONTH", "PATTERN_DAY", "PATTERN_YEAR", "SEP_MONTH", "SEPT_MONTH", "DATE_STRING_NULL", "resultdate", "Ljava/util/Date;", WebConstants.DATE, "getDate", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "getVoyageDisplayDate", "getAnalyticsFormattedDate", "unformattedDate", "getAnalyticsFormattedDateFromDate", "getAnalyticsEmbarkationWindow", "getDateFormatted", "setFormattedDate", "currentDate", "getCurrentDate$annotations", "getCurrentDate", "currentDateNoTime", "getCurrentDateNoTime$annotations", "getCurrentDateNoTime", "currentDateString", "getCurrentDateString$annotations", "getCurrentDateString", "()Ljava/lang/String;", "pullReservationUptoTwoYears", "getFormattedDate", "getCompleteDate", "getItineraryFormattedDate", "getItineraryDayFormattedDate", "getItineraryFormattedTime", "", "unFormattedTime", "(Ljava/lang/String;)[Ljava/lang/String;", "getItineraryFormattedHourTime", AnalyticsConstants.START_DATE_REASON, AnalyticsConstants.END_DATE_REASON, "getVoyageDateRange", "getUpcomingVoyageDateContentDescription", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomeDateUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeDateUtils.kt\ncom/go/disney/disneycruise/athome/utils/AtHomeDateUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n37#2:397\n36#2,3:398\n1#3:401\n*S KotlinDebug\n*F\n+ 1 AtHomeDateUtils.kt\ncom/go/disney/disneycruise/athome/utils/AtHomeDateUtils\n*L\n280#1:397\n280#1:398,3\n*E\n"})
public final class AtHomeDateUtils {
    private static final String CONVERTED_DATE_FORMAT = "MMMM dd yyyy";
    private static final String DATE_STRING_NULL = "Date string is null";
    private static final String ITINERARY_CURRENT_TIME = "HH:mm:ss";
    private static final String MAY_MONTH = "May";
    private static final String PATTERN_ANALYTICS_DATE = "MM/dd/yyyy";
    private static final String PATTERN_DAY = "d";
    private static final String PATTERN_DISPLAY_COMPLETE_DATE = "MMMM dd, yyyy";
    private static final String PATTERN_DISPLAY_DATE_TIME = "yyyy-MM-dd'T'HH:mm:ss";
    private static final String PATTERN_DISPLAY_TIME_DATE = "MMMM dd, yyyy hh:mm a";
    private static final String PATTERN_LONG_MONTH = "MMMM";
    private static final String PATTERN_SHORT_MONTH = "MMM";
    private static final String PATTERN_VOYAGE_CURRENT_DATE = "yyyy-MM-dd";
    private static final String PATTERN_VOYAGE_DISPLAY_DATE = "MMM. dd, yyyy";
    private static final String PATTERN_VOYAGE_DISPLAY_DATE_MAY = "MMM dd, yyyy";
    private static final String PATTERN_YEAR = "yyyy";
    private static final String SEPT_MONTH = "Sept";
    private static final String SEP_MONTH = "Sep";
    private static Date resultdate;
    public static final AtHomeDateUtils INSTANCE = new AtHomeDateUtils();
    private static Date date = new Date();
    public static final int $stable = 8;

    @JvmStatic
    public static /* synthetic */ void getCurrentDate$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCurrentDateNoTime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getCurrentDateString$annotations() {
    }

    private AtHomeDateUtils() {
    }

    public final Date getDate() {
        return date;
    }

    public final void setDate(Date date2) {
        Intrinsics.checkNotNullParameter(date2, "<set-?>");
        date = date2;
    }

    @JvmStatic
    public static final String getVoyageDisplayDate(String date2) throws ParseException {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, locale);
        if (date2 != null) {
            Date date3 = simpleDateFormat.parse(date2);
            if (date3 == null) {
                throw new ParseException("Unable to parse date: " + date2, 0);
            }
            if (StringsKt.equals(new SimpleDateFormat(PATTERN_LONG_MONTH, locale).format(date3), MAY_MONTH, true)) {
                simpleDateFormat.applyPattern(PATTERN_VOYAGE_DISPLAY_DATE_MAY);
            } else {
                simpleDateFormat.applyPattern(PATTERN_VOYAGE_DISPLAY_DATE);
            }
            String str = simpleDateFormat.format(date3);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        throw new ParseException(DATE_STRING_NULL, 0);
    }

    @JvmStatic
    public static final String getAnalyticsFormattedDate(String unformattedDate) throws ParseException {
        if (unformattedDate != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, Locale.US);
            Date date2 = simpleDateFormat.parse(unformattedDate);
            if (date2 == null) {
                throw new ParseException("Unable to parse date: " + unformattedDate, 0);
            }
            simpleDateFormat.applyPattern(PATTERN_ANALYTICS_DATE);
            String str = simpleDateFormat.format(date2);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final String getAnalyticsFormattedDateFromDate(Date unformattedDate) {
        if (unformattedDate != null) {
            String str = new SimpleDateFormat(PATTERN_ANALYTICS_DATE, Locale.US).format(unformattedDate);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final String getAnalyticsEmbarkationWindow(Date date2) {
        Intrinsics.checkNotNullParameter(date2, WebConstants.DATE);
        long jConvert = TimeUnit.DAYS.convert(date2.getTime() - Calendar.getInstance().getTime().getTime(), TimeUnit.MILLISECONDS);
        if (jConvert < 0) {
            jConvert = -1;
        }
        return String.valueOf(jConvert);
    }

    @JvmStatic
    public static final Date getDateFormatted(String date2) throws ParseException {
        if (date2 != null) {
            return new SimpleDateFormat(PATTERN_ANALYTICS_DATE, Locale.US).parse(date2);
        }
        return null;
    }

    @JvmStatic
    public static final String setFormattedDate(String date2) throws ParseException {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PATTERN_DISPLAY_COMPLETE_DATE, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, locale);
        if (date2 != null) {
            Date date3 = simpleDateFormat.parse(date2);
            if (date3 == null) {
                throw new ParseException("Unable to parse date: " + date2, 0);
            }
            String str = simpleDateFormat2.format(date3);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        throw new ParseException(DATE_STRING_NULL, 0);
    }

    public static final Date getCurrentDate() {
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public static final Date getCurrentDateNoTime() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public static final String getCurrentDateString() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, Locale.US);
        Date date2 = new Date(jCurrentTimeMillis);
        resultdate = date2;
        String str = simpleDateFormat.format(date2);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final String pullReservationUptoTwoYears() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(resultdate);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, Locale.US);
        calendar.add(1, 2);
        String str = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final String getFormattedDate(String unformattedDate) throws ParseException {
        if (unformattedDate != null) {
            Locale locale = Locale.US;
            Date date2 = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, locale).parse(unformattedDate);
            if (date2 == null) {
                throw new ParseException("Unable to parse date: " + unformattedDate, 0);
            }
            date = date2;
            String str = new SimpleDateFormat(PATTERN_DISPLAY_COMPLETE_DATE, locale).format(date);
            if (str != null) {
                return str;
            }
        }
        throw new ParseException(DATE_STRING_NULL, 0);
    }

    @JvmStatic
    public static final String getCompleteDate(String unformattedDate) throws ParseException {
        if (unformattedDate != null && unformattedDate.length() != 0) {
            Locale locale = Locale.US;
            Date date2 = new SimpleDateFormat(PATTERN_DISPLAY_DATE_TIME, locale).parse(unformattedDate);
            if (date2 == null) {
                throw new ParseException("Unable to parse date: " + unformattedDate, 0);
            }
            date = date2;
            String str = new SimpleDateFormat(PATTERN_DISPLAY_TIME_DATE, locale).format(date);
            Intrinsics.checkNotNull(str);
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final String getItineraryFormattedDate(String unformattedDate) throws ParseException {
        if (unformattedDate != null) {
            Locale locale = Locale.US;
            Date date2 = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, locale).parse(unformattedDate);
            if (date2 == null) {
                throw new ParseException("Unable to parse date: " + unformattedDate, 0);
            }
            String str = new SimpleDateFormat(PATTERN_VOYAGE_DISPLAY_DATE_MAY, locale).format(date2);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final String getItineraryDayFormattedDate(String unformattedDate) throws ParseException {
        if (unformattedDate != null && !StringsKt.isBlank(unformattedDate) && StringsKt.contains$default(unformattedDate, "T", false, 2, (Object) null)) {
            String strSubstring = unformattedDate.substring(0, StringsKt.indexOf$default(unformattedDate, "T", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale locale = Locale.US;
            Date date2 = new SimpleDateFormat(PATTERN_VOYAGE_CURRENT_DATE, locale).parse(strSubstring);
            if (date2 == null) {
                throw new ParseException("Unable to parse date: " + strSubstring, 0);
            }
            String str = new SimpleDateFormat("E, MMM  d", locale).format(date2);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final String[] getItineraryFormattedTime(String unFormattedTime) throws ParseException {
        if (unFormattedTime != null) {
            String strSubstring = unFormattedTime.substring(StringsKt.indexOf$default(unFormattedTime, "T", 0, false, 6, (Object) null) + 1, unFormattedTime.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Date date2 = new SimpleDateFormat(ITINERARY_CURRENT_TIME, Locale.US).parse(strSubstring);
            if (date2 == null) {
                throw new ParseException("Unable to parse time: " + strSubstring, 0);
            }
            String str = DateUtils.format12HourTime(date2);
            Intrinsics.checkNotNullExpressionValue(str, "format12HourTime(...)");
            return (String[]) StringsKt.split$default(str, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
        }
        return new String[2];
    }

    @JvmStatic
    public static final String getItineraryFormattedHourTime(String startDate, String endDate) {
        Intrinsics.checkNotNullParameter(endDate, AnalyticsConstants.END_DATE_REASON);
        String str = "";
        if (startDate != null) {
            String strReplace$default = StringsKt.replace$default(startDate, "T", " ", false, 4, (Object) null);
            long time = DateUtils.parseLocalDateTime(StringsKt.replace$default(endDate, "T", " ", false, 4, (Object) null)).getTime() - DateUtils.parseLocalDateTime(strReplace$default).getTime();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeUnit.toDays(time);
            int hours = (int) (timeUnit.toHours(time) - TimeUnit.DAYS.toHours(timeUnit.toDays(time)));
            int minutes = (int) (timeUnit.toMinutes(time) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(time)));
            if (hours > 0) {
                str = "" + hours + " hr ";
            }
            if (minutes > 0) {
                return str + minutes + " min";
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:4:0x0008, B:10:0x0018, B:12:0x0022, B:15:0x002a, B:16:0x002e, B:20:0x0051, B:23:0x005f, B:25:0x0069, B:27:0x0098, B:29:0x00ec, B:33:0x0144, B:37:0x016d, B:7:0x0010), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:4:0x0008, B:10:0x0018, B:12:0x0022, B:15:0x002a, B:16:0x002e, B:20:0x0051, B:23:0x005f, B:25:0x0069, B:27:0x0098, B:29:0x00ec, B:33:0x0144, B:37:0x016d, B:7:0x0010), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002a A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:4:0x0008, B:10:0x0018, B:12:0x0022, B:15:0x002a, B:16:0x002e, B:20:0x0051, B:23:0x005f, B:25:0x0069, B:27:0x0098, B:29:0x00ec, B:33:0x0144, B:37:0x016d, B:7:0x0010), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x0018, please report this as an issue */
    @JvmStatic
    public static final String getVoyageDateRange(String startDate, String endDate) {
        DateTimeFormatter dateTimeFormatterOfPattern;
        LocalDate localDate;
        LocalDate localDate2;
        DateTimeFormatter dateTimeFormatterOfPattern2;
        DateTimeFormatter dateTimeFormatterOfPattern3;
        DateTimeFormatter dateTimeFormatterOfPattern4;
        if (startDate != null) {
            try {
                if (startDate.length() != 0) {
                    dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(PATTERN_VOYAGE_CURRENT_DATE);
                    if (startDate != null) {
                        localDate = LocalDate.parse(startDate, dateTimeFormatterOfPattern);
                    } else {
                        localDate = null;
                    }
                    if (endDate != null) {
                    }
                    Locale locale = Locale.US;
                    dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(PATTERN_LONG_MONTH, locale);
                    DateTimeFormatter dateTimeFormatterOfPattern5 = DateTimeFormatter.ofPattern(PATTERN_SHORT_MONTH, locale);
                    dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern(PATTERN_DAY, locale);
                    dateTimeFormatterOfPattern4 = DateTimeFormatter.ofPattern(PATTERN_YEAR, locale);
                    if (localDate == null) {
                    }
                    if (localDate == null) {
                    }
                    if (localDate == null) {
                        return localDate2.format(dateTimeFormatterOfPattern2) + " " + localDate2.format(dateTimeFormatterOfPattern3) + ", " + localDate2.format(dateTimeFormatterOfPattern4);
                    }
                } else if (endDate != null && endDate.length() != 0) {
                    dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(PATTERN_VOYAGE_CURRENT_DATE);
                    if (startDate != null) {
                        localDate = LocalDate.parse(startDate, dateTimeFormatterOfPattern);
                    } else {
                        localDate = null;
                    }
                    localDate2 = endDate != null ? LocalDate.parse(endDate, dateTimeFormatterOfPattern) : null;
                    Locale locale2 = Locale.US;
                    dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(PATTERN_LONG_MONTH, locale2);
                    DateTimeFormatter dateTimeFormatterOfPattern6 = DateTimeFormatter.ofPattern(PATTERN_SHORT_MONTH, locale2);
                    dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern(PATTERN_DAY, locale2);
                    dateTimeFormatterOfPattern4 = DateTimeFormatter.ofPattern(PATTERN_YEAR, locale2);
                    if (localDate == null && localDate2 != null) {
                        if (localDate.getYear() == localDate2.getYear()) {
                            if (localDate.getMonth() == localDate2.getMonth()) {
                                return localDate.format(dateTimeFormatterOfPattern2) + " " + localDate.format(dateTimeFormatterOfPattern3) + " - " + localDate2.format(dateTimeFormatterOfPattern3) + ", " + localDate.format(dateTimeFormatterOfPattern4);
                            }
                            String str = localDate.format(dateTimeFormatterOfPattern6);
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            return StringsKt.replace$default(str, SEP_MONTH, SEPT_MONTH, false, 4, (Object) null) + " " + localDate.format(dateTimeFormatterOfPattern3) + ", " + localDate2.format(dateTimeFormatterOfPattern4) + " - " + localDate2.format(dateTimeFormatterOfPattern6) + " " + localDate2.format(dateTimeFormatterOfPattern3) + ", " + localDate2.format(dateTimeFormatterOfPattern4);
                        }
                        String str2 = localDate.format(dateTimeFormatterOfPattern6);
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        return StringsKt.replace$default(str2, SEP_MONTH, SEPT_MONTH, false, 4, (Object) null) + " " + localDate.format(dateTimeFormatterOfPattern3) + ", " + localDate.format(dateTimeFormatterOfPattern4) + " - " + localDate2.format(dateTimeFormatterOfPattern6) + " " + localDate2.format(dateTimeFormatterOfPattern3) + ", " + localDate2.format(dateTimeFormatterOfPattern4);
                    }
                    if (localDate == null && localDate2 == null) {
                        return localDate.format(dateTimeFormatterOfPattern2) + " " + localDate.format(dateTimeFormatterOfPattern3) + ", " + localDate.format(dateTimeFormatterOfPattern4);
                    }
                    if (localDate == null && localDate2 != null) {
                        return localDate2.format(dateTimeFormatterOfPattern2) + " " + localDate2.format(dateTimeFormatterOfPattern3) + ", " + localDate2.format(dateTimeFormatterOfPattern4);
                    }
                }
            } catch (Exception unused) {
            }
        } else if (endDate != null) {
            dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(PATTERN_VOYAGE_CURRENT_DATE);
            if (startDate != null) {
                localDate = LocalDate.parse(startDate, dateTimeFormatterOfPattern);
            } else {
                localDate = null;
            }
            if (endDate != null) {
            }
            Locale locale3 = Locale.US;
            dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(PATTERN_LONG_MONTH, locale3);
            DateTimeFormatter dateTimeFormatterOfPattern7 = DateTimeFormatter.ofPattern(PATTERN_SHORT_MONTH, locale3);
            dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern(PATTERN_DAY, locale3);
            dateTimeFormatterOfPattern4 = DateTimeFormatter.ofPattern(PATTERN_YEAR, locale3);
            if (localDate == null) {
            }
            if (localDate == null) {
            }
            if (localDate == null) {
                return localDate2.format(dateTimeFormatterOfPattern2) + " " + localDate2.format(dateTimeFormatterOfPattern3) + ", " + localDate2.format(dateTimeFormatterOfPattern4);
            }
        }
        return "";
    }

    @JvmStatic
    public static final List<String> getUpcomingVoyageDateContentDescription(String startDate, String endDate, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        List listListOf = CollectionsKt.listOf(new String[]{startDate, endDate});
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                LocalDate localDate = LocalDate.parse((String) it.next());
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(CONVERTED_DATE_FORMAT, Locale.US);
                if (localDate != null) {
                    String str = localDate.format(dateTimeFormatterOfPattern);
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Exception e) {
            if (arrayList.isEmpty()) {
                arrayList.add("");
                arrayList.add("");
            } else {
                arrayList.add("");
            }
            atHomeAnalytics.recordHandledException(e);
            e.printStackTrace();
            return arrayList;
        }
    }
}
