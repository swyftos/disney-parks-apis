package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access;

import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public GPSPointsRoom m110get() {
        return newInstance((GuestLocationsDao) this.daoProvider.get(), (GPSPointsRoomMapper) this.mapperProvider.get());
    }
}
