package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access;

import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsRoomMapper;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class AvailableRegionsRoom_Factory implements e<AvailableRegionsRoom> {
    private final j<RegionsDao> daoProvider;
    private final j<RegionsRoomMapper> mapperProvider;

    private AvailableRegionsRoom_Factory(j<RegionsDao> jVar, j<RegionsRoomMapper> jVar2) {
        this.daoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static AvailableRegionsRoom_Factory create(j<RegionsDao> jVar, j<RegionsRoomMapper> jVar2) {
        return new AvailableRegionsRoom_Factory(jVar, jVar2);
    }

    public static AvailableRegionsRoom newInstance(RegionsDao regionsDao, RegionsRoomMapper regionsRoomMapper) {
        return new AvailableRegionsRoom(regionsDao, regionsRoomMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsRoom m374get() {
        return newInstance((RegionsDao) this.daoProvider.get(), (RegionsRoomMapper) this.mapperProvider.get());
    }
}
