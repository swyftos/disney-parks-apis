package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.google.common.base.t;
import com.google.common.collect.h1;
import com.google.common.collect.n1;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FastPassUtils {
    private static final String TIMER_FORMAT = "%02d:%02d";

    public static List<CreateOrderModel.Policy> filterPoliciesByIds(final List<String> list, List<CreateOrderModel.Policy> list2) {
        return n1.j(h1.e(list2, new t() { // from class: com.disney.wdpro.commercecheckout.util.a
            public final boolean apply(Object obj) {
                return list.contains(((CreateOrderModel.Policy) obj).getId());
            }
        }));
    }

    public static CreateOrderModel.Policy.Description findDescriptionByKey(final String str, List<CreateOrderModel.Policy.Description> list) {
        return (CreateOrderModel.Policy.Description) h1.g(list, new t() { // from class: com.disney.wdpro.commercecheckout.util.b
            public final boolean apply(Object obj) {
                return str.equalsIgnoreCase(((CreateOrderModel.Policy.Description) obj).getKey());
            }
        }, (Object) null);
    }

    public static String formatTime(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(TIMER_FORMAT, Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))));
    }

    public static CharSequence getGuestString(String str, String str2, int i) {
        return String.format(str, Integer.valueOf(i), str2);
    }

    public static String getMaxPassFormattedValidityDateForToday(String str, Date date, DateFormat dateFormat) {
        return String.format(str, dateFormat.format(date));
    }

    public static CharSequence getPassesString(String str, String str2, int i, BigDecimal bigDecimal) {
        return String.format(str, Integer.valueOf(i), str2, bigDecimal.toPlainString());
    }

    public static CharSequence getTicketBrickFormattedDate(Date date) {
        return new SimpleDateFormat("E, MMM dd, yyyy").format(date);
    }

    public static CharSequence getTicketBrickFormattedDateHeader(Date date) {
        return new SimpleDateFormat("EEEE, MMMM dd").format(date);
    }

    public static CharSequence getTicketBrickFormattedTodayDateHeader(String str, Date date) {
        return String.format(str, new SimpleDateFormat("MMMM dd").format(date));
    }

    public static CharSequence getTicketBrickFormattedTomorrowDateHeader(String str, Date date) {
        return String.format(str, new SimpleDateFormat("MMMM dd").format(date));
    }

    public static boolean isSameDay(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean isTomorrow(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        return isSameDay(date.getTime(), calendar.getTime().getTime());
    }
}
