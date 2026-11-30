package com.disney.wdpro.geofence.handler;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class CascadeGeofenceHandler_Factory implements e<CascadeGeofenceHandler> {
    private final j<Context> contextProvider;

    private CascadeGeofenceHandler_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static CascadeGeofenceHandler_Factory create(j<Context> jVar) {
        return new CascadeGeofenceHandler_Factory(jVar);
    }

    public static CascadeGeofenceHandler newInstance(Context context) {
        return new CascadeGeofenceHandler(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CascadeGeofenceHandler m35get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
