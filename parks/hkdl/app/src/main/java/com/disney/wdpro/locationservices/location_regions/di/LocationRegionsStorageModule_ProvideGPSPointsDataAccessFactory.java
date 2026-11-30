package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsQuery;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideGPSPointsDataAccessFactory implements e<DataAccess<GuestLocationsData, GPSPointsQuery>> {
    private final j<GuestLocationsDao> daoProvider;
    private final j<GPSPointsRoomMapper> mapperProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideGPSPointsDataAccessFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<GuestLocationsDao> jVar, j<GPSPointsRoomMapper> jVar2) {
        this.module = locationRegionsStorageModule;
        this.daoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static LocationRegionsStorageModule_ProvideGPSPointsDataAccessFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<GuestLocationsDao> jVar, j<GPSPointsRoomMapper> jVar2) {
        return new LocationRegionsStorageModule_ProvideGPSPointsDataAccessFactory(locationRegionsStorageModule, jVar, jVar2);
    }

    public static DataAccess<GuestLocationsData, GPSPointsQuery> provideGPSPointsDataAccess(LocationRegionsStorageModule locationRegionsStorageModule, GuestLocationsDao guestLocationsDao, GPSPointsRoomMapper gPSPointsRoomMapper) {
        return (DataAccess) i.e(locationRegionsStorageModule.provideGPSPointsDataAccess(guestLocationsDao, gPSPointsRoomMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DataAccess<GuestLocationsData, GPSPointsQuery> m425get() {
        return provideGPSPointsDataAccess(this.module, (GuestLocationsDao) this.daoProvider.get(), (GPSPointsRoomMapper) this.mapperProvider.get());
    }
}
