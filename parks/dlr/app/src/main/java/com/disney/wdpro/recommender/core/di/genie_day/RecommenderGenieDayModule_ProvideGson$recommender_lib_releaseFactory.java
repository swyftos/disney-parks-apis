package com.disney.wdpro.recommender.core.di.genie_day;

import com.google.gson.Gson;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayModule_ProvideGson$recommender_lib_releaseFactory implements e<Gson> {
    private final RecommenderGenieDayModule module;

    private RecommenderGenieDayModule_ProvideGson$recommender_lib_releaseFactory(RecommenderGenieDayModule recommenderGenieDayModule) {
        this.module = recommenderGenieDayModule;
    }

    public static RecommenderGenieDayModule_ProvideGson$recommender_lib_releaseFactory create(RecommenderGenieDayModule recommenderGenieDayModule) {
        return new RecommenderGenieDayModule_ProvideGson$recommender_lib_releaseFactory(recommenderGenieDayModule);
    }

    public static Gson provideGson$recommender_lib_release(RecommenderGenieDayModule recommenderGenieDayModule) {
        return (Gson) i.e(recommenderGenieDayModule.provideGson$recommender_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m116get() {
        return provideGson$recommender_lib_release(this.module);
    }
}
