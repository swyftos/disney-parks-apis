package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideSoftDeleteItineraryItemInteractorFactory implements jm0.e<SoftDeleteItineraryItemInteractor> {
    private final jm0.j<SoftDeleteItineraryItemInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideSoftDeleteItineraryItemInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ProxyFactory> jVar, jm0.j<SoftDeleteItineraryItemInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideSoftDeleteItineraryItemInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ProxyFactory> jVar, jm0.j<SoftDeleteItineraryItemInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideSoftDeleteItineraryItemInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static SoftDeleteItineraryItemInteractor provideSoftDeleteItineraryItemInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, SoftDeleteItineraryItemInteractorImpl softDeleteItineraryItemInteractorImpl) {
        return (SoftDeleteItineraryItemInteractor) jm0.i.e(itineraryCacheInteractorModule.provideSoftDeleteItineraryItemInteractor(proxyFactory, softDeleteItineraryItemInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SoftDeleteItineraryItemInteractor m47get() {
        return provideSoftDeleteItineraryItemInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SoftDeleteItineraryItemInteractorImpl) this.interactorProvider.get());
    }
}
