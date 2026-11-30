package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DTOToUploadGeofenceEventRequestMapper_Factory implements e<DTOToUploadGeofenceEventRequestMapper> {

    private static final class InstanceHolder {
        static final DTOToUploadGeofenceEventRequestMapper_Factory INSTANCE = new DTOToUploadGeofenceEventRequestMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DTOToUploadGeofenceEventRequestMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DTOToUploadGeofenceEventRequestMapper newInstance() {
        return new DTOToUploadGeofenceEventRequestMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DTOToUploadGeofenceEventRequestMapper m356get() {
        return newInstance();
    }
}
