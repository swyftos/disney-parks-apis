package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderGenieNextPlanDashboardProvider$recommender_lib_releaseFactory implements tk0.e<RecommenderGenieNextPlanDashboardProvider> {
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderGenieNextPlanDashboardProviderImpl> recommenderGenieNextPlanDashboardProvider;

    private RecommenderModule_ProvideRecommenderGenieNextPlanDashboardProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderGenieNextPlanDashboardProviderImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderGenieNextPlanDashboardProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderGenieNextPlanDashboardProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderGenieNextPlanDashboardProviderImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderGenieNextPlanDashboardProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderGenieNextPlanDashboardProvider provideRecommenderGenieNextPlanDashboardProvider$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl) {
        return (RecommenderGenieNextPlanDashboardProvider) tk0.i.e(recommenderModule.provideRecommenderGenieNextPlanDashboardProvider$recommender_lib_release(proxyFactory, recommenderGenieNextPlanDashboardProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieNextPlanDashboardProvider m89get() {
        return provideRecommenderGenieNextPlanDashboardProvider$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderGenieNextPlanDashboardProviderImpl) this.recommenderGenieNextPlanDashboardProvider.get());
    }
}
