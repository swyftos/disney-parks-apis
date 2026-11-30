package com.disney.wdpro.locationservices.location_core.geofence;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyGeofenceToEntityMapper_Factory implements e<DisneyGeofenceToEntityMapper> {

    private static final class InstanceHolder {
        static final DisneyGeofenceToEntityMapper_Factory INSTANCE = new DisneyGeofenceToEntityMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DisneyGeofenceToEntityMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DisneyGeofenceToEntityMapper newInstance() {
        return new DisneyGeofenceToEntityMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyGeofenceToEntityMapper m83get() {
        return newInstance();
    }
}
