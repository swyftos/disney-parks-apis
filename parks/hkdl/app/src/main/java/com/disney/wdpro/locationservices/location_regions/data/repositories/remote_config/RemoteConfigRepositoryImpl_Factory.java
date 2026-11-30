package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config;

import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.RemoteConfigDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.SourceMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteConfigRepositoryImpl_Factory implements e<RemoteConfigRepositoryImpl> {
    private final j<LocationRegionsApiClient> apiClientProvider;
    private final j<RemoteConfigDTOMapper> clientConfigDTOMapperProvider;
    private final j<RemoteConfigDataMapper> mapperProvider;
    private final j<RemoteConfigSharedPrefs> sharedPrefsProvider;
    private final j<SourceMapper> sourceMapperProvider;

    private RemoteConfigRepositoryImpl_Factory(j<LocationRegionsApiClient> jVar, j<RemoteConfigDTOMapper> jVar2, j<RemoteConfigSharedPrefs> jVar3, j<RemoteConfigDataMapper> jVar4, j<SourceMapper> jVar5) {
        this.apiClientProvider = jVar;
        this.clientConfigDTOMapperProvider = jVar2;
        this.sharedPrefsProvider = jVar3;
        this.mapperProvider = jVar4;
        this.sourceMapperProvider = jVar5;
    }

    public static RemoteConfigRepositoryImpl_Factory create(j<LocationRegionsApiClient> jVar, j<RemoteConfigDTOMapper> jVar2, j<RemoteConfigSharedPrefs> jVar3, j<RemoteConfigDataMapper> jVar4, j<SourceMapper> jVar5) {
        return new RemoteConfigRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RemoteConfigRepositoryImpl newInstance(LocationRegionsApiClient locationRegionsApiClient, RemoteConfigDTOMapper remoteConfigDTOMapper, RemoteConfigSharedPrefs remoteConfigSharedPrefs, RemoteConfigDataMapper remoteConfigDataMapper, SourceMapper sourceMapper) {
        return new RemoteConfigRepositoryImpl(locationRegionsApiClient, remoteConfigDTOMapper, remoteConfigSharedPrefs, remoteConfigDataMapper, sourceMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigRepositoryImpl m362get() {
        return newInstance((LocationRegionsApiClient) this.apiClientProvider.get(), (RemoteConfigDTOMapper) this.clientConfigDTOMapperProvider.get(), (RemoteConfigSharedPrefs) this.sharedPrefsProvider.get(), (RemoteConfigDataMapper) this.mapperProvider.get(), (SourceMapper) this.sourceMapperProvider.get());
    }
}
