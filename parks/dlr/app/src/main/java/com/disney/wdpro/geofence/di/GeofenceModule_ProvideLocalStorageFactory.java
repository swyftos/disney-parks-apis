package com.disney.wdpro.geofence.di;

import android.content.Context;
import com.disney.wdpro.geofence.storage.Storage;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceModule_ProvideLocalStorageFactory implements e<Storage> {
    private final j<Context> contextProvider;
    private final j<Gson> gsonProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideLocalStorageFactory(GeofenceModule geofenceModule, j<Context> jVar, j<Gson> jVar2) {
        this.module = geofenceModule;
        this.contextProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static GeofenceModule_ProvideLocalStorageFactory create(GeofenceModule geofenceModule, j<Context> jVar, j<Gson> jVar2) {
        return new GeofenceModule_ProvideLocalStorageFactory(geofenceModule, jVar, jVar2);
    }

    public static Storage provideLocalStorage(GeofenceModule geofenceModule, Context context, Gson gson) {
        return (Storage) i.e(geofenceModule.provideLocalStorage(context, gson));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Storage m31get() {
        return provideLocalStorage(this.module, (Context) this.contextProvider.get(), (Gson) this.gsonProvider.get());
    }
}
