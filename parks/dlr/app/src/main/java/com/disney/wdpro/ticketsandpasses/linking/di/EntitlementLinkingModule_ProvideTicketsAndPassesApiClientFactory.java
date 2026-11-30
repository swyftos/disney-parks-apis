package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideTicketsAndPassesApiClientFactory implements e<TicketsAndPassesApiClient> {
    private final EntitlementLinkingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketsAndPassesApiClientImpl> ticketsAndPassesApiClientProvider;

    private EntitlementLinkingModule_ProvideTicketsAndPassesApiClientFactory(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<TicketsAndPassesApiClientImpl> jVar2) {
        this.module = entitlementLinkingModule;
        this.proxyFactoryProvider = jVar;
        this.ticketsAndPassesApiClientProvider = jVar2;
    }

    public static EntitlementLinkingModule_ProvideTicketsAndPassesApiClientFactory create(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<TicketsAndPassesApiClientImpl> jVar2) {
        return new EntitlementLinkingModule_ProvideTicketsAndPassesApiClientFactory(entitlementLinkingModule, jVar, jVar2);
    }

    public static TicketsAndPassesApiClient provideTicketsAndPassesApiClient(EntitlementLinkingModule entitlementLinkingModule, ProxyFactory proxyFactory, TicketsAndPassesApiClientImpl ticketsAndPassesApiClientImpl) {
        return (TicketsAndPassesApiClient) i.e(entitlementLinkingModule.provideTicketsAndPassesApiClient(proxyFactory, ticketsAndPassesApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesApiClient m49get() {
        return provideTicketsAndPassesApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketsAndPassesApiClientImpl) this.ticketsAndPassesApiClientProvider.get());
    }
}
