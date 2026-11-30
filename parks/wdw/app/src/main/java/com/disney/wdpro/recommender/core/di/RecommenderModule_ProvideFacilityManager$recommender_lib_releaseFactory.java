package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.FacilityManagerImpl;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvideFacilityManager$recommender_lib_releaseFactory implements jm0.e<FacilityManager> {
    private final jm0.j<FacilityManagerImpl> facilityManagerProvider;
    private final RecommenderModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private RecommenderModule_ProvideFacilityManager$recommender_lib_releaseFactory(RecommenderModule recommenderModule, jm0.j<ProxyFactory> jVar, jm0.j<FacilityManagerImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.facilityManagerProvider = jVar2;
    }

    public static RecommenderModule_ProvideFacilityManager$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, jm0.j<ProxyFactory> jVar, jm0.j<FacilityManagerImpl> jVar2) {
        return new RecommenderModule_ProvideFacilityManager$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static FacilityManager provideFacilityManager$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, FacilityManagerImpl facilityManagerImpl) {
        return (FacilityManager) jm0.i.e(recommenderModule.provideFacilityManager$recommender_lib_release(proxyFactory, facilityManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityManager m81get() {
        return provideFacilityManager$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FacilityManagerImpl) this.facilityManagerProvider.get());
    }
}
