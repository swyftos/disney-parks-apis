package com.disney.wdpro.beaconservices.di;

import com.disney.wdpro.beaconservices.manager.GeofenceManager;
import com.disney.wdpro.beaconservices.manager.GeofenceManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class BeaconServicesModule_ProvideGeofenceManagerFactory implements e<GeofenceManager> {
    private final j<GeofenceManagerImpl> geofenceManagerProvider;
    private final BeaconServicesModule module;

    private BeaconServicesModule_ProvideGeofenceManagerFactory(BeaconServicesModule beaconServicesModule, j<GeofenceManagerImpl> jVar) {
        this.module = beaconServicesModule;
        this.geofenceManagerProvider = jVar;
    }

    public static BeaconServicesModule_ProvideGeofenceManagerFactory create(BeaconServicesModule beaconServicesModule, j<GeofenceManagerImpl> jVar) {
        return new BeaconServicesModule_ProvideGeofenceManagerFactory(beaconServicesModule, jVar);
    }

    public static GeofenceManager provideGeofenceManager(BeaconServicesModule beaconServicesModule, GeofenceManagerImpl geofenceManagerImpl) {
        return (GeofenceManager) i.e(beaconServicesModule.provideGeofenceManager(geofenceManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceManager m30get() {
        return provideGeofenceManager(this.module, (GeofenceManagerImpl) this.geofenceManagerProvider.get());
    }
}
