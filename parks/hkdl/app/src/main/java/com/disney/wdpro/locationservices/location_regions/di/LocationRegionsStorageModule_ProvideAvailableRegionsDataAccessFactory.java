package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import dl0.e;
import dl0.i;
import dl0.j;
import kotlin.Unit;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideAvailableRegionsDataAccessFactory implements e<DataAccess<AvailableRegionsData, Unit>> {
    private final j<RegionsDao> daoProvider;
    private final j<RegionsRoomMapper> mapperProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideAvailableRegionsDataAccessFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<RegionsDao> jVar, j<RegionsRoomMapper> jVar2) {
        this.module = locationRegionsStorageModule;
        this.daoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static LocationRegionsStorageModule_ProvideAvailableRegionsDataAccessFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<RegionsDao> jVar, j<RegionsRoomMapper> jVar2) {
        return new LocationRegionsStorageModule_ProvideAvailableRegionsDataAccessFactory(locationRegionsStorageModule, jVar, jVar2);
    }

    public static DataAccess<AvailableRegionsData, Unit> provideAvailableRegionsDataAccess(LocationRegionsStorageModule locationRegionsStorageModule, RegionsDao regionsDao, RegionsRoomMapper regionsRoomMapper) {
        return (DataAccess) i.e(locationRegionsStorageModule.provideAvailableRegionsDataAccess(regionsDao, regionsRoomMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DataAccess<AvailableRegionsData, Unit> m420get() {
        return provideAvailableRegionsDataAccess(this.module, (RegionsDao) this.daoProvider.get(), (RegionsRoomMapper) this.mapperProvider.get());
    }
}
