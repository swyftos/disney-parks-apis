package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.AvailableRegionsDTOMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideAvailableRegionsDTOMapperFactory implements e<AvailableRegionsDTOMapper> {
    private final LocationRegionsRepositoryModule module;

    private LocationRegionsRepositoryModule_ProvideAvailableRegionsDTOMapperFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        this.module = locationRegionsRepositoryModule;
    }

    public static LocationRegionsRepositoryModule_ProvideAvailableRegionsDTOMapperFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return new LocationRegionsRepositoryModule_ProvideAvailableRegionsDTOMapperFactory(locationRegionsRepositoryModule);
    }

    public static AvailableRegionsDTOMapper provideAvailableRegionsDTOMapper(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return (AvailableRegionsDTOMapper) i.e(locationRegionsRepositoryModule.provideAvailableRegionsDTOMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsDTOMapper m410get() {
        return provideAvailableRegionsDTOMapper(this.module);
    }
}
