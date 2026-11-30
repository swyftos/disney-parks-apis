package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.storage.state.GeofenceStateManager;
import com.disney.wdpro.geofence.storage.state.GeofenceStateManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class GeofenceModule_ProvideStorageGeofencesFactory implements e<GeofenceStateManager> {
    private final j<GeofenceStateManagerImpl> implProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideStorageGeofencesFactory(GeofenceModule geofenceModule, j<GeofenceStateManagerImpl> jVar) {
        this.module = geofenceModule;
        this.implProvider = jVar;
    }

    public static GeofenceModule_ProvideStorageGeofencesFactory create(GeofenceModule geofenceModule, j<GeofenceStateManagerImpl> jVar) {
        return new GeofenceModule_ProvideStorageGeofencesFactory(geofenceModule, jVar);
    }

    public static GeofenceStateManager provideStorageGeofences(GeofenceModule geofenceModule, GeofenceStateManagerImpl geofenceStateManagerImpl) {
        return (GeofenceStateManager) i.e(geofenceModule.provideStorageGeofences(geofenceStateManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceStateManager m18get() {
        return provideStorageGeofences(this.module, (GeofenceStateManagerImpl) this.implProvider.get());
    }
}
