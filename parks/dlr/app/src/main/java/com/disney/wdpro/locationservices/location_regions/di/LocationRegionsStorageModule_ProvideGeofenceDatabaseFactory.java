package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.DisneyGeofenceDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideGeofenceDatabaseFactory implements e<DisneyGeofenceDatabase> {
    private final j<Context> contextProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideGeofenceDatabaseFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<Context> jVar) {
        this.module = locationRegionsStorageModule;
        this.contextProvider = jVar;
    }

    public static LocationRegionsStorageModule_ProvideGeofenceDatabaseFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<Context> jVar) {
        return new LocationRegionsStorageModule_ProvideGeofenceDatabaseFactory(locationRegionsStorageModule, jVar);
    }

    public static DisneyGeofenceDatabase provideGeofenceDatabase(LocationRegionsStorageModule locationRegionsStorageModule, Context context) {
        return (DisneyGeofenceDatabase) i.e(locationRegionsStorageModule.provideGeofenceDatabase(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyGeofenceDatabase m166get() {
        return provideGeofenceDatabase(this.module, (Context) this.contextProvider.get());
    }
}
