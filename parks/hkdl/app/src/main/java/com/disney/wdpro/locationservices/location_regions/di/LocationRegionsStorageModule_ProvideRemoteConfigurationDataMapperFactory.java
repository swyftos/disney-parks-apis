package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigDataMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideRemoteConfigurationDataMapperFactory implements e<RemoteConfigDataMapper> {
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideRemoteConfigurationDataMapperFactory(LocationRegionsStorageModule locationRegionsStorageModule) {
        this.module = locationRegionsStorageModule;
    }

    public static LocationRegionsStorageModule_ProvideRemoteConfigurationDataMapperFactory create(LocationRegionsStorageModule locationRegionsStorageModule) {
        return new LocationRegionsStorageModule_ProvideRemoteConfigurationDataMapperFactory(locationRegionsStorageModule);
    }

    public static RemoteConfigDataMapper provideRemoteConfigurationDataMapper(LocationRegionsStorageModule locationRegionsStorageModule) {
        return (RemoteConfigDataMapper) i.e(locationRegionsStorageModule.provideRemoteConfigurationDataMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigDataMapper m436get() {
        return provideRemoteConfigurationDataMapper(this.module);
    }
}
