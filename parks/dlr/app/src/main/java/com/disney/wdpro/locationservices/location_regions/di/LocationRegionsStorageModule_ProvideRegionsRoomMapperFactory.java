package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsRoomMapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public RegionsRoomMapper m171get() {
        return provideRegionsRoomMapper(this.module);
    }
}
