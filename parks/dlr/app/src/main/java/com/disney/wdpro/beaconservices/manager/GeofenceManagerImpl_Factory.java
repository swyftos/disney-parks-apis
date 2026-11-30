package com.disney.wdpro.beaconservices.manager;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
    public GeofenceManagerImpl m263get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
