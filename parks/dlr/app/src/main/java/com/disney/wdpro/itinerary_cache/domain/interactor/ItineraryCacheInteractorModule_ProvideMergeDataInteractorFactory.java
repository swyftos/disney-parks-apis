package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory implements tk0.e<MergeDataInteractor> {
    private final tk0.j<MergeDataInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<MergeDataInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<MergeDataInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static MergeDataInteractor provideMergeDataInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, MergeDataInteractorImpl mergeDataInteractorImpl) {
        return (MergeDataInteractor) tk0.i.e(itineraryCacheInteractorModule.provideMergeDataInteractor(proxyFactory, mergeDataInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MergeDataInteractor m34get() {
        return provideMergeDataInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MergeDataInteractorImpl) this.interactorProvider.get());
    }
}
