package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsDomainModule_ProvideGetRemoteConfigUseCaseFactory implements e<BaseIOUseCase<RemoteConfigRequestParams, ClientConfigDTO>> {
    private final LocationRegionsDomainModule module;
    private final j<RemoteConfigRepository> repoProvider;

    private LocationRegionsDomainModule_ProvideGetRemoteConfigUseCaseFactory(LocationRegionsDomainModule locationRegionsDomainModule, j<RemoteConfigRepository> jVar) {
        this.module = locationRegionsDomainModule;
        this.repoProvider = jVar;
    }

    public static LocationRegionsDomainModule_ProvideGetRemoteConfigUseCaseFactory create(LocationRegionsDomainModule locationRegionsDomainModule, j<RemoteConfigRepository> jVar) {
        return new LocationRegionsDomainModule_ProvideGetRemoteConfigUseCaseFactory(locationRegionsDomainModule, jVar);
    }

    public static BaseIOUseCase<RemoteConfigRequestParams, ClientConfigDTO> provideGetRemoteConfigUseCase(LocationRegionsDomainModule locationRegionsDomainModule, RemoteConfigRepository remoteConfigRepository) {
        return (BaseIOUseCase) i.e(locationRegionsDomainModule.provideGetRemoteConfigUseCase(remoteConfigRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseIOUseCase<RemoteConfigRequestParams, ClientConfigDTO> m130get() {
        return provideGetRemoteConfigUseCase(this.module, (RemoteConfigRepository) this.repoProvider.get());
    }
}
