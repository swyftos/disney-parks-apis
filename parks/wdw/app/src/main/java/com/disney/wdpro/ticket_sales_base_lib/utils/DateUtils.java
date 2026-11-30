package com.disney.wdpro.ticket_sales_base_lib.utils;

import com.google.common.base.s;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes20.dex */
public final class DateUtils {
    private static final String GMT_DATE_NO_OFFSET = "yyyy-MM-dd'T'HH:mm:ss";
    private static final int MONTH_BEGINNING = 0;
    private static final int MONTH_END = 11;

    private DateUtils() {
        throw new UnsupportedOperationException();
    }

    public static String getMonthForInt(int i) {
        s.t(Integer.valueOf(i), "month == null");
        s.e(i >= 0 && i <= MONTH_END, "invalid month");
        return new DateFormatSymbols().getMonths()[i];
    }

    public static boolean isRequiredAge(Calendar calendar, int i) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(calendar.getTimeZone());
        return isRequiredAge(calendar, calendar2, i);
    }

    public static boolean isValidMonthIndex(int i) {
        return i >= 0 && i <= MONTH_END;
    }

    public static long subtractDays(Calendar calendar, Calendar calendar2) {
        Calendar calendar3 = (Calendar) calendar2.clone();
        calendar3.set(MONTH_END, calendar.get(MONTH_END));
        calendar3.set(12, calendar.get(12));
        calendar3.set(13, calendar.get(13));
        calendar3.set(14, calendar.get(14));
        return TimeUnit.MILLISECONDS.toDays(calendar.getTimeInMillis() - calendar3.getTimeInMillis());
    }

    public static Calendar trimTime(Date date) {
        s.s(date);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        calendar.set(1, calendar2.get(1));
        calendar.set(2, calendar2.get(2));
        calendar.set(5, calendar2.get(5));
        calendar.set(MONTH_END, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static boolean isRequiredAge(Calendar calendar, Calendar calendar2, int i) {
        int i2 = calendar2.get(1) - calendar.get(1);
        if (calendar2.get(2) < calendar.get(2) || (calendar2.get(2) == calendar.get(2) && calendar2.get(5) < calendar.get(5))) {
            i2--;
        }
        return i2 >= i;
    }
}
