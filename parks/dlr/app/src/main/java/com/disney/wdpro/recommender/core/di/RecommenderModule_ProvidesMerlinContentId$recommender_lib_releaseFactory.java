package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.commons.n;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvidesMerlinContentId$recommender_lib_releaseFactory implements tk0.e<String> {
    private final RecommenderModule module;
    private final tk0.j<n> parkAppConfigurationProvider;

    private RecommenderModule_ProvidesMerlinContentId$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<n> jVar) {
        this.module = recommenderModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static RecommenderModule_ProvidesMerlinContentId$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<n> jVar) {
        return new RecommenderModule_ProvidesMerlinContentId$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static String providesMerlinContentId$recommender_lib_release(RecommenderModule recommenderModule, n nVar) {
        return (String) tk0.i.e(recommenderModule.providesMerlinContentId$recommender_lib_release(nVar));
    }

    public String get() {
        return providesMerlinContentId$recommender_lib_release(this.module, (n) this.parkAppConfigurationProvider.get());
    }
}
