package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationManagerConfig;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationRegionsModule_ProvideDisneyLocationManagerFactory implements e<DisneyLocationManager> {
    private final j<DisneyLocationGeofenceRepository> geofenceRepositoryProvider;
    private final j<LocationManagerConfig> locationManagerConfigProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideDisneyLocationManagerFactory(LocationRegionsModule locationRegionsModule, j<LocationManagerConfig> jVar, j<DisneyLocationGeofenceRepository> jVar2) {
        this.module = locationRegionsModule;
        this.locationManagerConfigProvider = jVar;
        this.geofenceRepositoryProvider = jVar2;
    }

    public static LocationRegionsModule_ProvideDisneyLocationManagerFactory create(LocationRegionsModule locationRegionsModule, j<LocationManagerConfig> jVar, j<DisneyLocationGeofenceRepository> jVar2) {
        return new LocationRegionsModule_ProvideDisneyLocationManagerFactory(locationRegionsModule, jVar, jVar2);
    }

    public static DisneyLocationManager provideDisneyLocationManager(LocationRegionsModule locationRegionsModule, LocationManagerConfig locationManagerConfig, DisneyLocationGeofenceRepository disneyLocationGeofenceRepository) {
        return (DisneyLocationManager) i.e(locationRegionsModule.provideDisneyLocationManager(locationManagerConfig, disneyLocationGeofenceRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationManager m136get() {
        return provideDisneyLocationManager(this.module, (LocationManagerConfig) this.locationManagerConfigProvider.get(), (DisneyLocationGeofenceRepository) this.geofenceRepositoryProvider.get());
    }
}
