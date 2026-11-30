package com.disney.wdpro.recommender.core.di;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCache;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvidesRecommenderOnboardingPassthroughParamsCache$recommender_lib_releaseFactory implements tk0.e<RecommenderOnboardingPassthroughParamsCache> {
    private final RecommenderModule module;
    private final tk0.j<SharedPreferences> preferencesProvider;

    private RecommenderModule_ProvidesRecommenderOnboardingPassthroughParamsCache$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<SharedPreferences> jVar) {
        this.module = recommenderModule;
        this.preferencesProvider = jVar;
    }

    public static RecommenderModule_ProvidesRecommenderOnboardingPassthroughParamsCache$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<SharedPreferences> jVar) {
        return new RecommenderModule_ProvidesRecommenderOnboardingPassthroughParamsCache$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static RecommenderOnboardingPassthroughParamsCache providesRecommenderOnboardingPassthroughParamsCache$recommender_lib_release(RecommenderModule recommenderModule, SharedPreferences sharedPreferences) {
        return (RecommenderOnboardingPassthroughParamsCache) tk0.i.e(recommenderModule.providesRecommenderOnboardingPassthroughParamsCache$recommender_lib_release(sharedPreferences));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderOnboardingPassthroughParamsCache m106get() {
        return providesRecommenderOnboardingPassthroughParamsCache$recommender_lib_release(this.module, (SharedPreferences) this.preferencesProvider.get());
    }
}
