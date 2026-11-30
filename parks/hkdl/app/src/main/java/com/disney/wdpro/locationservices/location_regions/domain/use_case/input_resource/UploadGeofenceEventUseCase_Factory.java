package com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.UploadGeofenceEventRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UploadGeofenceEventUseCase_Factory implements e<UploadGeofenceEventUseCase> {
    private final j<UploadGeofenceEventRepository> repoProvider;

    private UploadGeofenceEventUseCase_Factory(j<UploadGeofenceEventRepository> jVar) {
        this.repoProvider = jVar;
    }

    public static UploadGeofenceEventUseCase_Factory create(j<UploadGeofenceEventRepository> jVar) {
        return new UploadGeofenceEventUseCase_Factory(jVar);
    }

    public static UploadGeofenceEventUseCase newInstance(UploadGeofenceEventRepository uploadGeofenceEventRepository) {
        return new UploadGeofenceEventUseCase(uploadGeofenceEventRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UploadGeofenceEventUseCase m440get() {
        return newInstance((UploadGeofenceEventRepository) this.repoProvider.get());
    }
}
