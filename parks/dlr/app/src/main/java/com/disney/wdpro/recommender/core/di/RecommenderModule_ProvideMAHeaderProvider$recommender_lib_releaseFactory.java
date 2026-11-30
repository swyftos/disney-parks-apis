package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory implements tk0.e<MAHeaderProvider> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.module = recommenderModule;
        this.authenticationManagerProvider = jVar;
    }

    public static RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static MAHeaderProvider provideMAHeaderProvider$recommender_lib_release(RecommenderModule recommenderModule, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (MAHeaderProvider) tk0.i.e(recommenderModule.provideMAHeaderProvider$recommender_lib_release(fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m85get() {
        return provideMAHeaderProvider$recommender_lib_release(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
