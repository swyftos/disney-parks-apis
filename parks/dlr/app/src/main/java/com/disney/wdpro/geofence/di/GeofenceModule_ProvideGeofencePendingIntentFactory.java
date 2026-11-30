package com.disney.wdpro.geofence.di;

import android.app.PendingIntent;
import android.content.Context;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceModule_ProvideGeofencePendingIntentFactory implements e<PendingIntent> {
    private final j<Context> contextProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideGeofencePendingIntentFactory(GeofenceModule geofenceModule, j<Context> jVar) {
        this.module = geofenceModule;
        this.contextProvider = jVar;
    }

    public static GeofenceModule_ProvideGeofencePendingIntentFactory create(GeofenceModule geofenceModule, j<Context> jVar) {
        return new GeofenceModule_ProvideGeofencePendingIntentFactory(geofenceModule, jVar);
    }

    public static PendingIntent provideGeofencePendingIntent(GeofenceModule geofenceModule, Context context) {
        return (PendingIntent) i.e(geofenceModule.provideGeofencePendingIntent(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PendingIntent m27get() {
        return provideGeofencePendingIntent(this.module, (Context) this.contextProvider.get());
    }
}
