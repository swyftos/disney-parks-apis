package com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.UploadSingleGuestGPSLocationsRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UploadSingleGuestGPSLocationsUseCase_Factory implements e<UploadSingleGuestGPSLocationsUseCase> {
    private final j<UploadSingleGuestGPSLocationsRepository> repoProvider;

    private UploadSingleGuestGPSLocationsUseCase_Factory(j<UploadSingleGuestGPSLocationsRepository> jVar) {
        this.repoProvider = jVar;
    }

    public static UploadSingleGuestGPSLocationsUseCase_Factory create(j<UploadSingleGuestGPSLocationsRepository> jVar) {
        return new UploadSingleGuestGPSLocationsUseCase_Factory(jVar);
    }

    public static UploadSingleGuestGPSLocationsUseCase newInstance(UploadSingleGuestGPSLocationsRepository uploadSingleGuestGPSLocationsRepository) {
        return new UploadSingleGuestGPSLocationsUseCase(uploadSingleGuestGPSLocationsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UploadSingleGuestGPSLocationsUseCase m441get() {
        return newInstance((UploadSingleGuestGPSLocationsRepository) this.repoProvider.get());
    }
}
