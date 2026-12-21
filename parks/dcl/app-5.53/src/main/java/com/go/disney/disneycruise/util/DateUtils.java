package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DateUtils {
    public static final TimeZone EASTERN_TIME_ZONE = TimeZone.getTimeZone("America/New_York");
    public static final TimeZone UTC_TIME_ZONE = TimeZone.getTimeZone(WebConstants.TIME_ZONE);
    public static final long NEXT_ACTIVITY_PERSISTENCE_TIME = TimeUnit.MINUTES.toMillis(5);

    private DateUtils() {
    }

    public static SimpleDateFormat getDefaultLocaleDateFormat(String str) {
        return new SimpleDateFormat(str, Locale.US);
    }

    public static SimpleDateFormat getEasternTimeDateFormat(String str) {
        SimpleDateFormat defaultLocaleDateFormat = getDefaultLocaleDateFormat(str);
        defaultLocaleDateFormat.setTimeZone(EASTERN_TIME_ZONE);
        return defaultLocaleDateFormat;
    }

    public static SimpleDateFormat getUTCDateFormat(String str) {
        SimpleDateFormat defaultLocaleDateFormat = getDefaultLocaleDateFormat(str);
        defaultLocaleDateFormat.setTimeZone(UTC_TIME_ZONE);
        return defaultLocaleDateFormat;
    }

    public static Date parseLocalDate(String str) {
        return parse(str, "yyyy-MM-dd");
    }

    public static Date parseLocalTime(String str) {
        return parse(str, "HH:mm:ss");
    }

    public static Date parseLocalDateTime(String str, String str2) {
        return parse(str + " " + str2, "yyyy-MM-dd HH:mm:ss");
    }

    public static Date parseLocalDateTime(String str) {
        return parse(str, "yyyy-MM-dd HH:mm:ss");
    }

    private static Date parse(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return getDefaultLocaleDateFormat(str2).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String formatLocalDate(Date date) {
        return formatDate(date, "yyyy-MM-dd");
    }

    public static String formatLocalDateTime(Date date) {
        return formatDate(date, "yyyy-MM-dd HH:mm:ss");
    }

    public static String formatLocalDateTimeTz(Date date) {
        return formatDate(date, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    }

    public static String formatLocalDateTimeUTC(Date date) {
        return formatUTCDate(date, "yyyy-MM-dd HH:mm:ss.SSS 'UTC'");
    }

    public static String formatDisplayDateTiny(Date date) {
        return formatDate(date, "MMMM d");
    }

    public static String formatDisplayDateShort(Date date) {
        return formatDate(date, "EE, MMM d");
    }

    public static String formatDisplayDateLong(Date date) {
        return formatDate(date, "EEEE, MMMM d");
    }

    public static String format12HourTime(Date date) {
        return formatDate(date, FolioConstants.PATTERN_DISPLAY_TIME);
    }

    public static String format12HourDayTime(Date date) {
        return formatDate(date, "EEEE, h:mm a");
    }

    public static String format12HourTimeNoPeriod(Date date) {
        return formatDate(date, "h:mm");
    }

    public static String format12HourTimePeriod(Date date) {
        return formatDate(date, "a");
    }

    public static String formatDate(Date date, String str) {
        return getDefaultLocaleDateFormat(str).format(date);
    }

    public static String formatUTCDate(Date date, String str) {
        return getUTCDateFormat(str).format(date);
    }

    public static boolean isSameDay(Date date, Date date2) {
        if (date == null || date2 == null) {
            return false;
        }
        return isSameDay(formatLocalDate(date), formatLocalDate(date2));
    }

    public static boolean isSameDay(String str, String str2) {
        return str != null && str.equals(str2);
    }

    public static Date addTimeToDate(Date date, long j) {
        return new Date(date.getTime() + j);
    }

    public static String addTimeToLocalDate(String str, long j) {
        return formatLocalDate(addTimeToDate(parseLocalDate(str), j));
    }

    public static long getDateDiff(Date date, Date date2, TimeUnit timeUnit) {
        return timeUnit.convert(date2.getTime() - date.getTime(), TimeUnit.MILLISECONDS);
    }

    public static long getStringDateDiff(String str, String str2) {
        return parseLocalDateTime(str2).getTime() - parseLocalDateTime(str).getTime();
    }

    public static long getTimeSinceStartOfEvent(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis < 0) {
            return 0L;
        }
        return jCurrentTimeMillis;
    }

    public static long getTimeUntilEndOfEvent(long j, long j2) {
        long timeSinceStartOfEvent = j2 - getTimeSinceStartOfEvent(j);
        if (timeSinceStartOfEvent < 0) {
            return 0L;
        }
        return timeSinceStartOfEvent;
    }

    public static int getDSTSubtractOfNow(long j) {
        return getOffset(j) - getOffset(TimeHelper.INSTANCE.now());
    }

    public static long parseUTCStringToEpoch(String str) {
        return LocalDateTime.parse(str, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS 'UTC'")).toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    public static long getDifferenceFromNow(long j) {
        return System.currentTimeMillis() - j;
    }

    private static int getOffset(long j) {
        return TimeZone.getDefault().getOffset(j);
    }
}
