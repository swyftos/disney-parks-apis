package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvidesExpContentId$recommender_lib_releaseFactory implements tk0.e<String> {
    private final RecommenderModule module;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private RecommenderModule_ProvidesExpContentId$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<MAParkAppConfiguration> jVar) {
        this.module = recommenderModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static RecommenderModule_ProvidesExpContentId$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<MAParkAppConfiguration> jVar) {
        return new RecommenderModule_ProvidesExpContentId$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static String providesExpContentId$recommender_lib_release(RecommenderModule recommenderModule, MAParkAppConfiguration mAParkAppConfiguration) {
        return (String) tk0.i.e(recommenderModule.providesExpContentId$recommender_lib_release(mAParkAppConfiguration));
    }

    public String get() {
        return providesExpContentId$recommender_lib_release(this.module, (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
