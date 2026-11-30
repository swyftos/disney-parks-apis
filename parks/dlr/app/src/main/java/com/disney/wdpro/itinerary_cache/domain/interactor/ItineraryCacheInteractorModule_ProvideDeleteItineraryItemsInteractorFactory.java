package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideDeleteItineraryItemsInteractorFactory implements tk0.e<DeleteItineraryItemsInteractor> {
    private final tk0.j<DeleteItineraryItemsInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideDeleteItineraryItemsInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<DeleteItineraryItemsInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideDeleteItineraryItemsInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<DeleteItineraryItemsInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideDeleteItineraryItemsInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static DeleteItineraryItemsInteractor provideDeleteItineraryItemsInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, DeleteItineraryItemsInteractorImpl deleteItineraryItemsInteractorImpl) {
        return (DeleteItineraryItemsInteractor) tk0.i.e(itineraryCacheInteractorModule.provideDeleteItineraryItemsInteractor(proxyFactory, deleteItineraryItemsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeleteItineraryItemsInteractor m12get() {
        return provideDeleteItineraryItemsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DeleteItineraryItemsInteractorImpl) this.interactorProvider.get());
    }
}
