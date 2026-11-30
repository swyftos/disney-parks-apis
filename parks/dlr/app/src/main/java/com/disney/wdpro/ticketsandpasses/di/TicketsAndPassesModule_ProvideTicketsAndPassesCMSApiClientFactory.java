package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.cms.TicketsAndPassesCMSApiClientImpl;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideTicketsAndPassesCMSApiClientFactory implements tk0.e<TicketsAndPassesCMSApiClient> {
    private final TicketsAndPassesModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketsAndPassesCMSApiClientImpl> ticketsAndPassesCMSApiClientImplProvider;

    private TicketsAndPassesModule_ProvideTicketsAndPassesCMSApiClientFactory(TicketsAndPassesModule ticketsAndPassesModule, j<ProxyFactory> jVar, j<TicketsAndPassesCMSApiClientImpl> jVar2) {
        this.module = ticketsAndPassesModule;
        this.proxyFactoryProvider = jVar;
        this.ticketsAndPassesCMSApiClientImplProvider = jVar2;
    }

    public static TicketsAndPassesModule_ProvideTicketsAndPassesCMSApiClientFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<ProxyFactory> jVar, j<TicketsAndPassesCMSApiClientImpl> jVar2) {
        return new TicketsAndPassesModule_ProvideTicketsAndPassesCMSApiClientFactory(ticketsAndPassesModule, jVar, jVar2);
    }

    public static TicketsAndPassesCMSApiClient provideTicketsAndPassesCMSApiClient(TicketsAndPassesModule ticketsAndPassesModule, ProxyFactory proxyFactory, TicketsAndPassesCMSApiClientImpl ticketsAndPassesCMSApiClientImpl) {
        return (TicketsAndPassesCMSApiClient) tk0.i.e(ticketsAndPassesModule.provideTicketsAndPassesCMSApiClient(proxyFactory, ticketsAndPassesCMSApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesCMSApiClient m29get() {
        return provideTicketsAndPassesCMSApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketsAndPassesCMSApiClientImpl) this.ticketsAndPassesCMSApiClientImplProvider.get());
    }
}
