package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.DTOToUploadSingleGuestGPSRequestMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideUploadSingleGuestGPSLocationRepository$location_regions_releaseFactory implements e<UploadSingleGuestGPSLocationsRepository> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final LocationRegionsRepositoryModule module;
    private final j<DTOToUploadSingleGuestGPSRequestMapper> requestMapperProvider;

    private LocationRegionsRepositoryModule_ProvideUploadSingleGuestGPSLocationRepository$location_regions_releaseFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<LocationRegionsApiClient> jVar, j<DTOToUploadSingleGuestGPSRequestMapper> jVar2) {
        this.module = locationRegionsRepositoryModule;
        this.apiClientProvider = jVar;
        this.requestMapperProvider = jVar2;
    }

    public static LocationRegionsRepositoryModule_ProvideUploadSingleGuestGPSLocationRepository$location_regions_releaseFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<LocationRegionsApiClient> jVar, j<DTOToUploadSingleGuestGPSRequestMapper> jVar2) {
        return new LocationRegionsRepositoryModule_ProvideUploadSingleGuestGPSLocationRepository$location_regions_releaseFactory(locationRegionsRepositoryModule, jVar, jVar2);
    }

    public static UploadSingleGuestGPSLocationsRepository provideUploadSingleGuestGPSLocationRepository$location_regions_release(LocationRegionsRepositoryModule locationRegionsRepositoryModule, LocationRegionsApiClient locationRegionsApiClient, DTOToUploadSingleGuestGPSRequestMapper dTOToUploadSingleGuestGPSRequestMapper) {
        return (UploadSingleGuestGPSLocationsRepository) i.e(locationRegionsRepositoryModule.provideUploadSingleGuestGPSLocationRepository$location_regions_release(locationRegionsApiClient, dTOToUploadSingleGuestGPSRequestMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UploadSingleGuestGPSLocationsRepository m417get() {
        return provideUploadSingleGuestGPSLocationRepository$location_regions_release(this.module, (LocationRegionsApiClient) this.apiClientProvider.get(), (DTOToUploadSingleGuestGPSRequestMapper) this.requestMapperProvider.get());
    }
}
