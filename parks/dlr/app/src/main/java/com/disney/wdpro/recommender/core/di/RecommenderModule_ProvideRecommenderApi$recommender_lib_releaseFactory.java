package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import com.disney.wdpro.recommender.services.RecommenderServiceApiImpl;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderApi$recommender_lib_releaseFactory implements tk0.e<RecommenderServiceApi> {
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RecommenderServiceApiImpl> recommenderServiceApiProvider;

    private RecommenderModule_ProvideRecommenderApi$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderServiceApiImpl> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.recommenderServiceApiProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderApi$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<RecommenderServiceApiImpl> jVar2) {
        return new RecommenderModule_ProvideRecommenderApi$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderServiceApi provideRecommenderApi$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, RecommenderServiceApiImpl recommenderServiceApiImpl) {
        return (RecommenderServiceApi) tk0.i.e(recommenderModule.provideRecommenderApi$recommender_lib_release(proxyFactory, recommenderServiceApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceApi m88get() {
        return provideRecommenderApi$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RecommenderServiceApiImpl) this.recommenderServiceApiProvider.get());
    }
}
