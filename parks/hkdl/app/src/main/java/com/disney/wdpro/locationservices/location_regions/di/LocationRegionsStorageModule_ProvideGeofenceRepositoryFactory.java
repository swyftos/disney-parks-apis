package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideGeofenceRepositoryFactory implements e<DisneyLocationGeofenceRepository> {
    private final j<Context> contextProvider;
    private final j<DisneyLocationGeofenceRoomRepository> geofenceRoomRepositoryProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideGeofenceRepositoryFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<Context> jVar, j<DisneyLocationGeofenceRoomRepository> jVar2) {
        this.module = locationRegionsStorageModule;
        this.contextProvider = jVar;
        this.geofenceRoomRepositoryProvider = jVar2;
    }

    public static LocationRegionsStorageModule_ProvideGeofenceRepositoryFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<Context> jVar, j<DisneyLocationGeofenceRoomRepository> jVar2) {
        return new LocationRegionsStorageModule_ProvideGeofenceRepositoryFactory(locationRegionsStorageModule, jVar, jVar2);
    }

    public static DisneyLocationGeofenceRepository provideGeofenceRepository(LocationRegionsStorageModule locationRegionsStorageModule, Context context, DisneyLocationGeofenceRoomRepository disneyLocationGeofenceRoomRepository) {
        return (DisneyLocationGeofenceRepository) i.e(locationRegionsStorageModule.provideGeofenceRepository(context, disneyLocationGeofenceRoomRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationGeofenceRepository m429get() {
        return provideGeofenceRepository(this.module, (Context) this.contextProvider.get(), (DisneyLocationGeofenceRoomRepository) this.geofenceRoomRepositoryProvider.get());
    }
}
