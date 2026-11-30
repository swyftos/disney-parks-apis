package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
    public GuestLocationsDao m430get() {
        return provideGuestLocationDao(this.module, (LocationRegionsDatabase) this.databaseProvider.get());
    }
}
