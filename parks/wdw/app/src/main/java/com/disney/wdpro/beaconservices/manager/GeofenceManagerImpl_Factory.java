package com.disney.wdpro.beaconservices.manager;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class GeofenceManagerImpl_Factory implements e<GeofenceManagerImpl> {
    private final j<Context> contextProvider;

    private GeofenceManagerImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static GeofenceManagerImpl_Factory create(j<Context> jVar) {
        return new GeofenceManagerImpl_Factory(jVar);
    }

    public static GeofenceManagerImpl newInstance(Context context) {
        return new GeofenceManagerImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceManagerImpl m33get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
