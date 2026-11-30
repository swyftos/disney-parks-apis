package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory implements jm0.e<c0> {
    private final jm0.j<Context> contextProvider;
    private final RecommenderModule module;
    private final jm0.j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, jm0.j<Context> jVar, jm0.j<MAParkAppConfiguration> jVar2) {
        this.module = recommenderModule;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, jm0.j<Context> jVar, jm0.j<MAParkAppConfiguration> jVar2) {
        return new RecommenderModule_ProvideDeepLinkNavigationProvider$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static c0 provideDeepLinkNavigationProvider$recommender_lib_release(RecommenderModule recommenderModule, Context context, MAParkAppConfiguration mAParkAppConfiguration) {
        return (c0) jm0.i.e(recommenderModule.provideDeepLinkNavigationProvider$recommender_lib_release(context, mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m80get() {
        return provideDeepLinkNavigationProvider$recommender_lib_release(this.module, (Context) this.contextProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
