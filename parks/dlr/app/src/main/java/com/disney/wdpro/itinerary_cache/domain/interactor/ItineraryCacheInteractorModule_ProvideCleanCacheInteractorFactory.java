package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ItineraryCacheInteractorModule_ProvideCleanCacheInteractorFactory implements tk0.e<CleanCacheInteractor> {
    private final tk0.j<CleanCacheInteractorImpl> interactorProvider;
    private final ItineraryCacheInteractorModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private ItineraryCacheInteractorModule_ProvideCleanCacheInteractorFactory(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<CleanCacheInteractorImpl> jVar2) {
        this.module = itineraryCacheInteractorModule;
        this.proxyFactoryProvider = jVar;
        this.interactorProvider = jVar2;
    }

    public static ItineraryCacheInteractorModule_ProvideCleanCacheInteractorFactory create(ItineraryCacheInteractorModule itineraryCacheInteractorModule, tk0.j<ProxyFactory> jVar, tk0.j<CleanCacheInteractorImpl> jVar2) {
        return new ItineraryCacheInteractorModule_ProvideCleanCacheInteractorFactory(itineraryCacheInteractorModule, jVar, jVar2);
    }

    public static CleanCacheInteractor provideCleanCacheInteractor(ItineraryCacheInteractorModule itineraryCacheInteractorModule, ProxyFactory proxyFactory, CleanCacheInteractorImpl cleanCacheInteractorImpl) {
        return (CleanCacheInteractor) tk0.i.e(itineraryCacheInteractorModule.provideCleanCacheInteractor(proxyFactory, cleanCacheInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CleanCacheInteractor m11get() {
        return provideCleanCacheInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CleanCacheInteractorImpl) this.interactorProvider.get());
    }
}
