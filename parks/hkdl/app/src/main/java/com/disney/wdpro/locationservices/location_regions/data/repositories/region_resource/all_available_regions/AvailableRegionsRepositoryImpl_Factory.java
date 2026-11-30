package com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions;

import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.AvailableRegionsDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.RegionLevelMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class AvailableRegionsRepositoryImpl_Factory implements e<AvailableRegionsRepositoryImpl> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final j<AvailableRegionsDTOMapper> availableRegionsDTOMapperProvider;
    private final j<RegionLevelMapper> regionLevelMapperProvider;

    private AvailableRegionsRepositoryImpl_Factory(j<LocationRegionsApiClient> jVar, j<AvailableRegionsDTOMapper> jVar2, j<RegionLevelMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.availableRegionsDTOMapperProvider = jVar2;
        this.regionLevelMapperProvider = jVar3;
    }

    public static AvailableRegionsRepositoryImpl_Factory create(j<LocationRegionsApiClient> jVar, j<AvailableRegionsDTOMapper> jVar2, j<RegionLevelMapper> jVar3) {
        return new AvailableRegionsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static AvailableRegionsRepositoryImpl newInstance(LocationRegionsApiClient locationRegionsApiClient, AvailableRegionsDTOMapper availableRegionsDTOMapper, RegionLevelMapper regionLevelMapper) {
        return new AvailableRegionsRepositoryImpl(locationRegionsApiClient, availableRegionsDTOMapper, regionLevelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsRepositoryImpl m360get() {
        return newInstance((LocationRegionsApiClient) this.apiClientProvider.get(), (AvailableRegionsDTOMapper) this.availableRegionsDTOMapperProvider.get(), (RegionLevelMapper) this.regionLevelMapperProvider.get());
    }
}
