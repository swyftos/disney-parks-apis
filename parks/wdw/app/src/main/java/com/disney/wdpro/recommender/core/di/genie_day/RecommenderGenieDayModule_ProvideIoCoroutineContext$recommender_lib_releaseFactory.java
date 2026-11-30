package com.disney.wdpro.recommender.core.di.genie_day;

import jm0.e;
import jm0.i;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGenieDayModule_ProvideIoCoroutineContext$recommender_lib_releaseFactory implements e<CoroutineContext> {
    private final RecommenderGenieDayModule module;

    private RecommenderGenieDayModule_ProvideIoCoroutineContext$recommender_lib_releaseFactory(RecommenderGenieDayModule recommenderGenieDayModule) {
        this.module = recommenderGenieDayModule;
    }

    public static RecommenderGenieDayModule_ProvideIoCoroutineContext$recommender_lib_releaseFactory create(RecommenderGenieDayModule recommenderGenieDayModule) {
        return new RecommenderGenieDayModule_ProvideIoCoroutineContext$recommender_lib_releaseFactory(recommenderGenieDayModule);
    }

    public static CoroutineContext provideIoCoroutineContext$recommender_lib_release(RecommenderGenieDayModule recommenderGenieDayModule) {
        return (CoroutineContext) i.e(recommenderGenieDayModule.provideIoCoroutineContext$recommender_lib_release());
    }

    public CoroutineContext get() {
        return provideIoCoroutineContext$recommender_lib_release(this.module);
    }
}
