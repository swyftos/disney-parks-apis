package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventsApiClientFactory implements e<SpecialEventsApiClient> {
    private final SpecialEventCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceLocalContext> specialEventCommerceLocalContextProvider;
    private final j<SpecialEventsApiClientImpl> specialEventsApiClientProvider;

    private SpecialEventCommerceUIModule_ProvideSpecialEventsApiClientFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventsApiClientImpl> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<SpecialEventCommerceLocalContext> jVar4) {
        this.module = specialEventCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.specialEventsApiClientProvider = jVar2;
        this.specialEventCommerceConfigurationProvider = jVar3;
        this.specialEventCommerceLocalContextProvider = jVar4;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventsApiClientFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventsApiClientImpl> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<SpecialEventCommerceLocalContext> jVar4) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventsApiClientFactory(specialEventCommerceUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static SpecialEventsApiClient provideSpecialEventsApiClient(SpecialEventCommerceUIModule specialEventCommerceUIModule, ProxyFactory proxyFactory, SpecialEventsApiClientImpl specialEventsApiClientImpl, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        return (SpecialEventsApiClient) i.e(specialEventCommerceUIModule.provideSpecialEventsApiClient(proxyFactory, specialEventsApiClientImpl, specialEventCommerceConfiguration, specialEventCommerceLocalContext));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsApiClient m13get() {
        return provideSpecialEventsApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SpecialEventsApiClientImpl) this.specialEventsApiClientProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (SpecialEventCommerceLocalContext) this.specialEventCommerceLocalContextProvider.get());
    }
}
