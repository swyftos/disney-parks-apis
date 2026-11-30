package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsDataMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideAvailableRegionsDataMapperFactory implements e<AvailableRegionsDataMapper> {
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideAvailableRegionsDataMapperFactory(LocationRegionsStorageModule locationRegionsStorageModule) {
        this.module = locationRegionsStorageModule;
    }

    public static LocationRegionsStorageModule_ProvideAvailableRegionsDataMapperFactory create(LocationRegionsStorageModule locationRegionsStorageModule) {
        return new LocationRegionsStorageModule_ProvideAvailableRegionsDataMapperFactory(locationRegionsStorageModule);
    }

    public static AvailableRegionsDataMapper provideAvailableRegionsDataMapper(LocationRegionsStorageModule locationRegionsStorageModule) {
        return (AvailableRegionsDataMapper) i.e(locationRegionsStorageModule.provideAvailableRegionsDataMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsDataMapper m421get() {
        return provideAvailableRegionsDataMapper(this.module);
    }
}
