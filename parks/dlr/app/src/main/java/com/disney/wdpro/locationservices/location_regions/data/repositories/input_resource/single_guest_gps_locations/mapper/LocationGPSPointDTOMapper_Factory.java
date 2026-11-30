package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationGPSPointDTOMapper_Factory implements e<LocationGPSPointDTOMapper> {

    private static final class InstanceHolder {
        static final LocationGPSPointDTOMapper_Factory INSTANCE = new LocationGPSPointDTOMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static LocationGPSPointDTOMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocationGPSPointDTOMapper newInstance() {
        return new LocationGPSPointDTOMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationGPSPointDTOMapper m97get() {
        return newInstance();
    }
}
