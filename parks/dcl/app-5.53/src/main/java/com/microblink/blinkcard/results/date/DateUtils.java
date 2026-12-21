package com.microblink.blinkcard.results.date;

import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class DateUtils {
    public static boolean isDatePassed(SimpleDate simpleDate) {
        Calendar calendar = Calendar.getInstance();
        SimpleDate simpleDate2 = new SimpleDate(calendar.get(5), calendar.get(2) + 1, calendar.get(1));
        int[] iArr = {simpleDate2.getYear(), simpleDate2.getMonth(), simpleDate2.getDay()};
        int[] iArr2 = {simpleDate.getYear(), simpleDate.getMonth(), simpleDate.getDay()};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            if (i3 < i2) {
                return true;
            }
            if (i3 > i2) {
                return false;
            }
        }
        return false;
    }

    public static int yearsPassedFrom(SimpleDate simpleDate) {
        Calendar calendar = Calendar.getInstance();
        SimpleDate simpleDate2 = new SimpleDate(calendar.get(5), calendar.get(2) + 1, calendar.get(1));
        Locale locale = Locale.US;
        return (Integer.parseInt(String.format(locale, "%04d%02d%02d", Integer.valueOf(simpleDate2.getYear()), Integer.valueOf(simpleDate2.getMonth()), Integer.valueOf(simpleDate2.getDay()))) - Integer.parseInt(String.format(locale, "%04d%02d%02d", Integer.valueOf(simpleDate.getYear()), Integer.valueOf(simpleDate.getMonth()), Integer.valueOf(simpleDate.getDay())))) / 10000;
    }
}
