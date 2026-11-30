package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideLoadItineraryItemsInteractorFactory implements tk0.e<LoadItineraryItemsInteractor> {
    private final tk0.j<LoadItineraryItemsInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideLoadItineraryItemsInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<LoadItineraryItemsInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideLoadItineraryItemsInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<LoadItineraryItemsInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideLoadItineraryItemsInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static LoadItineraryItemsInteractor provideLoadItineraryItemsInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, LoadItineraryItemsInteractorImpl loadItineraryItemsInteractorImpl) {
        return (LoadItineraryItemsInteractor) tk0.i.e(itineraryCacheInteractorModule.provideLoadItineraryItemsInteractor(proxyFactory, loadItineraryItemsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoadItineraryItemsInteractor m33get() {
        return provideLoadItineraryItemsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (LoadItineraryItemsInteractorImpl) this.interactorProvider.get());
    }
}
