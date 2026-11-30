package com.disney.wdpro.geofence.di;

import android.app.PendingIntent;
import android.content.Context;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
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
    public PendingIntent m11get() {
        return provideGeofencePendingIntent(this.module, (Context) this.contextProvider.get());
    }
}
