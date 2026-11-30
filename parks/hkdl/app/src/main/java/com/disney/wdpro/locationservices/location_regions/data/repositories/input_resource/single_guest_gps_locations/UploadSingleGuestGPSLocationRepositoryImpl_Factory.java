package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.DTOToUploadSingleGuestGPSRequestMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UploadSingleGuestGPSLocationRepositoryImpl_Factory implements e<UploadSingleGuestGPSLocationRepositoryImpl> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final j<DTOToUploadSingleGuestGPSRequestMapper> requestMapperProvider;

    private UploadSingleGuestGPSLocationRepositoryImpl_Factory(j<LocationRegionsApiClient> jVar, j<DTOToUploadSingleGuestGPSRequestMapper> jVar2) {
        this.apiClientProvider = jVar;
        this.requestMapperProvider = jVar2;
    }

    public static UploadSingleGuestGPSLocationRepositoryImpl_Factory create(j<LocationRegionsApiClient> jVar, j<DTOToUploadSingleGuestGPSRequestMapper> jVar2) {
        return new UploadSingleGuestGPSLocationRepositoryImpl_Factory(jVar, jVar2);
    }

    public static UploadSingleGuestGPSLocationRepositoryImpl newInstance(LocationRegionsApiClient locationRegionsApiClient, DTOToUploadSingleGuestGPSRequestMapper dTOToUploadSingleGuestGPSRequestMapper) {
        return new UploadSingleGuestGPSLocationRepositoryImpl(locationRegionsApiClient, dTOToUploadSingleGuestGPSRequestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UploadSingleGuestGPSLocationRepositoryImpl m357get() {
        return newInstance((LocationRegionsApiClient) this.apiClientProvider.get(), (DTOToUploadSingleGuestGPSRequestMapper) this.requestMapperProvider.get());
    }
}
