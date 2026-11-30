package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.UploadGeofenceEventRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.UploadGeofenceEventRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideUploadGeofenceRepositoryFactory implements e<UploadGeofenceEventRepository> {
    private final LocationRegionsRepositoryModule module;
    private final j<UploadGeofenceEventRepositoryImpl> repoImplProvider;

    private LocationRegionsRepositoryModule_ProvideUploadGeofenceRepositoryFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<UploadGeofenceEventRepositoryImpl> jVar) {
        this.module = locationRegionsRepositoryModule;
        this.repoImplProvider = jVar;
    }

    public static LocationRegionsRepositoryModule_ProvideUploadGeofenceRepositoryFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<UploadGeofenceEventRepositoryImpl> jVar) {
        return new LocationRegionsRepositoryModule_ProvideUploadGeofenceRepositoryFactory(locationRegionsRepositoryModule, jVar);
    }

    public static UploadGeofenceEventRepository provideUploadGeofenceRepository(LocationRegionsRepositoryModule locationRegionsRepositoryModule, UploadGeofenceEventRepositoryImpl uploadGeofenceEventRepositoryImpl) {
        return (UploadGeofenceEventRepository) i.e(locationRegionsRepositoryModule.provideUploadGeofenceRepository(uploadGeofenceEventRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UploadGeofenceEventRepository m416get() {
        return provideUploadGeofenceRepository(this.module, (UploadGeofenceEventRepositoryImpl) this.repoImplProvider.get());
    }
}
