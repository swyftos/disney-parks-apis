package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.RemoteConfigRepository;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.RemoteConfigDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.SourceMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideRemoteConfigRepositoryFactory implements e<RemoteConfigRepository> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final j<RemoteConfigDataMapper> mapperProvider;
    private final LocationRegionsRepositoryModule module;
    private final j<RemoteConfigDTOMapper> remoteConfigDTOMapperProvider;
    private final j<RemoteConfigSharedPrefs> sharedPrefsProvider;
    private final j<SourceMapper> sourceMapperProvider;

    private LocationRegionsRepositoryModule_ProvideRemoteConfigRepositoryFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<LocationRegionsApiClient> jVar, j<RemoteConfigDTOMapper> jVar2, j<RemoteConfigSharedPrefs> jVar3, j<RemoteConfigDataMapper> jVar4, j<SourceMapper> jVar5) {
        this.module = locationRegionsRepositoryModule;
        this.apiClientProvider = jVar;
        this.remoteConfigDTOMapperProvider = jVar2;
        this.sharedPrefsProvider = jVar3;
        this.mapperProvider = jVar4;
        this.sourceMapperProvider = jVar5;
    }

    public static LocationRegionsRepositoryModule_ProvideRemoteConfigRepositoryFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule, j<LocationRegionsApiClient> jVar, j<RemoteConfigDTOMapper> jVar2, j<RemoteConfigSharedPrefs> jVar3, j<RemoteConfigDataMapper> jVar4, j<SourceMapper> jVar5) {
        return new LocationRegionsRepositoryModule_ProvideRemoteConfigRepositoryFactory(locationRegionsRepositoryModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RemoteConfigRepository provideRemoteConfigRepository(LocationRegionsRepositoryModule locationRegionsRepositoryModule, LocationRegionsApiClient locationRegionsApiClient, RemoteConfigDTOMapper remoteConfigDTOMapper, RemoteConfigSharedPrefs remoteConfigSharedPrefs, RemoteConfigDataMapper remoteConfigDataMapper, SourceMapper sourceMapper) {
        return (RemoteConfigRepository) i.e(locationRegionsRepositoryModule.provideRemoteConfigRepository(locationRegionsApiClient, remoteConfigDTOMapper, remoteConfigSharedPrefs, remoteConfigDataMapper, sourceMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigRepository m415get() {
        return provideRemoteConfigRepository(this.module, (LocationRegionsApiClient) this.apiClientProvider.get(), (RemoteConfigDTOMapper) this.remoteConfigDTOMapperProvider.get(), (RemoteConfigSharedPrefs) this.sharedPrefsProvider.get(), (RemoteConfigDataMapper) this.mapperProvider.get(), (SourceMapper) this.sourceMapperProvider.get());
    }
}
