package com.disney.wdpro.recommender.domain.genie_day.cache;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderSharedPreferencesBuildItineraryCache_Factory implements e<RecommenderSharedPreferencesBuildItineraryCache> {
    private final j<Gson> gsonProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private RecommenderSharedPreferencesBuildItineraryCache_Factory(j<SharedPreferences> jVar, j<Gson> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static RecommenderSharedPreferencesBuildItineraryCache_Factory create(j<SharedPreferences> jVar, j<Gson> jVar2) {
        return new RecommenderSharedPreferencesBuildItineraryCache_Factory(jVar, jVar2);
    }

    public static RecommenderSharedPreferencesBuildItineraryCache newInstance(SharedPreferences sharedPreferences, Gson gson) {
        return new RecommenderSharedPreferencesBuildItineraryCache(sharedPreferences, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderSharedPreferencesBuildItineraryCache m265get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (Gson) this.gsonProvider.get());
    }
}
