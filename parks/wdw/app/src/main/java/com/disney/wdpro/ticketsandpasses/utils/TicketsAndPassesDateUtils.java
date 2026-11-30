package com.disney.wdpro.ticketsandpasses.utils;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.google.common.base.y;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes29.dex */
public class TicketsAndPassesDateUtils {
    public static String formatDateString(String str, String str2, String str3, boolean z) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        try {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, locale);
            if (z) {
                locale = Locale.getDefault();
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str3, locale);
            Date date = simpleDateFormat.parse(str);
            if (date != null) {
                return simpleDateFormat2.format(date);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Date getDate(x xVar, String str) {
        if (str == null) {
            return null;
        }
        try {
            return xVar.b("MM/dd/yyyy").parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    public static String getFormattedDate(x xVar, String str) {
        if (str == null) {
            return null;
        }
        return x.g(str, xVar.y(), xVar.b("MM/dd/yyyy"));
    }

    public static String getFormattedDisplayRenewedDate(String str, x xVar) {
        return x.g(str, xVar.y(), xVar.E());
    }

    public static boolean isEntitlementExpired(Entitlement entitlement, x xVar) {
        String formattedDate;
        SimpleDateFormat simpleDateFormatB = xVar.b("MM/dd/yyyy");
        if (entitlement instanceof TicketEntitlement) {
            formattedDate = ((TicketEntitlement) entitlement).getValidEndDate();
        } else {
            formattedDate = entitlement instanceof AnnualPassEntitlement ? ((AnnualPassEntitlement) entitlement).getFormattedDate() : null;
        }
        try {
            if (!y.b(formattedDate)) {
                Date date = simpleDateFormatB.parse(formattedDate);
                if (!isSameDate(xVar.w(), date) && xVar.w().after(date)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public static boolean isFutureDate(String str, x xVar) {
        SimpleDateFormat simpleDateFormatB = xVar.b("MM/dd/yyyy");
        try {
            if (y.b(str)) {
                return false;
            }
            return simpleDateFormatB.parse(str).after(xVar.w());
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public static boolean isSameDate(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5) && calendar.get(1) == calendar2.get(1);
    }

    public static Boolean isTodayBlockout(ListOfEntitlementsResponse listOfEntitlementsResponse, Entitlement entitlement, x xVar) {
        if ((entitlement instanceof BlockoutCalendar) && listOfEntitlementsResponse != null) {
            SimpleDateFormat simpleDateFormatY = xVar.y();
            String calendarId = ((BlockoutCalendar) entitlement).getCalendarId();
            Date time = xVar.i().getTime();
            Map<String, List<String>> blockoutDates = listOfEntitlementsResponse.getBlockoutDates();
            if (blockoutDates != null && blockoutDates.containsKey(calendarId)) {
                Iterator<String> it = blockoutDates.get(calendarId).iterator();
                while (it.hasNext()) {
                    try {
                        if (xVar.K(time, simpleDateFormatY.parse(it.next()))) {
                            return Boolean.TRUE;
                        }
                        continue;
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return Boolean.FALSE;
    }

    public static Date getDate(x xVar, String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, xVar.r());
            simpleDateFormat.setTimeZone(xVar.F());
            return simpleDateFormat.parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    public static boolean isSameDate(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
        try {
            return isSameDate(!y.b(str) ? simpleDateFormat.parse(str) : null, y.b(str2) ? null : simpleDateFormat.parse(str2));
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isEntitlementExpired(String str, x xVar) {
        SimpleDateFormat simpleDateFormatB = xVar.b("MM/dd/yyyy");
        try {
            if (!y.b(str)) {
                Date date = simpleDateFormatB.parse(str);
                if (!isSameDate(xVar.w(), date) && xVar.w().after(date)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }
}
