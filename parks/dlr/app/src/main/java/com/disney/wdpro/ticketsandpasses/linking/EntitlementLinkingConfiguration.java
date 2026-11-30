package com.disney.wdpro.ticketsandpasses.linking;

import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface EntitlementLinkingConfiguration {
    DisneyThemePark getThemePark();

    String getThemeParkUrlAddress();

    String getTicketsAndPassesHelpDeskDialPhoneNumber();

    String getTicketsAndPassesHelpDeskDisplayedPhoneNumber();

    boolean useMockServices();
}
