package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderPrePurchasePassBannerProvider$recommender_lib_releaseFactory implements tk0.e<RecommenderPrePurchasePassBannerProvider> {
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderPrePurchasePassBannerProviderImpl> recommenderPrePurchasePassBannerProvider;

    private RecommenderModule_ProvideRecommenderPrePurchasePassBannerProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderPrePurchasePassBannerProviderImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderPrePurchasePassBannerProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderPrePurchasePassBannerProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderPrePurchasePassBannerProviderImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderPrePurchasePassBannerProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderPrePurchasePassBannerProvider provideRecommenderPrePurchasePassBannerProvider$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderPrePurchasePassBannerProviderImpl recommenderPrePurchasePassBannerProviderImpl) {
        return (RecommenderPrePurchasePassBannerProvider) tk0.i.e(recommenderModule.provideRecommenderPrePurchasePassBannerProvider$recommender_lib_release(proxyFactory, recommenderPrePurchasePassBannerProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPrePurchasePassBannerProvider m96get() {
        return provideRecommenderPrePurchasePassBannerProvider$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderPrePurchasePassBannerProviderImpl) this.recommenderPrePurchasePassBannerProvider.get());
    }
}
