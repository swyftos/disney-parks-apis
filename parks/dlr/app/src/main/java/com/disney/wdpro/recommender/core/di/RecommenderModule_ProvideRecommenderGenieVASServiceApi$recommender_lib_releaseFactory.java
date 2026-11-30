package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApiImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderGenieVASServiceApi$recommender_lib_releaseFactory implements tk0.e<RecommenderGenieVASServiceApi> {
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderGenieVASServiceApiImpl> recommenderGenieVASServiceApiProvider;

    private RecommenderModule_ProvideRecommenderGenieVASServiceApi$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderGenieVASServiceApiImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderGenieVASServiceApiProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderGenieVASServiceApi$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderGenieVASServiceApiImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderGenieVASServiceApi$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderGenieVASServiceApi provideRecommenderGenieVASServiceApi$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderGenieVASServiceApiImpl recommenderGenieVASServiceApiImpl) {
        return (RecommenderGenieVASServiceApi) tk0.i.e(recommenderModule.provideRecommenderGenieVASServiceApi$recommender_lib_release(proxyFactory, recommenderGenieVASServiceApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieVASServiceApi m92get() {
        return provideRecommenderGenieVASServiceApi$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderGenieVASServiceApiImpl) this.recommenderGenieVASServiceApiProvider.get());
    }
}
