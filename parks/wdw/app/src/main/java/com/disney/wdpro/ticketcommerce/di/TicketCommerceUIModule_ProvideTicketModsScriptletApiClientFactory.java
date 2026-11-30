package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideTicketModsScriptletApiClientFactory implements e<TicketModsScriptletApiClient> {
    private final j<x> clientProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final TicketCommerceUIModule module;

    private TicketCommerceUIModule_ProvideTicketModsScriptletApiClientFactory(TicketCommerceUIModule ticketCommerceUIModule, j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        this.module = ticketCommerceUIModule;
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static TicketCommerceUIModule_ProvideTicketModsScriptletApiClientFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        return new TicketCommerceUIModule_ProvideTicketModsScriptletApiClientFactory(ticketCommerceUIModule, jVar, jVar2, jVar3);
    }

    public static TicketModsScriptletApiClient provideTicketModsScriptletApiClient(TicketCommerceUIModule ticketCommerceUIModule, x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return (TicketModsScriptletApiClient) i.e(ticketCommerceUIModule.provideTicketModsScriptletApiClient(xVar, ticketsAndPassesEnvironment, tnPClientServicesNewRelicCrashHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketModsScriptletApiClient m25get() {
        return provideTicketModsScriptletApiClient(this.module, (x) this.clientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
