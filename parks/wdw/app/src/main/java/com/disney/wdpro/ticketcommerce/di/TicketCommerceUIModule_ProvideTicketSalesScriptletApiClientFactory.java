package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideTicketSalesScriptletApiClientFactory implements e<TicketSalesScriptletApiClient> {
    private final j<x> clientProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final TicketCommerceUIModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;

    private TicketCommerceUIModule_ProvideTicketSalesScriptletApiClientFactory(TicketCommerceUIModule ticketCommerceUIModule, j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<n> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        this.module = ticketCommerceUIModule;
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.timeProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static TicketCommerceUIModule_ProvideTicketSalesScriptletApiClientFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<n> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        return new TicketCommerceUIModule_ProvideTicketSalesScriptletApiClientFactory(ticketCommerceUIModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TicketSalesScriptletApiClient provideTicketSalesScriptletApiClient(TicketCommerceUIModule ticketCommerceUIModule, x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, com.disney.wdpro.commons.x xVar2, n nVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return (TicketSalesScriptletApiClient) i.e(ticketCommerceUIModule.provideTicketSalesScriptletApiClient(xVar, ticketsAndPassesEnvironment, xVar2, nVar, tnPClientServicesNewRelicCrashHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesScriptletApiClient m27get() {
        return provideTicketSalesScriptletApiClient(this.module, (x) this.clientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
