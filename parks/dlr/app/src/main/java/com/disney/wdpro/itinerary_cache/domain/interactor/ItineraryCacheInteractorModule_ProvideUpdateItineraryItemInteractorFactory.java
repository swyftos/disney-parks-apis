package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideUpdateItineraryItemInteractorFactory implements tk0.e<UpdateItineraryItemInteractor> {
    private final tk0.j<UpdateItineraryItemInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideUpdateItineraryItemInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<UpdateItineraryItemInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideUpdateItineraryItemInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<UpdateItineraryItemInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideUpdateItineraryItemInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static UpdateItineraryItemInteractor provideUpdateItineraryItemInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, UpdateItineraryItemInteractorImpl updateItineraryItemInteractorImpl) {
        return (UpdateItineraryItemInteractor) tk0.i.e(itineraryCacheInteractorModule.provideUpdateItineraryItemInteractor(proxyFactory, updateItineraryItemInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdateItineraryItemInteractor m48get() {
        return provideUpdateItineraryItemInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (UpdateItineraryItemInteractorImpl) this.interactorProvider.get());
    }
}
