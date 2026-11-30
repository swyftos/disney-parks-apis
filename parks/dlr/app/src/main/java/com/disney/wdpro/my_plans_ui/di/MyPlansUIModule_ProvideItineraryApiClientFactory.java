package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClientImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideItineraryApiClientFactory implements tk0.e<ItineraryApiClient> {
    private final j<ItineraryApiClientImpl> itineraryApiClientProvider;
    private final MyPlansUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private MyPlansUIModule_ProvideItineraryApiClientFactory(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<ItineraryApiClientImpl> jVar2) {
        this.module = myPlansUIModule;
        this.proxyFactoryProvider = jVar;
        this.itineraryApiClientProvider = jVar2;
    }

    public static MyPlansUIModule_ProvideItineraryApiClientFactory create(MyPlansUIModule myPlansUIModule, j<ProxyFactory> jVar, j<ItineraryApiClientImpl> jVar2) {
        return new MyPlansUIModule_ProvideItineraryApiClientFactory(myPlansUIModule, jVar, jVar2);
    }

    public static ItineraryApiClient provideItineraryApiClient(MyPlansUIModule myPlansUIModule, ProxyFactory proxyFactory, ItineraryApiClientImpl itineraryApiClientImpl) {
        return (ItineraryApiClient) i.e(myPlansUIModule.provideItineraryApiClient(proxyFactory, itineraryApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryApiClient m261get() {
        return provideItineraryApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ItineraryApiClientImpl) this.itineraryApiClientProvider.get());
    }
}
