package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.GeofenceManager;
import com.disney.wdpro.geofence.GeofenceManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class GeofenceModule_ProvideGeofenceManagerFactory implements e<GeofenceManager> {
    private final j<GeofenceManagerImpl> geofenceManagerProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideGeofenceManagerFactory(GeofenceModule geofenceModule, j<GeofenceManagerImpl> jVar) {
        this.module = geofenceModule;
        this.geofenceManagerProvider = jVar;
    }

    public static GeofenceModule_ProvideGeofenceManagerFactory create(GeofenceModule geofenceModule, j<GeofenceManagerImpl> jVar) {
        return new GeofenceModule_ProvideGeofenceManagerFactory(geofenceModule, jVar);
    }

    public static GeofenceManager provideGeofenceManager(GeofenceModule geofenceModule, GeofenceManagerImpl geofenceManagerImpl) {
        return (GeofenceManager) i.e(geofenceModule.provideGeofenceManager(geofenceManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceManager m9get() {
        return provideGeofenceManager(this.module, (GeofenceManagerImpl) this.geofenceManagerProvider.get());
    }
}
