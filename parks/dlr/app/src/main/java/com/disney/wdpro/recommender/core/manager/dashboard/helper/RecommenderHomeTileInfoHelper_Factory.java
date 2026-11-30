package com.disney.wdpro.recommender.core.manager.dashboard.helper;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderHomeTileInfoHelper_Factory implements e<RecommenderHomeTileInfoHelper> {
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;

    private RecommenderHomeTileInfoHelper_Factory(j<SharedPreferences> jVar, j<x> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static RecommenderHomeTileInfoHelper_Factory create(j<SharedPreferences> jVar, j<x> jVar2) {
        return new RecommenderHomeTileInfoHelper_Factory(jVar, jVar2);
    }

    public static RecommenderHomeTileInfoHelper newInstance(SharedPreferences sharedPreferences, x xVar) {
        return new RecommenderHomeTileInfoHelper(sharedPreferences, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHomeTileInfoHelper m141get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (x) this.timeProvider.get());
    }
}
