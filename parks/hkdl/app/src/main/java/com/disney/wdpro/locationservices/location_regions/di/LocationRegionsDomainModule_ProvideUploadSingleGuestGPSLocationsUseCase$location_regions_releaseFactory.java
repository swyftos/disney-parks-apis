package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationsRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.model.UploadSingleGuestGPSLocationsRequestParams;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseServiceResponse;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsDomainModule_ProvideUploadSingleGuestGPSLocationsUseCase$location_regions_releaseFactory implements e<BaseIOUseCase<UploadSingleGuestGPSLocationsRequestParams, BaseServiceResponse>> {
    private final LocationRegionsDomainModule module;
    private final j<UploadSingleGuestGPSLocationsRepository> repoProvider;

    private LocationRegionsDomainModule_ProvideUploadSingleGuestGPSLocationsUseCase$location_regions_releaseFactory(LocationRegionsDomainModule locationRegionsDomainModule, j<UploadSingleGuestGPSLocationsRepository> jVar) {
        this.module = locationRegionsDomainModule;
        this.repoProvider = jVar;
    }

    public static LocationRegionsDomainModule_ProvideUploadSingleGuestGPSLocationsUseCase$location_regions_releaseFactory create(LocationRegionsDomainModule locationRegionsDomainModule, j<UploadSingleGuestGPSLocationsRepository> jVar) {
        return new LocationRegionsDomainModule_ProvideUploadSingleGuestGPSLocationsUseCase$location_regions_releaseFactory(locationRegionsDomainModule, jVar);
    }

    public static BaseIOUseCase<UploadSingleGuestGPSLocationsRequestParams, BaseServiceResponse> provideUploadSingleGuestGPSLocationsUseCase$location_regions_release(LocationRegionsDomainModule locationRegionsDomainModule, UploadSingleGuestGPSLocationsRepository uploadSingleGuestGPSLocationsRepository) {
        return (BaseIOUseCase) i.e(locationRegionsDomainModule.provideUploadSingleGuestGPSLocationsUseCase$location_regions_release(uploadSingleGuestGPSLocationsRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseIOUseCase<UploadSingleGuestGPSLocationsRequestParams, BaseServiceResponse> m393get() {
        return provideUploadSingleGuestGPSLocationsUseCase$location_regions_release(this.module, (UploadSingleGuestGPSLocationsRepository) this.repoProvider.get());
    }
}
