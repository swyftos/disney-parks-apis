package com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.mapper.DTOToUploadGeofenceEventRequestMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class UploadGeofenceEventRepositoryImpl_Factory implements e<UploadGeofenceEventRepositoryImpl> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final j<DTOToUploadGeofenceEventRequestMapper> mapperProvider;

    private UploadGeofenceEventRepositoryImpl_Factory(j<LocationRegionsApiClient> jVar, j<DTOToUploadGeofenceEventRequestMapper> jVar2) {
        this.apiClientProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static UploadGeofenceEventRepositoryImpl_Factory create(j<LocationRegionsApiClient> jVar, j<DTOToUploadGeofenceEventRequestMapper> jVar2) {
        return new UploadGeofenceEventRepositoryImpl_Factory(jVar, jVar2);
    }

    public static UploadGeofenceEventRepositoryImpl newInstance(LocationRegionsApiClient locationRegionsApiClient, DTOToUploadGeofenceEventRequestMapper dTOToUploadGeofenceEventRequestMapper) {
        return new UploadGeofenceEventRepositoryImpl(locationRegionsApiClient, dTOToUploadGeofenceEventRequestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UploadGeofenceEventRepositoryImpl m93get() {
        return newInstance((LocationRegionsApiClient) this.apiClientProvider.get(), (DTOToUploadGeofenceEventRequestMapper) this.mapperProvider.get());
    }
}
