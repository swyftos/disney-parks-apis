package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.analytics.AnalyticsManager;
import com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClient;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesReassignActivity;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesViewFragment;
import com.disney.wdpro.ticketsandpasses.ui.managers.EntitlementsManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface TicketsAndPassesComponent {
    AnalyticsManager getAnalyticsManager();

    EntitlementsManager getEntitlementsManager();

    OfflineContentManager getOfflineContentManager();

    TicketsAndPassesCMSApiClient getTicketsAndPassesCMSApiClient();

    x getTime();

    void inject(TicketsAndPassesReassignActivity ticketsAndPassesReassignActivity);

    void inject(TicketsAndPassesViewActivity ticketsAndPassesViewActivity);

    void inject(TicketsAndPassesViewFragment ticketsAndPassesViewFragment);
}
