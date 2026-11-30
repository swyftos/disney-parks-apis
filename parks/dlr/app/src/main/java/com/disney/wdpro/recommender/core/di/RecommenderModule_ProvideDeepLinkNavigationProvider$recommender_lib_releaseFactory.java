package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory implements tk0.e<a0> {
    private final tk0.j<Context> contextProvider;
    private final RecommenderModule module;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<Context> jVar, tk0.j<MAParkAppConfiguration> jVar2) {
        this.module = recommenderModule;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<Context> jVar, tk0.j<MAParkAppConfiguration> jVar2) {
        return new RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static a0 provideDeepLinkNavigationProvider$recommender_lib_release(RecommenderModule recommenderModule, Context context, MAParkAppConfiguration mAParkAppConfiguration) {
        return (a0) tk0.i.e(recommenderModule.provideDeepLinkNavigationProvider$recommender_lib_release(context, mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m80get() {
        return provideDeepLinkNavigationProvider$recommender_lib_release(this.module, (Context) this.contextProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
