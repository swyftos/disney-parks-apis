package com.disney.wdpro.recommender.core;

import android.content.SharedPreferences;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderOnboardingPassthroughParamsCacheImpl_Factory implements e<RecommenderOnboardingPassthroughParamsCacheImpl> {
    private final j<SharedPreferences> preferencesProvider;

    private RecommenderOnboardingPassthroughParamsCacheImpl_Factory(j<SharedPreferences> jVar) {
        this.preferencesProvider = jVar;
    }

    public static RecommenderOnboardingPassthroughParamsCacheImpl_Factory create(j<SharedPreferences> jVar) {
        return new RecommenderOnboardingPassthroughParamsCacheImpl_Factory(jVar);
    }

    public static RecommenderOnboardingPassthroughParamsCacheImpl newInstance(SharedPreferences sharedPreferences) {
        return new RecommenderOnboardingPassthroughParamsCacheImpl(sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderOnboardingPassthroughParamsCacheImpl m41get() {
        return newInstance((SharedPreferences) this.preferencesProvider.get());
    }
}
