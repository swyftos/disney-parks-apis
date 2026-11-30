package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderSharedPreferencesLLBundleBannerInteractionRepository_Factory implements e<RecommenderSharedPreferencesLLBundleBannerInteractionRepository> {
    private final j<Gson> gsonProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private RecommenderSharedPreferencesLLBundleBannerInteractionRepository_Factory(j<SharedPreferences> jVar, j<Gson> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static RecommenderSharedPreferencesLLBundleBannerInteractionRepository_Factory create(j<SharedPreferences> jVar, j<Gson> jVar2) {
        return new RecommenderSharedPreferencesLLBundleBannerInteractionRepository_Factory(jVar, jVar2);
    }

    public static RecommenderSharedPreferencesLLBundleBannerInteractionRepository newInstance(SharedPreferences sharedPreferences, Gson gson) {
        return new RecommenderSharedPreferencesLLBundleBannerInteractionRepository(sharedPreferences, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderSharedPreferencesLLBundleBannerInteractionRepository m296get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (Gson) this.gsonProvider.get());
    }
}
