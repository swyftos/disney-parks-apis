package com.disney.wdpro.dlr;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class a implements APCommerceConfiguration {
    private final Context context;
    private final DLRSecretConfig dlrSecretConfig;
    private final GlobalResourceManager globalResourceManager;
    private final sk0.a<TicketsAndPassesConfiguration> ticketsAndPassesConfiguration;
    private final TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider;

    @Inject
    public a(TicketsAndPassesNavigationEntriesProvider ticketsAndPassesNavigationEntriesProvider, sk0.a<TicketsAndPassesConfiguration> aVar, Context context, DLRSecretConfig dLRSecretConfig, GlobalResourceManager globalResourceManager) {
        this.ticketsAndPassesNavigationEntriesProvider = ticketsAndPassesNavigationEntriesProvider;
        this.ticketsAndPassesConfiguration = aVar;
        this.context = context;
        this.dlrSecretConfig = dLRSecretConfig;
        this.globalResourceManager = globalResourceManager;
    }

    public String getAPCommerceHelpDeskPhoneNumber() {
        return this.globalResourceManager.getHelpDeskNumber("annualPasses");
    }

    public IntentNavigationEntry getLinkPassesNavigationEntry() {
        return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getLinkingNavigationEntry();
    }

    public DisneyThemePark getThemePark() {
        return DisneyThemePark.DLR;
    }

    public String getThemeParkUrlAddress() {
        return this.context.getString(t.dlr_url_address);
    }

    public NavigationEntry getTicketAndPassesNavigationEntry() {
        return this.ticketsAndPassesNavigationEntriesProvider.getTicketsAndPassesNavigationEntry();
    }

    public boolean isNewRelicAnalyticsTrackerEnabled() {
        return this.dlrSecretConfig.getNewRelicAnalyticsTrackerEnabled();
    }

    public boolean isScreenRecordingEnabled() {
        return false;
    }

    public boolean useEnv2() {
        return false;
    }

    public boolean useMockServices() {
        return false;
    }
}
