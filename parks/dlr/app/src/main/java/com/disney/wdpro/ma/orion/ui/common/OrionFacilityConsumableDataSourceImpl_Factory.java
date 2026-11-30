package com.disney.wdpro.ma.orion.ui.common;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFacilityConsumableDataSourceImpl_Factory implements e<OrionFacilityConsumableDataSourceImpl> {
    private final j<Gson> gsonProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private OrionFacilityConsumableDataSourceImpl_Factory(j<SharedPreferences> jVar, j<Gson> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static OrionFacilityConsumableDataSourceImpl_Factory create(j<SharedPreferences> jVar, j<Gson> jVar2) {
        return new OrionFacilityConsumableDataSourceImpl_Factory(jVar, jVar2);
    }

    public static OrionFacilityConsumableDataSourceImpl newInstance(SharedPreferences sharedPreferences, Gson gson) {
        return new OrionFacilityConsumableDataSourceImpl(sharedPreferences, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFacilityConsumableDataSourceImpl m42get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (Gson) this.gsonProvider.get());
    }
}
