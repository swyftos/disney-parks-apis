package com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class AvailableRegionsDTOMapper_Factory implements e<AvailableRegionsDTOMapper> {

    private static final class InstanceHolder {
        static final AvailableRegionsDTOMapper_Factory INSTANCE = new AvailableRegionsDTOMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static AvailableRegionsDTOMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AvailableRegionsDTOMapper newInstance() {
        return new AvailableRegionsDTOMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsDTOMapper m361get() {
        return newInstance();
    }
}
