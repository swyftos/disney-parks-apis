package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderGenieOfferCardProvider$recommender_lib_releaseFactory implements tk0.e<RecommenderGenieOfferCardProvider> {
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderGenieOfferCardProviderImpl> recommenderGenieOfferCardProvider;

    private RecommenderModule_ProvideRecommenderGenieOfferCardProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderGenieOfferCardProviderImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderGenieOfferCardProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderGenieOfferCardProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderGenieOfferCardProviderImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderGenieOfferCardProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderGenieOfferCardProvider provideRecommenderGenieOfferCardProvider$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl) {
        return (RecommenderGenieOfferCardProvider) tk0.i.e(recommenderModule.provideRecommenderGenieOfferCardProvider$recommender_lib_release(proxyFactory, recommenderGenieOfferCardProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieOfferCardProvider m91get() {
        return provideRecommenderGenieOfferCardProvider$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderGenieOfferCardProviderImpl) this.recommenderGenieOfferCardProvider.get());
    }
}
