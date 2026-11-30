package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsRequestParams;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsDomainModule_ProvideGetAvailableRegionsUseCaseFactory implements e<BaseIOUseCase<AvailableRegionsRequestParams, AvailableRegionsDTO>> {
    private final LocationRegionsDomainModule module;
    private final j<AvailableRegionsRepository> repoProvider;

    private LocationRegionsDomainModule_ProvideGetAvailableRegionsUseCaseFactory(LocationRegionsDomainModule locationRegionsDomainModule, j<AvailableRegionsRepository> jVar) {
        this.module = locationRegionsDomainModule;
        this.repoProvider = jVar;
    }

    public static LocationRegionsDomainModule_ProvideGetAvailableRegionsUseCaseFactory create(LocationRegionsDomainModule locationRegionsDomainModule, j<AvailableRegionsRepository> jVar) {
        return new LocationRegionsDomainModule_ProvideGetAvailableRegionsUseCaseFactory(locationRegionsDomainModule, jVar);
    }

    public static BaseIOUseCase<AvailableRegionsRequestParams, AvailableRegionsDTO> provideGetAvailableRegionsUseCase(LocationRegionsDomainModule locationRegionsDomainModule, AvailableRegionsRepository availableRegionsRepository) {
        return (BaseIOUseCase) i.e(locationRegionsDomainModule.provideGetAvailableRegionsUseCase(availableRegionsRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseIOUseCase<AvailableRegionsRequestParams, AvailableRegionsDTO> m129get() {
        return provideGetAvailableRegionsUseCase(this.module, (AvailableRegionsRepository) this.repoProvider.get());
    }
}
