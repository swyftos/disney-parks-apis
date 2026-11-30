package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARDataCacheManagerImpl_Factory implements e<ARDataCacheManagerImpl> {
    private final j<Gson> gsonProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private ARDataCacheManagerImpl_Factory(j<Gson> jVar, j<SharedPreferences> jVar2) {
        this.gsonProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static ARDataCacheManagerImpl_Factory create(j<Gson> jVar, j<SharedPreferences> jVar2) {
        return new ARDataCacheManagerImpl_Factory(jVar, jVar2);
    }

    public static ARDataCacheManagerImpl newInstance(Gson gson, SharedPreferences sharedPreferences) {
        return new ARDataCacheManagerImpl(gson, sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARDataCacheManagerImpl m9get() {
        return newInstance((Gson) this.gsonProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
