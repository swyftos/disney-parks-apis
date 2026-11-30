package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access;

import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class GPSPointsRoom_Factory implements e<GPSPointsRoom> {
    private final j<GuestLocationsDao> daoProvider;
    private final j<GPSPointsRoomMapper> mapperProvider;

    private GPSPointsRoom_Factory(j<GuestLocationsDao> jVar, j<GPSPointsRoomMapper> jVar2) {
        this.daoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static GPSPointsRoom_Factory create(j<GuestLocationsDao> jVar, j<GPSPointsRoomMapper> jVar2) {
        return new GPSPointsRoom_Factory(jVar, jVar2);
    }

    public static GPSPointsRoom newInstance(GuestLocationsDao guestLocationsDao, GPSPointsRoomMapper gPSPointsRoomMapper) {
        return new GPSPointsRoom(guestLocationsDao, gPSPointsRoomMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPSPointsRoom m372get() {
        return newInstance((GuestLocationsDao) this.daoProvider.get(), (GPSPointsRoomMapper) this.mapperProvider.get());
    }
}
