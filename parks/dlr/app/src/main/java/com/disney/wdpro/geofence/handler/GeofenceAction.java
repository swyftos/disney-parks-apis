package com.disney.wdpro.geofence.handler;

import com.disney.wdpro.geofence.model.GeofenceWrapper;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class GeofenceAction {
    private final GeofenceWrapper geofence;
    private final int transition;

    public GeofenceAction(int i, GeofenceWrapper geofenceWrapper) {
        this.transition = i;
        this.geofence = geofenceWrapper;
    }

    public GeofenceWrapper getGeofence() {
        return this.geofence;
    }

    public int getTransition() {
        return this.transition;
    }
}
