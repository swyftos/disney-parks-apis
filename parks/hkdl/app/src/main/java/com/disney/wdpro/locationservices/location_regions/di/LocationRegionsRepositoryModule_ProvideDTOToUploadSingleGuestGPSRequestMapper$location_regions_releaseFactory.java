package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.DTOToUploadSingleGuestGPSRequestMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideDTOToUploadSingleGuestGPSRequestMapper$location_regions_releaseFactory implements e<DTOToUploadSingleGuestGPSRequestMapper> {
    private final LocationRegionsRepositoryModule module;

    private LocationRegionsRepositoryModule_ProvideDTOToUploadSingleGuestGPSRequestMapper$location_regions_releaseFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        this.module = locationRegionsRepositoryModule;
    }

    public static LocationRegionsRepositoryModule_ProvideDTOToUploadSingleGuestGPSRequestMapper$location_regions_releaseFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return new LocationRegionsRepositoryModule_ProvideDTOToUploadSingleGuestGPSRequestMapper$location_regions_releaseFactory(locationRegionsRepositoryModule);
    }

    public static DTOToUploadSingleGuestGPSRequestMapper provideDTOToUploadSingleGuestGPSRequestMapper$location_regions_release(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return (DTOToUploadSingleGuestGPSRequestMapper) i.e(locationRegionsRepositoryModule.provideDTOToUploadSingleGuestGPSRequestMapper$location_regions_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DTOToUploadSingleGuestGPSRequestMapper m412get() {
        return provideDTOToUploadSingleGuestGPSRequestMapper$location_regions_release(this.module);
    }
}
