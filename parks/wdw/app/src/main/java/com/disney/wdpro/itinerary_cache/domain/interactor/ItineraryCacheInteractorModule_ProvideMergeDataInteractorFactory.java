package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory implements jm0.e<MergeDataInteractor> {
    private final jm0.j<MergeDataInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ProxyFactory> jVar, jm0.j<MergeDataInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, jm0.j<ProxyFactory> jVar, jm0.j<MergeDataInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideMergeDataInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static MergeDataInteractor provideMergeDataInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, MergeDataInteractorImpl mergeDataInteractorImpl) {
        return (MergeDataInteractor) jm0.i.e(itineraryCacheInteractorModule.provideMergeDataInteractor(proxyFactory, mergeDataInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MergeDataInteractor m34get() {
        return provideMergeDataInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MergeDataInteractorImpl) this.interactorProvider.get());
    }
}
