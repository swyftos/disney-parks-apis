package com.disney.wdpro.apcommerce;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface APCommerceConfiguration {
    String getAPCommerceHelpDeskPhoneNumber();

    IntentNavigationEntry getLinkPassesNavigationEntry();

    DisneyThemePark getThemePark();

    String getThemeParkUrlAddress();

    NavigationEntry getTicketAndPassesNavigationEntry();

    boolean isNewRelicAnalyticsTrackerEnabled();

    boolean isScreenRecordingEnabled();

    boolean useEnv2();

    boolean useMockServices();
}
