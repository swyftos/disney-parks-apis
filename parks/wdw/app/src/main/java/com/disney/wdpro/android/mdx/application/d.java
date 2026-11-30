package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
public class d implements com.disney.wdpro.commons.i, s60.k, EntitlementLinkingConfiguration {
    public static final String PREF_ALL_GATED_FEATURES = "show_all_gated_features";
    public static final String PREF_ENVIRONMENT_PRODUCTION = "production";
    private final Context context;
    private final GlobalResourceManager globalResourceManager;
    private final im0.a<TicketsAndPassesConfiguration> ticketsAndPassesConfiguration;

    @Inject
    public d(Context context, im0.a<TicketsAndPassesConfiguration> aVar, GlobalResourceManager globalResourceManager) {
        this.context = context;
        this.ticketsAndPassesConfiguration = aVar;
        this.globalResourceManager = globalResourceManager;
    }

    public IntentNavigationEntry a(String str) {
        return new IntentNavigationEntry.b(ResortReservationDetailsActivity.createIntentForReservation(this.context, str, am.d.c(am.d.d(this.context, false)), Boolean.TRUE, (Boolean) null)).m();
    }

    public boolean b(String str) {
        return !jl.a.TICKET_SALES_DISABLED_COUNTRIES.contains(str);
    }

    public DestinationCode getDestinationCode() {
        return DestinationCode.WDW;
    }

    public DisneyThemePark getThemePark() {
        return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getThemePark();
    }

    public String getThemeParkUrlAddress() {
        return this.context.getString(vk.k.help_and_support_id_finder_url_address);
    }

    public String getTicketsAndPassesHelpDeskDialPhoneNumber() {
        return this.globalResourceManager.getHelpDeskNumber("tickets");
    }

    public String getTicketsAndPassesHelpDeskDisplayedPhoneNumber() {
        return this.globalResourceManager.getHelpDeskNumber("tickets");
    }

    public boolean useMockServices() {
        return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).useMockServices();
    }
}
