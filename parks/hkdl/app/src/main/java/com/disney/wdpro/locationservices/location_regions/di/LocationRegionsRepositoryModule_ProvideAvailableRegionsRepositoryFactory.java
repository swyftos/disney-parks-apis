package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.AvailableRegionsDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.mapper.RegionLevelMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideAvailableRegionsRepositoryFactory implements e<AvailableRegionsRepository> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final j<AvailableRegionsDTOMapper> availableRegionsDTOMapperProvider;
    private final LocationRegionsRepositoryModule module;
    private final j<RegionLevelMapper> regionLevelMapperProvider;

    private LocationRegionsRepositoryModule_ProvideAvailableRegionsRepositoryFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<LocationRegionsApiClient> jVar, j<AvailableRegionsDTOMapper> jVar2, j<RegionLevelMapper> jVar3) {
        this.module = locationRegionsRepositoryModule;
        this.apiClientProvider = jVar;
        this.availableRegionsDTOMapperProvider = jVar2;
        this.regionLevelMapperProvider = jVar3;
    }

    public static LocationRegionsRepositoryModule_ProvideAvailableRegionsRepositoryFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<LocationRegionsApiClient> jVar, j<AvailableRegionsDTOMapper> jVar2, j<RegionLevelMapper> jVar3) {
        return new LocationRegionsRepositoryModule_ProvideAvailableRegionsRepositoryFactory(locationRegionsRepositoryModule, jVar, jVar2, jVar3);
    }

    public static AvailableRegionsRepository provideAvailableRegionsRepository(LocationRegionsRepositoryModule locationRegionsRepositoryModule, LocationRegionsApiClient locationRegionsApiClient, AvailableRegionsDTOMapper availableRegionsDTOMapper, RegionLevelMapper regionLevelMapper) {
        return (AvailableRegionsRepository) i.e(locationRegionsRepositoryModule.provideAvailableRegionsRepository(locationRegionsApiClient, availableRegionsDTOMapper, regionLevelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsRepository m411get() {
        return provideAvailableRegionsRepository(this.module, (LocationRegionsApiClient) this.apiClientProvider.get(), (AvailableRegionsDTOMapper) this.availableRegionsDTOMapperProvider.get(), (RegionLevelMapper) this.regionLevelMapperProvider.get());
    }
}
