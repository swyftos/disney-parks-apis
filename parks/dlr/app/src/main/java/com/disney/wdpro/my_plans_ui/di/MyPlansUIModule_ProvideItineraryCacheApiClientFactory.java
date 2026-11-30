package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideItineraryCacheApiClientFactory implements tk0.e<ItineraryCacheApiClient> {
    private final j<ItineraryCacheApiClientImpl> itineraryCacheApiClientProvider;
    private final MyPlansUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MyPlansUIModule_ProvideItineraryCacheApiClientFactory(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<ItineraryCacheApiClientImpl> jVar2) {
        this.module = myPlansUIModule;
        this.proxyFactoryProvider = jVar;
        this.itineraryCacheApiClientProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideItineraryCacheApiClientFactory create(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<ItineraryCacheApiClientImpl> jVar2) {
        return new MyPlansUIModule_ProvideItineraryCacheApiClientFactory(myPlansUIModule, jVar, jVar2);
    }

    public static ItineraryCacheApiClient provideItineraryCacheApiClient(MyPlansUIModule myPlansUIModule, ProxyFactory proxyFactory, ItineraryCacheApiClientImpl itineraryCacheApiClientImpl) {
        return (ItineraryCacheApiClient) i.e(myPlansUIModule.provideItineraryCacheApiClient(proxyFactory, itineraryCacheApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryCacheApiClient m262get() {
        return provideItineraryCacheApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ItineraryCacheApiClientImpl) this.itineraryCacheApiClientProvider.get());
    }
}
