package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideInsertItineraryItemsInteractorFactory implements jm0.e<InsertItineraryItemsInteractor> {
    private final jm0.j<InsertItineraryItemsInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideInsertItineraryItemsInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ProxyFactory> jVar, jm0.j<InsertItineraryItemsInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideInsertItineraryItemsInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ProxyFactory> jVar, jm0.j<InsertItineraryItemsInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideInsertItineraryItemsInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static InsertItineraryItemsInteractor provideInsertItineraryItemsInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, InsertItineraryItemsInteractorImpl insertItineraryItemsInteractorImpl) {
        return (InsertItineraryItemsInteractor) jm0.i.e(itineraryCacheInteractorModule.provideInsertItineraryItemsInteractor(proxyFactory, insertItineraryItemsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InsertItineraryItemsInteractor m24get() {
        return provideInsertItineraryItemsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (InsertItineraryItemsInteractorImpl) this.interactorProvider.get());
    }
}
