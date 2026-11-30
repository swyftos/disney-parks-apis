package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory implements jm0.e<MAHeaderProvider> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory(RecommenderModule recommenderModule, jm0.j<AuthenticationManager> jVar) {
        this.module = recommenderModule;
        this.authenticationManagerProvider = jVar;
    }

    public static RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, jm0.j<AuthenticationManager> jVar) {
        return new RecommenderModule_ProvideMAHeaderProvider$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static MAHeaderProvider provideMAHeaderProvider$recommender_lib_release(RecommenderModule recommenderModule, AuthenticationManager authenticationManager) {
        return (MAHeaderProvider) jm0.i.e(recommenderModule.provideMAHeaderProvider$recommender_lib_release(authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m85get() {
        return provideMAHeaderProvider$recommender_lib_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
