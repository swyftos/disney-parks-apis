package com.disney.wdpro.locationservices.location_core.geofence;

import com.disney.wdpro.locationservices.location_core.geofence.storage.room.DisneyGeofenceDatabase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyLocationGeofenceRoomRepository_Factory implements e<DisneyLocationGeofenceRoomRepository> {
    private final j<DisneyGeofenceDatabase> geofenceDatabaseProvider;
    private final j<DisneyGeofenceToEntityMapper> mapperProvider;

    private DisneyLocationGeofenceRoomRepository_Factory(j<DisneyGeofenceDatabase> jVar, j<DisneyGeofenceToEntityMapper> jVar2) {
        this.geofenceDatabaseProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static DisneyLocationGeofenceRoomRepository_Factory create(j<DisneyGeofenceDatabase> jVar, j<DisneyGeofenceToEntityMapper> jVar2) {
        return new DisneyLocationGeofenceRoomRepository_Factory(jVar, jVar2);
    }

    public static DisneyLocationGeofenceRoomRepository newInstance(DisneyGeofenceDatabase disneyGeofenceDatabase, DisneyGeofenceToEntityMapper disneyGeofenceToEntityMapper) {
        return new DisneyLocationGeofenceRoomRepository(disneyGeofenceDatabase, disneyGeofenceToEntityMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationGeofenceRoomRepository m84get() {
        return newInstance((DisneyGeofenceDatabase) this.geofenceDatabaseProvider.get(), (DisneyGeofenceToEntityMapper) this.mapperProvider.get());
    }
}
