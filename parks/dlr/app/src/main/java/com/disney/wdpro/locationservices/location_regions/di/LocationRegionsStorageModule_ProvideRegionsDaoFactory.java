package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideRegionsDaoFactory implements e<RegionsDao> {
    private final j<LocationRegionsDatabase> databaseProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideRegionsDaoFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<LocationRegionsDatabase> jVar) {
        this.module = locationRegionsStorageModule;
        this.databaseProvider = jVar;
    }

    public static LocationRegionsStorageModule_ProvideRegionsDaoFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<LocationRegionsDatabase> jVar) {
        return new LocationRegionsStorageModule_ProvideRegionsDaoFactory(locationRegionsStorageModule, jVar);
    }

    public static RegionsDao provideRegionsDao(LocationRegionsStorageModule locationRegionsStorageModule, LocationRegionsDatabase locationRegionsDatabase) {
        return (RegionsDao) i.e(locationRegionsStorageModule.provideRegionsDao(locationRegionsDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RegionsDao m170get() {
        return provideRegionsDao(this.module, (LocationRegionsDatabase) this.databaseProvider.get());
    }
}
