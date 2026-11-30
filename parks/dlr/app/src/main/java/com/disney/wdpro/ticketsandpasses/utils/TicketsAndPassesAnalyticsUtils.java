package com.disney.wdpro.ticketsandpasses.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketsandpasses.data.ReservationItem;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.DatedTicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TheatreTicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketOrderEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.WDWEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorAnalyticsUtils;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.google.common.base.y;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class TicketsAndPassesAnalyticsUtils {
    private static final String ARRIVAL_DATE_FORMAT = "MM/dd/yyyy";
    private static final String PRODUCT_TYPE_FLEX_PASS = "dlr-flex-annual";
    private static final String TAG = "TicketsAndPassesAnalyticsUtils";
    private static final String TICKETS_TYPE_ANNUAL_PASS = "Annual Pass";
    private static final String TICKETS_TYPE_MAIN_ENTRANCE_PASS = "Main Entrance Pass";
    private static final String TICKETS_TYPE_ORDERS = "orders";
    private static final String TICKETS_TYPE_PARK = "park";
    private static final String TICKETS_TYPE_THEATER = "theater";
    private static final String TICKETS_TYPE_THEME_PARK = "Theme Park";
    private static final String TICKET_STATUS_ACTIVE = "ACTIVE";

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type;

        static {
            int[] iArr = new int[Entitlement.Type.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type = iArr;
            try {
                iArr[Entitlement.Type.DATED_THEME_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.THEATRE_TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.TICKET_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.ANNUAL_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.WDW_ENTITLEMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.TICKET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[Entitlement.Type.MAIN_ENTRANCE_PASS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static void addAnalyticsCalendarWindow(String str, x xVar, Map<String, String> map) {
        if (y.b(str)) {
            return;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(xVar.b(ARRIVAL_DATE_FORMAT).parse(str));
            map.put("cal.window", String.valueOf(countCalendarWindow(calendar, xVar)));
        } catch (ParseException e) {
            e.getMessage();
        }
    }

    public static void addRenewableAnalyticData(Map<String, String> map, AnnualPassEntitlement annualPassEntitlement) {
        if (annualPassEntitlement.isRenewable()) {
            map.put("s.list1", "RenewAP");
        }
    }

    private static void addReservationAnalyticsData(AnnualPassEntitlement annualPassEntitlement, Map<String, String> map, x xVar) {
        Date earliestValidReservationDate;
        int validReservationCount = 0;
        if (annualPassEntitlement.getReservationData() != null && annualPassEntitlement.getReservationData().isReservationDataPresent()) {
            validReservationCount = annualPassEntitlement.getReservationData().getValidReservationCount();
        }
        map.put("flexpass", String.valueOf(annualPassEntitlement.getPassType().equals(PRODUCT_TYPE_FLEX_PASS) ? 1 : 0));
        map.put("reservations", String.valueOf(validReservationCount));
        if (validReservationCount <= 0 || (earliestValidReservationDate = annualPassEntitlement.getReservationData().getEarliestValidReservationDate()) == null) {
            return;
        }
        int iIntValue = daysTillExpiration(xVar, xVar.h(earliestValidReservationDate, ARRIVAL_DATE_FORMAT)).intValue();
        String strH = xVar.h(earliestValidReservationDate, ARRIVAL_DATE_FORMAT);
        map.put("booking.window", String.valueOf(iIntValue));
        map.put("booking.date", strH);
    }

    public static void addUpgradeableAnalyticsData(Map<String, String> map, TicketEntitlement ticketEntitlement) {
        if (ticketEntitlement.isUpgradable()) {
            map.put("s.list1", "UpgradeAP");
        }
    }

    private static Boolean checkExpiredTicket(String str) {
        return Boolean.valueOf(!str.equalsIgnoreCase(TICKET_STATUS_ACTIVE));
    }

    private static int countCalendarWindow(Calendar calendar, x xVar) {
        return (int) TimeUnit.DAYS.convert(calendar.getTime().getTime() - xVar.i().getTime().getTime(), TimeUnit.MILLISECONDS);
    }

    private static Integer daysTillExpiration(x xVar, String str) {
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(xVar.f(new Date(), xVar.b(ARRIVAL_DATE_FORMAT).parse(str)));
        } catch (ParseException unused) {
            return null;
        }
    }

    public static Map<String, String> getAPAnalyticsContextData(k kVar, AnnualPassEntitlement annualPassEntitlement, boolean z, x xVar) {
        Map<String, String> mapR = kVar.r();
        String str = String.format("%s:1", annualPassEntitlement.getAffiliationType());
        String passType = annualPassEntitlement.getPassType();
        Integer numDaysTillExpiration = daysTillExpiration(xVar, annualPassEntitlement.getFormattedDate());
        String str2 = z ? CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1 : "0";
        boolean zBooleanValue = checkExpiredTicket(annualPassEntitlement.getStatus()).booleanValue();
        String passType2 = annualPassEntitlement.getPassType();
        mapR.put("affiliations", str);
        mapR.put("entitlements", passType);
        mapR.put("ap.expire", String.valueOf(numDaysTillExpiration));
        mapR.put("blockout", str2);
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("ticket.code", passType2);
        mapR.put("&&products", getAnalyticsProductString(annualPassEntitlement));
        mapR.put("link.category", "TktsandPass");
        addReservationAnalyticsData(annualPassEntitlement, mapR, xVar);
        addAnalyticsCalendarWindow(annualPassEntitlement.getFormattedDate(), xVar, mapR);
        addRenewableAnalyticData(mapR, annualPassEntitlement);
        mapR.put("cal.window", String.valueOf(numDaysTillExpiration));
        return mapR;
    }

    public static Map<String, String> getAPUpgradeAnalyticsContextData(k kVar) {
        Map<String, String> mapR = kVar.r();
        mapR.put("link.category", "TktsandPass");
        mapR.put("s.list1", "UpgradeAP");
        return mapR;
    }

    public static Map<String, String> getActionCtaAnalyticsContextData(k kVar, Entitlement entitlement) {
        Map<String, String> mapR = kVar.r();
        mapR.put("link.category", "TktsandPass");
        mapR.put("&&products", getAnalyticsTixProductString(entitlement));
        return mapR;
    }

    public static Map<String, String> getAnalyticsContextData(k kVar, Entitlement entitlement, x xVar, Boolean bool) {
        switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[entitlement.getType().ordinal()]) {
            case 1:
                return getDatedTicketAnalyticsContextData(kVar, (DatedTicketEntitlement) DatedTicketEntitlement.class.cast(entitlement), xVar);
            case 2:
                return getTheatreTicketAnalyticsContextData(kVar, (TheatreTicketEntitlement) TheatreTicketEntitlement.class.cast(entitlement), xVar);
            case 3:
                return getTicketOrderAnalyticsContextData(kVar, (TicketOrderEntitlement) TicketOrderEntitlement.class.cast(entitlement), xVar);
            case 4:
                return getAPAnalyticsContextData(kVar, (AnnualPassEntitlement) AnnualPassEntitlement.class.cast(entitlement), bool.booleanValue(), xVar);
            case VirtualQueueThemer.QUEUE_PROGRESS_SUMMONED /* 5 */:
                return getTicketWDWAnalyticsContextData(kVar, (WDWEntitlement) WDWEntitlement.class.cast(entitlement), bool.booleanValue(), xVar);
            case 6:
                return getTicketAnalyticsContextData(kVar, (TicketEntitlement) TicketEntitlement.class.cast(entitlement), bool.booleanValue(), xVar);
            case 7:
                return getMEPAnalyticsContextData(kVar, (MainEntrancePassEntitlement) MainEntrancePassEntitlement.class.cast(entitlement), bool.booleanValue(), xVar);
            default:
                return kVar.r();
        }
    }

    private static String getAnalyticsDateString(Calendar calendar) {
        return new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
    }

    public static String getAnalyticsProductString(Entitlement entitlement) {
        StringBuilder sb = new StringBuilder();
        AnalyticsContextData analyticsContextData = getAnalyticsContextData(entitlement);
        sb.append(String.format("%1$s;%2$s;%3$s;%4$s", analyticsContextData.getEntitlementType(), analyticsContextData.getEntitlementCode(), CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1, "0.00"));
        return sb.toString();
    }

    public static String getAnalyticsProductStringForAppMonTicketUpgrades(Entitlement entitlement) {
        return String.format("tix;:::%1$s;%2$s;%3$s;;evar36=%4$s", entitlement.getSku(), CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1, "0.00", entitlement.getEntitlementName());
    }

    public static String getAnalyticsTixProductString(Entitlement entitlement) {
        return String.format("tix;:::%1$s;%2$s;%3$s", entitlement.getSku(), CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1, "0.00");
    }

    public static Map<String, String> getDatedTicketAnalyticsContextData(k kVar, DatedTicketEntitlement datedTicketEntitlement, x xVar) {
        Map<String, String> mapR = kVar.r();
        boolean zBooleanValue = checkExpiredTicket(datedTicketEntitlement.getStatus()).booleanValue();
        String analyticsDateString = getAnalyticsDateString(datedTicketEntitlement.getCalendarStartDate());
        int iCountCalendarWindow = countCalendarWindow(datedTicketEntitlement.getCalendarStartDate(), xVar);
        mapR.put("tickets.type", TICKETS_TYPE_PARK);
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("cal.date", analyticsDateString);
        mapR.put("cal.window", String.valueOf(iCountCalendarWindow));
        return mapR;
    }

    public static Map<String, String> getDeleteEntitlementAnalyticsContextData(k kVar, Entitlement entitlement) {
        Map<String, String> mapR = kVar.r();
        AnalyticsContextData analyticsContextData = getAnalyticsContextData(entitlement);
        String str = TICKETS_TYPE_THEME_PARK == analyticsContextData.getEntitlementType() ? "Ticket" : "Pass";
        mapR.put("entitlements", entitlement.getDetailedName());
        mapR.put("link.category", "TktsandPass");
        mapR.put("ticket.code", analyticsContextData.getEntitlementCode());
        mapR.put("ticket.type", str);
        if (entitlement.getType() == Entitlement.Type.ANNUAL_PASS) {
            AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) AnnualPassEntitlement.class.cast(entitlement);
            mapR.put("reservations", String.valueOf(annualPassEntitlement.getReservationData().isReservationDataPresent() ? annualPassEntitlement.getReservationData().getValidReservationCount() : 0));
        }
        return mapR;
    }

    public static Map<String, String> getMEPAnalyticsContextData(k kVar, MainEntrancePassEntitlement mainEntrancePassEntitlement, boolean z, x xVar) {
        Map<String, String> mapR = kVar.r();
        String detailedName = mainEntrancePassEntitlement.getDetailedName();
        String productTypeId = mainEntrancePassEntitlement.getProductTypeId();
        String productTypeId2 = mainEntrancePassEntitlement.getProductTypeId();
        String str = z ? CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1 : "0";
        boolean zBooleanValue = checkExpiredTicket(mainEntrancePassEntitlement.getStatus()).booleanValue();
        Integer numDaysTillExpiration = daysTillExpiration(xVar, mainEntrancePassEntitlement.getFormattedDate());
        mapR.put("affiliations", "None");
        mapR.put("entitlements", detailedName);
        mapR.put("ticket.code", productTypeId);
        if (productTypeId2 != null) {
            mapR.put("ticket.tier", productTypeId2);
        }
        mapR.put("blockout", str);
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("&&products", getAnalyticsProductString(mainEntrancePassEntitlement));
        mapR.put("link.category", "TktsandPass");
        addAnalyticsCalendarWindow(mainEntrancePassEntitlement.getFormattedDate(), xVar, mapR);
        mapR.put("cal.window", String.valueOf(numDaysTillExpiration));
        return mapR;
    }

    public static Map<String, String> getPassRenewalAnalyticsContextData(k kVar, Entitlement entitlement, int i) {
        Map<String, String> mapR = kVar.r();
        getAnalyticsContextData(entitlement);
        mapR.put("link.category", "TktsandPass");
        mapR.put("ticket.code", entitlement.getSku());
        mapR.put("ticket.type", "Pass");
        mapR.put("s.list1", "RenewAP");
        mapR.put("renewable", String.valueOf(i));
        return mapR;
    }

    public static Map<String, String> getReservationAnalyticsContextData(k kVar, Entitlement entitlement) {
        Map<String, String> mapR = kVar.r();
        mapR.put("link.category", "TktsandPass");
        if (entitlement.getType() == Entitlement.Type.ANNUAL_PASS) {
            AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) AnnualPassEntitlement.class.cast(entitlement);
            mapR.put("reservations", String.valueOf(annualPassEntitlement.getReservationData().isReservationDataPresent() ? annualPassEntitlement.getReservationData().getValidReservationCount() : 0));
        }
        return mapR;
    }

    public static Map<String, String> getTheatreTicketAnalyticsContextData(k kVar, TheatreTicketEntitlement theatreTicketEntitlement, x xVar) {
        Map<String, String> mapR = kVar.r();
        boolean zBooleanValue = checkExpiredTicket(theatreTicketEntitlement.getStatus()).booleanValue();
        String analyticsDateString = getAnalyticsDateString(theatreTicketEntitlement.getCalendarStartDate());
        int iCountCalendarWindow = countCalendarWindow(theatreTicketEntitlement.getCalendarStartDate(), xVar);
        mapR.put("tickets.type", TICKETS_TYPE_THEATER);
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("cal.date", analyticsDateString);
        mapR.put("cal.window", String.valueOf(iCountCalendarWindow));
        return mapR;
    }

    public static Map<String, String> getTicketAnalyticsContextData(k kVar, TicketEntitlement ticketEntitlement, boolean z, x xVar) {
        Map<String, String> mapR = kVar.r();
        String detailedName = ticketEntitlement.getDetailedName();
        String calendarId = ticketEntitlement.getCalendarId();
        String calendarId2 = ticketEntitlement.getCalendarId();
        String str = z ? CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1 : "0";
        boolean zBooleanValue = checkExpiredTicket(ticketEntitlement.getStatus()).booleanValue();
        Integer numDaysTillExpiration = daysTillExpiration(xVar, ticketEntitlement.getValidEndDate());
        mapR.put("affiliations", "None");
        mapR.put("entitlements", detailedName);
        mapR.put("ticket.code", calendarId);
        if (calendarId2 != null) {
            mapR.put("ticket.tier", calendarId2);
        }
        mapR.put("blockout", str);
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("&&products", getAnalyticsProductString(ticketEntitlement));
        mapR.put("link.category", "TktsandPass");
        addAnalyticsCalendarWindow(ticketEntitlement.getValidEndDate(), xVar, mapR);
        addUpgradeableAnalyticsData(mapR, ticketEntitlement);
        mapR.put("cal.window", String.valueOf(numDaysTillExpiration));
        return mapR;
    }

    public static Map<String, String> getTicketOrderAnalyticsContextData(k kVar, TicketOrderEntitlement ticketOrderEntitlement, x xVar) {
        Map<String, String> mapR = kVar.r();
        boolean zBooleanValue = checkExpiredTicket(ticketOrderEntitlement.getStatus()).booleanValue();
        String analyticsDateString = getAnalyticsDateString(ticketOrderEntitlement.getCalendarStartDate());
        int iCountCalendarWindow = countCalendarWindow(ticketOrderEntitlement.getCalendarStartDate(), xVar);
        mapR.put("tickets.type", TICKETS_TYPE_ORDERS);
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("cal.date", analyticsDateString);
        mapR.put("cal.window", String.valueOf(iCountCalendarWindow));
        return mapR;
    }

    public static Map<String, String> getTicketUpgradeAnalyticsContextData(k kVar, TicketEntitlement ticketEntitlement) {
        Map<String, String> mapR = kVar.r();
        mapR.put("link.category", "TktsandPass");
        mapR.put("store", "Consumer");
        mapR.put("&&products", getAnalyticsProductStringForAppMonTicketUpgrades(ticketEntitlement));
        return mapR;
    }

    public static Map<String, String> getTicketWDWAnalyticsContextData(k kVar, WDWEntitlement wDWEntitlement, boolean z, x xVar) {
        Map<String, String> mapR = kVar.r();
        boolean zBooleanValue = checkExpiredTicket(wDWEntitlement.getStatus()).booleanValue();
        boolean zIsAnnualPass = wDWEntitlement.isAnnualPass();
        int daysRemaining = wDWEntitlement.getDaysRemaining();
        String formattedDate = wDWEntitlement.getFormattedDate();
        Integer numDaysTillExpiration = daysTillExpiration(xVar, wDWEntitlement.getFormattedDate());
        mapR.put("cal.window", formattedDate);
        mapR.put("blockout", String.valueOf(z ? 1 : 0));
        mapR.put("tickets.expired", String.valueOf(zBooleanValue ? 1 : 0));
        mapR.put("daysLeft", String.valueOf(daysRemaining));
        mapR.put("ap", String.valueOf(zIsAnnualPass ? 1 : 0));
        mapR.put("&&products", getAnalyticsProductString(wDWEntitlement));
        mapR.put("cal.window", String.valueOf(numDaysTillExpiration));
        return mapR;
    }

    public static Map<String, String> getViewOrCancelReservationAnalyticsContextData(k kVar, ReservationItem reservationItem) {
        Map<String, String> mapR = kVar.r();
        mapR.put("link.category", "TktsandPass");
        Date arrivalDate = reservationItem.getArrivalDate();
        Calendar.getInstance().setTime(arrivalDate);
        x xVar = new x();
        int iIntValue = daysTillExpiration(xVar, xVar.h(arrivalDate, ARRIVAL_DATE_FORMAT)).intValue();
        mapR.put("cal.date", xVar.h(arrivalDate, ARRIVAL_DATE_FORMAT));
        mapR.put("cal.window", String.valueOf(iIntValue));
        return mapR;
    }

    public static Map<String, String> getAnalyticsContextData(k kVar, x xVar, Entitlement entitlement, boolean z) {
        String str;
        Map<String, String> mapR = kVar.r();
        mapR.put("ticket.code", ((AnnualPass) entitlement).getPassType());
        if (z) {
            str = "Scan";
        } else {
            str = "Manual";
        }
        mapR.put("addpayment.type", str);
        mapR.put("claim.ticket", CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1);
        return mapR;
    }

    public static Map<String, String> getAnalyticsContextData(k kVar, boolean z) {
        String str;
        Map<String, String> mapR = kVar.r();
        if (z) {
            str = "Scan";
        } else {
            str = "Manual";
        }
        mapR.put("claim.ticket", CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1);
        mapR.put("view.type", str);
        return mapR;
    }

    private static AnalyticsContextData getAnalyticsContextData(Entitlement entitlement) {
        String passType;
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$data$entitlements$features$Entitlement$Type[entitlement.getType().ordinal()];
        String string = TICKETS_TYPE_ANNUAL_PASS;
        if (i == 4) {
            passType = ((AnnualPass) entitlement).getPassType();
        } else if (i == 5) {
            WDWEntitlement wDWEntitlement = (WDWEntitlement) entitlement;
            if (!wDWEntitlement.isAnnualPass()) {
                string = TICKETS_TYPE_THEME_PARK;
            }
            passType = wDWEntitlement.getCalendarId();
        } else if (i == 6) {
            passType = ((TicketEntitlement) entitlement).getCalendarId();
            string = TICKETS_TYPE_THEME_PARK;
        } else if (i != 7) {
            passType = entitlement.getEntitlementName();
            string = entitlement.getType().toString();
        } else {
            passType = ((MainEntrancePassEntitlement) entitlement).getProductTypeId();
            string = TICKETS_TYPE_MAIN_ENTRANCE_PASS;
        }
        return new AnalyticsContextData(string, passType);
    }
}
