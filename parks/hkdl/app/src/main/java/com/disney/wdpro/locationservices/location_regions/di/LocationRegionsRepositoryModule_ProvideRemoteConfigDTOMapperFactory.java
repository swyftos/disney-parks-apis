package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper.RemoteConfigDTOMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsRepositoryModule_ProvideRemoteConfigDTOMapperFactory implements e<RemoteConfigDTOMapper> {
    private final LocationRegionsRepositoryModule module;

    private LocationRegionsRepositoryModule_ProvideRemoteConfigDTOMapperFactory(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        this.module = locationRegionsRepositoryModule;
    }

    public static LocationRegionsRepositoryModule_ProvideRemoteConfigDTOMapperFactory create(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return new LocationRegionsRepositoryModule_ProvideRemoteConfigDTOMapperFactory(locationRegionsRepositoryModule);
    }

    public static RemoteConfigDTOMapper provideRemoteConfigDTOMapper(LocationRegionsRepositoryModule locationRegionsRepositoryModule) {
        return (RemoteConfigDTOMapper) i.e(locationRegionsRepositoryModule.provideRemoteConfigDTOMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigDTOMapper m414get() {
        return provideRemoteConfigDTOMapper(this.module);
    }
}
