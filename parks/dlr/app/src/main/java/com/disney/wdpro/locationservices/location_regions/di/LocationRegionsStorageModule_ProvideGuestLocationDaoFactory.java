package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideGuestLocationDaoFactory implements e<GuestLocationsDao> {
    private final j<LocationRegionsDatabase> databaseProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideGuestLocationDaoFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<LocationRegionsDatabase> jVar) {
        this.module = locationRegionsStorageModule;
        this.databaseProvider = jVar;
    }

    public static LocationRegionsStorageModule_ProvideGuestLocationDaoFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<LocationRegionsDatabase> jVar) {
        return new LocationRegionsStorageModule_ProvideGuestLocationDaoFactory(locationRegionsStorageModule, jVar);
    }

    public static GuestLocationsDao provideGuestLocationDao(LocationRegionsStorageModule locationRegionsStorageModule, LocationRegionsDatabase locationRegionsDatabase) {
        return (GuestLocationsDao) i.e(locationRegionsStorageModule.provideGuestLocationDao(locationRegionsDatabase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestLocationsDao m168get() {
        return provideGuestLocationDao(this.module, (LocationRegionsDatabase) this.databaseProvider.get());
    }
}
