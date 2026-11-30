package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsRoomMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideRegionsRoomMapperFactory implements e<RegionsRoomMapper> {
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideRegionsRoomMapperFactory(LocationRegionsStorageModule locationRegionsStorageModule) {
        this.module = locationRegionsStorageModule;
    }

    public static LocationRegionsStorageModule_ProvideRegionsRoomMapperFactory create(LocationRegionsStorageModule locationRegionsStorageModule) {
        return new LocationRegionsStorageModule_ProvideRegionsRoomMapperFactory(locationRegionsStorageModule);
    }

    public static RegionsRoomMapper provideRegionsRoomMapper(LocationRegionsStorageModule locationRegionsStorageModule) {
        return (RegionsRoomMapper) i.e(locationRegionsStorageModule.provideRegionsRoomMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RegionsRoomMapper m433get() {
        return provideRegionsRoomMapper(this.module);
    }
}
