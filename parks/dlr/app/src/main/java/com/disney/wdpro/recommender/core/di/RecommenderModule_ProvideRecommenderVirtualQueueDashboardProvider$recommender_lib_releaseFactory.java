package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderVirtualQueueDashboardProvider$recommender_lib_releaseFactory implements tk0.e<RecommenderVirtualQueueDashboardProvider> {
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderVirtualQueueDashboardProviderImpl> recommenderVirtualQueueDashboardProvider;

    private RecommenderModule_ProvideRecommenderVirtualQueueDashboardProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderVirtualQueueDashboardProviderImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderVirtualQueueDashboardProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderVirtualQueueDashboardProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderVirtualQueueDashboardProviderImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderVirtualQueueDashboardProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderVirtualQueueDashboardProvider provideRecommenderVirtualQueueDashboardProvider$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderVirtualQueueDashboardProviderImpl recommenderVirtualQueueDashboardProviderImpl) {
        return (RecommenderVirtualQueueDashboardProvider) tk0.i.e(recommenderModule.provideRecommenderVirtualQueueDashboardProvider$recommender_lib_release(proxyFactory, recommenderVirtualQueueDashboardProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderVirtualQueueDashboardProvider m99get() {
        return provideRecommenderVirtualQueueDashboardProvider$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderVirtualQueueDashboardProviderImpl) this.recommenderVirtualQueueDashboardProvider.get());
    }
}
