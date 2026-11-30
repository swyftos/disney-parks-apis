package com.disney.wdpro.ticketsandpasses.linking;

import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;

/* JADX INFO: loaded from: classes28.dex */
public interface EntitlementLinkingConfiguration {
    DisneyThemePark getThemePark();

    String getThemeParkUrlAddress();

    String getTicketsAndPassesHelpDeskDialPhoneNumber();

    String getTicketsAndPassesHelpDeskDisplayedPhoneNumber();

    boolean useMockServices();
}
