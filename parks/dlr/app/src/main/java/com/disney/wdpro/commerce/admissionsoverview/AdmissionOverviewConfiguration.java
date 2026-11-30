package com.disney.wdpro.commerce.admissionsoverview;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public interface AdmissionOverviewConfiguration {
    IntentNavigationEntry getAPSalesNavigationEntry();

    DisneyThemePark getThemePark();

    NavigationEntry getTicketAndPassesNavigationEntry();

    String getTicketCommerceHelpDeskPhoneNumber();

    IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2);

    Calendar getTicketSalesSellableDate();

    boolean isScreenRecordingEnabled();

    boolean useEnv2();

    boolean useMockServices();
}
