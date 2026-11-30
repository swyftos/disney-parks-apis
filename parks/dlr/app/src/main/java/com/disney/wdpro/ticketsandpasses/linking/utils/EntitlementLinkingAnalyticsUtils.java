package com.disney.wdpro.ticketsandpasses.linking.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingAnnualPass;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementLinkingAnalyticsUtils {
    private static final String DLR_TICKETS_TYPE_ANNUAL_PASS = "Magic Key";
    private static final String TICKETS_TYPE_MEMORY_MAKER = "med";
    private static final String TICKETS_TYPE_THEME_PARK = "Theme Park";
    private static final String WDW_TICKETS_TYPE_ANNUAL_PASS = "Annual Pass";

    private static class AnalyticsContextData {
        private final String entitlementCode;
        private final String entitlementType;

        AnalyticsContextData(String str, String str2) {
            this.entitlementType = str;
            this.entitlementCode = str2;
        }

        String getEntitlementCode() {
            return this.entitlementCode;
        }

        String getEntitlementType() {
            return this.entitlementType;
        }
    }

    public static Map<String, String> getAnalyticsContextData(k kVar, boolean z) {
        Map<String, String> mapR = kVar.r();
        String str = z ? "Scan" : "Manual";
        mapR.put("claim.ticket", "1");
        mapR.put("view.type", str);
        return mapR;
    }

    public static String getAnalyticsProductString(LinkingEntitlement linkingEntitlement, n nVar) {
        StringBuilder sb = new StringBuilder();
        AnalyticsContextData analyticsContextData = getAnalyticsContextData(linkingEntitlement, nVar);
        sb.append(String.format("%1$s;%2$s;%3$s;%4$s", analyticsContextData.getEntitlementType(), analyticsContextData.getEntitlementCode(), "1", "0.00"));
        return sb.toString();
    }

    private static AnalyticsContextData getAnalyticsContextData(LinkingEntitlement linkingEntitlement, n nVar) {
        String calendarId;
        String calendarId2;
        String ticketType;
        String calendarId3;
        String calendarId4;
        String categoryId = linkingEntitlement.getCategoryId();
        categoryId.getClass();
        switch (categoryId) {
            case "MemoryMaker":
                if (linkingEntitlement instanceof LinkingTicket) {
                    calendarId = ((LinkingTicket) linkingEntitlement).getCalendarId();
                } else {
                    calendarId = linkingEntitlement.getCalendarId();
                }
                calendarId2 = calendarId;
                ticketType = TICKETS_TYPE_MEMORY_MAKER;
                break;
            case "SpecialEvent":
            case "ThemePark":
                if (linkingEntitlement instanceof LinkingTicket) {
                    calendarId3 = ((LinkingTicket) linkingEntitlement).getCalendarId();
                } else {
                    calendarId3 = linkingEntitlement.getCalendarId();
                }
                calendarId2 = calendarId3;
                ticketType = TICKETS_TYPE_THEME_PARK;
                break;
            case "AnnualPass":
                if (linkingEntitlement instanceof LinkingAnnualPass) {
                    calendarId4 = ((LinkingAnnualPass) linkingEntitlement).getCalendarId();
                } else {
                    calendarId4 = linkingEntitlement.getCalendarId();
                }
                if (DisneyThemePark.WDW.getDisneyThemeParkKey().equals(nVar.h())) {
                    ticketType = "Annual Pass";
                } else {
                    ticketType = DLR_TICKETS_TYPE_ANNUAL_PASS;
                }
                calendarId2 = calendarId4;
                break;
            default:
                calendarId2 = linkingEntitlement.getCalendarId();
                if (y.b(calendarId2)) {
                    calendarId2 = linkingEntitlement.getEntitlementId();
                }
                ticketType = linkingEntitlement.getTicketType();
                if (y.b(ticketType)) {
                    ticketType = linkingEntitlement.getType().toString();
                    break;
                }
                break;
        }
        return new AnalyticsContextData(ticketType, calendarId2);
    }
}
