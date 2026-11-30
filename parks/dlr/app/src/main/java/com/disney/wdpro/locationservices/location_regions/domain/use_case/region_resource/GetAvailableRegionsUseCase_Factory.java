package com.disney.wdpro.locationservices.location_regions.domain.use_case.region_resource;

import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.AvailableRegionsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class GetAvailableRegionsUseCase_Factory implements e<GetAvailableRegionsUseCase> {
    private final j<AvailableRegionsRepository> repoProvider;

    private GetAvailableRegionsUseCase_Factory(j<AvailableRegionsRepository> jVar) {
        this.repoProvider = jVar;
    }

    public static GetAvailableRegionsUseCase_Factory create(j<AvailableRegionsRepository> jVar) {
        return new GetAvailableRegionsUseCase_Factory(jVar);
    }

    public static GetAvailableRegionsUseCase newInstance(AvailableRegionsRepository availableRegionsRepository) {
        return new GetAvailableRegionsUseCase(availableRegionsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetAvailableRegionsUseCase m180get() {
        return newInstance((AvailableRegionsRepository) this.repoProvider.get());
    }
}
