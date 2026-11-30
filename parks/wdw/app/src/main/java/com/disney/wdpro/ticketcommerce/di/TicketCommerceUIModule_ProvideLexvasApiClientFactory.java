package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideLexvasApiClientFactory implements e<LexvasApiClient> {
    private final j<x> clientProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;

    private TicketCommerceUIModule_ProvideLexvasApiClientFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<x> jVar2, j<TicketsAndPassesEnvironment> jVar3, j<com.disney.wdpro.commons.x> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.clientProvider = jVar2;
        this.environmentProvider = jVar3;
        this.timeProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static TicketCommerceUIModule_ProvideLexvasApiClientFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<x> jVar2, j<TicketsAndPassesEnvironment> jVar3, j<com.disney.wdpro.commons.x> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        return new TicketCommerceUIModule_ProvideLexvasApiClientFactory(ticketCommerceUIModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static LexvasApiClient provideLexvasApiClient(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, com.disney.wdpro.commons.x xVar2, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return (LexvasApiClient) i.e(ticketCommerceUIModule.provideLexvasApiClient(proxyFactory, xVar, ticketsAndPassesEnvironment, xVar2, tnPClientServicesNewRelicCrashHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexvasApiClient m19get() {
        return provideLexvasApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (x) this.clientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
