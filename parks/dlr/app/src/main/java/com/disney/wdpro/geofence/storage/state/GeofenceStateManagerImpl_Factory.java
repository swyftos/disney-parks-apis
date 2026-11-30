package com.disney.wdpro.geofence.storage.state;

import com.disney.wdpro.geofence.storage.Storage;
import com.disney.wdpro.geofence.util.analytics.GeofenceCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceStateManagerImpl_Factory implements e<GeofenceStateManagerImpl> {
    private final j<GeofenceCrashHelper> geofenceCrashHelperProvider;
    private final j<Storage> storageProvider;

    private GeofenceStateManagerImpl_Factory(j<Storage> jVar, j<GeofenceCrashHelper> jVar2) {
        this.storageProvider = jVar;
        this.geofenceCrashHelperProvider = jVar2;
    }

    public static GeofenceStateManagerImpl_Factory create(j<Storage> jVar, j<GeofenceCrashHelper> jVar2) {
        return new GeofenceStateManagerImpl_Factory(jVar, jVar2);
    }

    public static GeofenceStateManagerImpl newInstance(Storage storage, GeofenceCrashHelper geofenceCrashHelper) {
        return new GeofenceStateManagerImpl(storage, geofenceCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceStateManagerImpl m37get() {
        return newInstance((Storage) this.storageProvider.get(), (GeofenceCrashHelper) this.geofenceCrashHelperProvider.get());
    }
}
