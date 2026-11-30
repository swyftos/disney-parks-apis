package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.manager.RecommenderManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderManagerModule_ProvideRecommenderManager$recommender_lib_releaseFactory implements tk0.e<RecommenderManager> {
    private final RecommenderManagerModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderManagerImpl> recommenderManagerProvider;

    private RecommenderManagerModule_ProvideRecommenderManager$recommender_lib_releaseFactory(RecommenderManagerModule recommenderManagerModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderManagerImpl> jVar2) {
        this.module = recommenderManagerModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderManagerProvider = jVar2;
    }

    public static RecommenderManagerModule_ProvideRecommenderManager$recommender_lib_releaseFactory create(RecommenderManagerModule recommenderManagerModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderManagerImpl> jVar2) {
        return new RecommenderManagerModule_ProvideRecommenderManager$recommender_lib_releaseFactory(recommenderManagerModule, jVar, jVar2);
    }

    public static RecommenderManager provideRecommenderManager$recommender_lib_release(RecommenderManagerModule recommenderManagerModule, ProxyFactory proxyFactory, RecommenderManagerImpl recommenderManagerImpl) {
        return (RecommenderManager) tk0.i.e(recommenderManagerModule.provideRecommenderManager$recommender_lib_release(proxyFactory, recommenderManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderManager m76get() {
        return provideRecommenderManager$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderManagerImpl) this.recommenderManagerProvider.get());
    }
}
