package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_releaseFactory implements tk0.e<RecommenderPostPurchaseCardsModuleProvider> {
    private final RecommenderModule module;
    private final tk0.j<RecommenderPostPurchaseCardsModuleProviderImpl> postPurchaseCardsModuleProvider;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private RecommenderModule_ProvideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderPostPurchaseCardsModuleProviderImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.postPurchaseCardsModuleProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderPostPurchaseCardsModuleProviderImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderPostPurchaseCardsModuleProvider provideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderPostPurchaseCardsModuleProviderImpl recommenderPostPurchaseCardsModuleProviderImpl) {
        return (RecommenderPostPurchaseCardsModuleProvider) tk0.i.e(recommenderModule.provideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_release(proxyFactory, recommenderPostPurchaseCardsModuleProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchaseCardsModuleProvider m95get() {
        return provideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderPostPurchaseCardsModuleProviderImpl) this.postPurchaseCardsModuleProvider.get());
    }
}
