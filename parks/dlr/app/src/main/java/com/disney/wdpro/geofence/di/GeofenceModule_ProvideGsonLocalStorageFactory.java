package com.disney.wdpro.geofence.di;

import com.google.gson.Gson;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceModule_ProvideGsonLocalStorageFactory implements e<Gson> {
    private final GeofenceModule module;

    private GeofenceModule_ProvideGsonLocalStorageFactory(GeofenceModule geofenceModule) {
        this.module = geofenceModule;
    }

    public static GeofenceModule_ProvideGsonLocalStorageFactory create(GeofenceModule geofenceModule) {
        return new GeofenceModule_ProvideGsonLocalStorageFactory(geofenceModule);
    }

    public static Gson provideGsonLocalStorage(GeofenceModule geofenceModule) {
        return (Gson) i.e(geofenceModule.provideGsonLocalStorage());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m30get() {
        return provideGsonLocalStorage(this.module);
    }
}
