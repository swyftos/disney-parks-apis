package com.disney.wdpro.recommender.domain.recommended_activities;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderSharedPreferencesRAInteractionRepository_Factory implements e<RecommenderSharedPreferencesRAInteractionRepository> {
    private final j<Gson> gsonProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private RecommenderSharedPreferencesRAInteractionRepository_Factory(j<SharedPreferences> jVar, j<Gson> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static RecommenderSharedPreferencesRAInteractionRepository_Factory create(j<SharedPreferences> jVar, j<Gson> jVar2) {
        return new RecommenderSharedPreferencesRAInteractionRepository_Factory(jVar, jVar2);
    }

    public static RecommenderSharedPreferencesRAInteractionRepository newInstance(SharedPreferences sharedPreferences, Gson gson) {
        return new RecommenderSharedPreferencesRAInteractionRepository(sharedPreferences, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderSharedPreferencesRAInteractionRepository m311get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (Gson) this.gsonProvider.get());
    }
}
