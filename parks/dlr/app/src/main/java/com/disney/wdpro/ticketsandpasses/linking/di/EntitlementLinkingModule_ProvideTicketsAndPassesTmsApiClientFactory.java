package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideTicketsAndPassesTmsApiClientFactory implements e<TicketsAndPassesTmsApiClient> {
    private final EntitlementLinkingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketsAndPassesTmsApiClientImpl> ticketsAndPassesTmsApiClientProvider;

    private EntitlementLinkingModule_ProvideTicketsAndPassesTmsApiClientFactory(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<TicketsAndPassesTmsApiClientImpl> jVar2) {
        this.module = entitlementLinkingModule;
        this.proxyFactoryProvider = jVar;
        this.ticketsAndPassesTmsApiClientProvider = jVar2;
    }

    public static EntitlementLinkingModule_ProvideTicketsAndPassesTmsApiClientFactory create(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<TicketsAndPassesTmsApiClientImpl> jVar2) {
        return new EntitlementLinkingModule_ProvideTicketsAndPassesTmsApiClientFactory(entitlementLinkingModule, jVar, jVar2);
    }

    public static TicketsAndPassesTmsApiClient provideTicketsAndPassesTmsApiClient(EntitlementLinkingModule entitlementLinkingModule, ProxyFactory proxyFactory, TicketsAndPassesTmsApiClientImpl ticketsAndPassesTmsApiClientImpl) {
        return (TicketsAndPassesTmsApiClient) i.e(entitlementLinkingModule.provideTicketsAndPassesTmsApiClient(proxyFactory, ticketsAndPassesTmsApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesTmsApiClient m51get() {
        return provideTicketsAndPassesTmsApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketsAndPassesTmsApiClientImpl) this.ticketsAndPassesTmsApiClientProvider.get());
    }
}
