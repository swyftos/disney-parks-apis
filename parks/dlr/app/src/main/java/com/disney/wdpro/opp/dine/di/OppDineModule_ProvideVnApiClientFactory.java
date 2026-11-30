package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.disney.wdpro.opp.dine.data.services.order.VnApiClient;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideVnApiClientFactory implements tk0.e<OrderPlatformApiClient> {
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<VnApiClient> vnApiClientProvider;

    private OppDineModule_ProvideVnApiClientFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<VnApiClient> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.vnApiClientProvider = jVar2;
    }

    public static OppDineModule_ProvideVnApiClientFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<VnApiClient> jVar2) {
        return new OppDineModule_ProvideVnApiClientFactory(oppDineModule, jVar, jVar2);
    }

    public static OrderPlatformApiClient provideVnApiClient(OppDineModule oppDineModule, ProxyFactory proxyFactory, VnApiClient vnApiClient) {
        return (OrderPlatformApiClient) tk0.i.e(oppDineModule.provideVnApiClient(proxyFactory, vnApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderPlatformApiClient m1272get() {
        return provideVnApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VnApiClient) this.vnApiClientProvider.get());
    }
}
