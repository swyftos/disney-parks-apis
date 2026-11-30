package com.disney.wdpro.geofence.service;

import com.disney.wdpro.geofence.GeofenceManager;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceIntentService_MembersInjector implements b<GeofenceIntentService> {
    private final j<GeofenceManager> geofenceManagerProvider;

    private GeofenceIntentService_MembersInjector(j<GeofenceManager> jVar) {
        this.geofenceManagerProvider = jVar;
    }

    public static b<GeofenceIntentService> create(j<GeofenceManager> jVar) {
        return new GeofenceIntentService_MembersInjector(jVar);
    }

    public static void injectGeofenceManager(GeofenceIntentService geofenceIntentService, GeofenceManager geofenceManager) {
        geofenceIntentService.geofenceManager = geofenceManager;
    }

    public void injectMembers(GeofenceIntentService geofenceIntentService) {
        injectGeofenceManager(geofenceIntentService, (GeofenceManager) this.geofenceManagerProvider.get());
    }
}
