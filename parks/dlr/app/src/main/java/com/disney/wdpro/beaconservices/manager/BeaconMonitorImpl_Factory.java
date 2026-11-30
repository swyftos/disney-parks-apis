package com.disney.wdpro.beaconservices.manager;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class BeaconMonitorImpl_Factory implements e<BeaconMonitorImpl> {
    private final j<BeaconConfig> beaconConfigProvider;
    private final j<Context> contextProvider;
    private final j<GeofenceManager> geofenceManagerProvider;

    private BeaconMonitorImpl_Factory(j<Context> jVar, j<BeaconConfig> jVar2, j<GeofenceManager> jVar3) {
        this.contextProvider = jVar;
        this.beaconConfigProvider = jVar2;
        this.geofenceManagerProvider = jVar3;
    }

    public static BeaconMonitorImpl_Factory create(j<Context> jVar, j<BeaconConfig> jVar2, j<GeofenceManager> jVar3) {
        return new BeaconMonitorImpl_Factory(jVar, jVar2, jVar3);
    }

    public static BeaconMonitorImpl newInstance(Context context, BeaconConfig beaconConfig, GeofenceManager geofenceManager) {
        return new BeaconMonitorImpl(context, beaconConfig, geofenceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BeaconMonitorImpl m262get() {
        return newInstance((Context) this.contextProvider.get(), (BeaconConfig) this.beaconConfigProvider.get(), (GeofenceManager) this.geofenceManagerProvider.get());
    }
}
