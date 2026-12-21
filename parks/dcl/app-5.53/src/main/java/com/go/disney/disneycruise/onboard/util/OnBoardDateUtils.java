package com.go.disney.disneycruise.onboard.util;

import android.content.ComponentCallbacks2;
import android.os.SystemClock;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.go.disney.disneycruise.util.ActivityThreadUtilsKt;
import com.go.disney.disneycruise.util.DateUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class OnBoardDateUtils {
    private OnBoardDateUtils() {
    }

    public static Calendar getCurrentCalendar() {
        Calendar calendar = Calendar.getInstance();
        ComponentCallbacks2 application = ActivityThreadUtilsKt.getApplication();
        if (application instanceof DclOnBoardCommonsComponentProvider) {
            DclOnBoardCommonsComponentProvider dclOnBoardCommonsComponentProvider = (DclOnBoardCommonsComponentProvider) application;
            RemoteConfig remoteConfigProvideRemoteConfig = dclOnBoardCommonsComponentProvider.getDclOnBoardCommonsComponent().provideRemoteConfig();
            ShipTimeCache shipTimeCacheProvideShipTimeCache = dclOnBoardCommonsComponentProvider.getDclOnBoardCommonsComponent().provideShipTimeCache();
            if (remoteConfigProvideRemoteConfig.isShipTimeV2Enabled() && !shipTimeCacheProvideShipTimeCache.currentShipDateAndTime().isEmpty() && shipTimeCacheProvideShipTimeCache.shipTimeElapsedMillis() != 0) {
                try {
                    Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).parse(shipTimeCacheProvideShipTimeCache.currentShipDateAndTime());
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - shipTimeCacheProvideShipTimeCache.shipTimeElapsedMillis();
                    if (jElapsedRealtime >= 0 && date != null) {
                        calendar.setTime(new Date(date.getTime() + jElapsedRealtime));
                        return calendar;
                    }
                    shipTimeCacheProvideShipTimeCache.clear();
                } catch (Exception unused) {
                }
            }
        }
        return calendar;
    }

    public static Calendar getCurrentCalendarNoTime() {
        Calendar currentCalendar = getCurrentCalendar();
        currentCalendar.set(11, 0);
        currentCalendar.set(12, 0);
        currentCalendar.set(13, 0);
        currentCalendar.set(14, 0);
        return currentCalendar;
    }

    public static Calendar removeCalendarTime(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static Calendar createCalendar(int year, int month, int dayOfMonth) {
        Calendar currentCalendar = getCurrentCalendar();
        currentCalendar.set(year, month, dayOfMonth);
        return currentCalendar;
    }

    public static Calendar createCalendar(String date) {
        Calendar currentCalendar = getCurrentCalendar();
        try {
            currentCalendar.setTime(new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).parse(date));
            return currentCalendar;
        } catch (ParseException e) {
            e.printStackTrace();
            return currentCalendar;
        }
    }

    public static Date getCurrentDate() {
        return getCurrentCalendar().getTime();
    }

    public static Date getCurrentDateNoTime() {
        Calendar currentCalendar = getCurrentCalendar();
        currentCalendar.set(11, 0);
        currentCalendar.set(12, 0);
        currentCalendar.set(13, 0);
        currentCalendar.set(14, 0);
        return currentCalendar.getTime();
    }

    public static Date getYesterdayDate() {
        return DateUtils.addTimeToDate(getCurrentDate(), -TimeUnit.DAYS.toMillis(1L));
    }

    public static String formatCurrentLocalDate() {
        return DateUtils.formatLocalDate(getCurrentDate());
    }

    public static String formatYesterdayLocalDate() {
        return DateUtils.formatLocalDate(getYesterdayDate());
    }

    public static boolean isSameWeek(Date dateA, Date dateB) {
        Calendar currentCalendar = getCurrentCalendar();
        currentCalendar.setTime(dateA);
        int i = currentCalendar.get(1);
        int i2 = currentCalendar.get(3);
        currentCalendar.setTime(dateB);
        return i == currentCalendar.get(1) && i2 == currentCalendar.get(3);
    }

    public static boolean isToday(Date date) {
        return DateUtils.isSameDay(date, getCurrentDate());
    }

    public static boolean isYesterday(Date date) {
        return DateUtils.isSameDay(date, getYesterdayDate());
    }

    public static boolean isYesterday(String strDate) {
        return DateUtils.isSameDay(strDate, formatYesterdayLocalDate());
    }

    public static boolean isSecondToLastVoyageDay(Date debarkationDate) {
        return isToday(DateUtils.addTimeToDate(debarkationDate, -TimeUnit.DAYS.toMillis(1L)));
    }

    public static boolean isLastDay(Date debarkationDate) {
        return isToday(debarkationDate);
    }

    public static boolean isValid(Date embarkationDate, Date debarkationDate) {
        long time = getCurrentDate().getTime();
        return time > embarkationDate.getTime() && time < debarkationDate.getTime();
    }

    public static boolean isVoyageFinished(Date debarkationDate) {
        return getCurrentDate().getTime() >= debarkationDate.getTime();
    }

    public static Date addTimeToCurrentDate(long timeToAdd) {
        return DateUtils.addTimeToDate(getCurrentDate(), timeToAdd);
    }

    public static String buildDisplayDateShort(String localDateStr, String tripDayIndex) {
        return buildDisplayDate(localDateStr, tripDayIndex, "EE, MMM d");
    }

    public static String buildDisplayDateLong(String localDateStr, String tripDayIndex) {
        return buildDisplayDate(localDateStr, tripDayIndex, "EEEE, MMMM d");
    }

    public static String buildDisplayDateFull(String localDateStr, String tripDayIndex) {
        return buildDisplayDate(localDateStr, tripDayIndex, "EEEE, MMMM d, yyyy");
    }

    private static String buildDisplayDate(String localDateStr, String tripDayIndex, String pattern) {
        Date localDate = DateUtils.parseLocalDate(localDateStr);
        if (localDate == null) {
            return null;
        }
        if (isToday(localDate)) {
            return String.format(Locale.getDefault(), "Today - %s", DateUtils.formatDate(localDate, pattern));
        }
        return String.format(Locale.getDefault(), "Day %s - %s", tripDayIndex, DateUtils.formatDate(localDate, pattern));
    }
}
