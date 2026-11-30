package com.disney.wdpro.dlr;

import android.content.Context;
import com.disney.wdpro.base_sales_ui_lib.utils.AdobeTargetResponseManager;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<AdobeTargetResponseManager> adobeTargetResponseManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.utils.a> dashboardLinkCategoryProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;
    private final tk0.j<TicketSalesHostContext> ticketSalesHostContextProvider;
    private final tk0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final tk0.j<Vendomatic> vendomaticProvider;

    private m(tk0.j<Context> jVar, tk0.j<DLRSecretConfig> jVar2, tk0.j<Vendomatic> jVar3, tk0.j<TicketsAndPassesConfiguration> jVar4, tk0.j<AdobeTargetResponseManager> jVar5, tk0.j<TicketSalesHostContext> jVar6, tk0.j<com.disney.wdpro.commons.h> jVar7, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar8, tk0.j<com.disney.wdpro.analytics.k> jVar9, tk0.j<com.disney.wdpro.park.dashboard.utils.a> jVar10) {
        this.contextProvider = jVar;
        this.dlrSecretConfigProvider = jVar2;
        this.vendomaticProvider = jVar3;
        this.ticketsAndPassesConfigurationProvider = jVar4;
        this.adobeTargetResponseManagerProvider = jVar5;
        this.ticketSalesHostContextProvider = jVar6;
        this.ticketSalesAvailabilityProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
        this.analyticsHelperProvider = jVar9;
        this.dashboardLinkCategoryProvider = jVar10;
    }

    public static m a(tk0.j<Context> jVar, tk0.j<DLRSecretConfig> jVar2, tk0.j<Vendomatic> jVar3, tk0.j<TicketsAndPassesConfiguration> jVar4, tk0.j<AdobeTargetResponseManager> jVar5, tk0.j<TicketSalesHostContext> jVar6, tk0.j<com.disney.wdpro.commons.h> jVar7, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar8, tk0.j<com.disney.wdpro.analytics.k> jVar9, tk0.j<com.disney.wdpro.park.dashboard.utils.a> jVar10) {
        return new m(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static l c(Context context, DLRSecretConfig dLRSecretConfig, Vendomatic vendomatic, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, AdobeTargetResponseManager adobeTargetResponseManager, TicketSalesHostContext ticketSalesHostContext, com.disney.wdpro.commons.h hVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.park.dashboard.utils.a aVar) {
        return new l(context, dLRSecretConfig, vendomatic, ticketsAndPassesConfiguration, adobeTargetResponseManager, ticketSalesHostContext, hVar, fVar, kVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((Context) this.contextProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (AdobeTargetResponseManager) this.adobeTargetResponseManagerProvider.get(), (TicketSalesHostContext) this.ticketSalesHostContextProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.park.dashboard.utils.a) this.dashboardLinkCategoryProvider.get());
    }
}
