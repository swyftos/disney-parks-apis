package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import com.disney.wdpro.secommerce.api.cms.DscribeApiClient;
import com.disney.wdpro.secommerce.api.cms.DscribeApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventsLearnMoreApiClientFactory implements e<DscribeApiClient> {
    private final j<DscribeApiClientImpl> learnMoreApiClientProvider;
    private final SpecialEventCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceLocalContext> specialEventCommerceLocalContextProvider;

    private SpecialEventCommerceUIModule_ProvideSpecialEventsLearnMoreApiClientFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<DscribeApiClientImpl> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<SpecialEventCommerceLocalContext> jVar4) {
        this.module = specialEventCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.learnMoreApiClientProvider = jVar2;
        this.specialEventCommerceConfigurationProvider = jVar3;
        this.specialEventCommerceLocalContextProvider = jVar4;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventsLearnMoreApiClientFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<DscribeApiClientImpl> jVar2, j<SpecialEventCommerceConfiguration> jVar3, j<SpecialEventCommerceLocalContext> jVar4) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventsLearnMoreApiClientFactory(specialEventCommerceUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static DscribeApiClient provideSpecialEventsLearnMoreApiClient(SpecialEventCommerceUIModule specialEventCommerceUIModule, ProxyFactory proxyFactory, DscribeApiClientImpl dscribeApiClientImpl, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        return (DscribeApiClient) i.e(specialEventCommerceUIModule.provideSpecialEventsLearnMoreApiClient(proxyFactory, dscribeApiClientImpl, specialEventCommerceConfiguration, specialEventCommerceLocalContext));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DscribeApiClient m15get() {
        return provideSpecialEventsLearnMoreApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DscribeApiClientImpl) this.learnMoreApiClientProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (SpecialEventCommerceLocalContext) this.specialEventCommerceLocalContextProvider.get());
    }
}
