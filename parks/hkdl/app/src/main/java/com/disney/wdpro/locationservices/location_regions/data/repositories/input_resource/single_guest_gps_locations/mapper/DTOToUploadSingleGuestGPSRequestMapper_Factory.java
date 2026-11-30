package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DTOToUploadSingleGuestGPSRequestMapper_Factory implements e<DTOToUploadSingleGuestGPSRequestMapper> {

    private static final class InstanceHolder {
        static final DTOToUploadSingleGuestGPSRequestMapper_Factory INSTANCE = new DTOToUploadSingleGuestGPSRequestMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DTOToUploadSingleGuestGPSRequestMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DTOToUploadSingleGuestGPSRequestMapper newInstance() {
        return new DTOToUploadSingleGuestGPSRequestMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DTOToUploadSingleGuestGPSRequestMapper m358get() {
        return newInstance();
    }
}
