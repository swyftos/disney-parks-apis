package com.disney.wdpro.recommender.core.di;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvidesEncryptedSharedPreferences$recommender_lib_releaseFactory implements tk0.e<SharedPreferences> {
    private final RecommenderModule module;
    private final tk0.j<SharedPreferences> preferencesProvider;

    private RecommenderModule_ProvidesEncryptedSharedPreferences$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<SharedPreferences> jVar) {
        this.module = recommenderModule;
        this.preferencesProvider = jVar;
    }

    public static RecommenderModule_ProvidesEncryptedSharedPreferences$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<SharedPreferences> jVar) {
        return new RecommenderModule_ProvidesEncryptedSharedPreferences$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static SharedPreferences providesEncryptedSharedPreferences$recommender_lib_release(RecommenderModule recommenderModule, SharedPreferences sharedPreferences) {
        return (SharedPreferences) tk0.i.e(recommenderModule.providesEncryptedSharedPreferences$recommender_lib_release(sharedPreferences));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m100get() {
        return providesEncryptedSharedPreferences$recommender_lib_release(this.module, (SharedPreferences) this.preferencesProvider.get());
    }
}
