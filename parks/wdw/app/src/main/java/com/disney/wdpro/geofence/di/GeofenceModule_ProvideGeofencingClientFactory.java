package com.disney.wdpro.geofence.di;

import android.content.Context;
import com.google.android.gms.location.GeofencingClient;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class GeofenceModule_ProvideGeofencingClientFactory implements e<GeofencingClient> {
    private final j<Context> contextProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideGeofencingClientFactory(GeofenceModule geofenceModule, j<Context> jVar) {
        this.module = geofenceModule;
        this.contextProvider = jVar;
    }

    public static GeofenceModule_ProvideGeofencingClientFactory create(GeofenceModule geofenceModule, j<Context> jVar) {
        return new GeofenceModule_ProvideGeofencingClientFactory(geofenceModule, jVar);
    }

    public static GeofencingClient provideGeofencingClient(GeofenceModule geofenceModule, Context context) {
        return (GeofencingClient) i.e(geofenceModule.provideGeofencingClient(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofencingClient m12get() {
        return provideGeofencingClient(this.module, (Context) this.contextProvider.get());
    }
}
