package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.RegionLevelMapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsRepositoryModule_ProvideRegionLevelMapperFactory implements e<RegionLevelMapper> {
    private final LocationRegionsRepositoryModule module;

    private LocationRegionsRepositoryModule_ProvideRegionLevelMapperFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        this.module = locationRegionsRepositoryModule;
    }

    public static LocationRegionsRepositoryModule_ProvideRegionLevelMapperFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return new LocationRegionsRepositoryModule_ProvideRegionLevelMapperFactory(locationRegionsRepositoryModule);
    }

    public static RegionLevelMapper provideRegionLevelMapper(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return (RegionLevelMapper) i.e(locationRegionsRepositoryModule.provideRegionLevelMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RegionLevelMapper m151get() {
        return provideRegionLevelMapper(this.module);
    }
}
