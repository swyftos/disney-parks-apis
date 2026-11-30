package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.ui.interfaces.KaleidoscopeProvider;
import com.disney.wdpro.recommender.ui.lottie.KaleidoscopeNetworkProvider;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideKaleidoscopeProvider$recommender_lib_releaseFactory implements tk0.e<KaleidoscopeProvider> {
    private final tk0.j<KaleidoscopeNetworkProvider> implProvider;
    private final RecommenderModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private RecommenderModule_ProvideKaleidoscopeProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<KaleidoscopeNetworkProvider> jVar2) {
        this.module = recommenderModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static RecommenderModule_ProvideKaleidoscopeProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<ProxyFactory> jVar, tk0.j<KaleidoscopeNetworkProvider> jVar2) {
        return new RecommenderModule_ProvideKaleidoscopeProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static KaleidoscopeProvider provideKaleidoscopeProvider$recommender_lib_release(RecommenderModule recommenderModule, ProxyFactory proxyFactory, KaleidoscopeNetworkProvider kaleidoscopeNetworkProvider) {
        return (KaleidoscopeProvider) tk0.i.e(recommenderModule.provideKaleidoscopeProvider$recommender_lib_release(proxyFactory, kaleidoscopeNetworkProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KaleidoscopeProvider m83get() {
        return provideKaleidoscopeProvider$recommender_lib_release(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (KaleidoscopeNetworkProvider) this.implProvider.get());
    }
}
