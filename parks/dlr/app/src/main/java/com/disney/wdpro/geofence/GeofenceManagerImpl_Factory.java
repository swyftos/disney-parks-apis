package com.disney.wdpro.geofence;

import com.disney.wdpro.geofence.location.LocationServiceWrapper;
import com.disney.wdpro.geofence.storage.state.GeofenceStateManager;
import com.disney.wdpro.geofence.util.analytics.GeofenceCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceManagerImpl_Factory implements e<GeofenceManagerImpl> {
    private final j<GeofenceCrashHelper> geofenceCrashHelperProvider;
    private final j<GeofenceMapper> geofenceMapperProvider;
    private final j<GeofenceStateManager> geofenceStateManagerProvider;
    private final j<LocationServiceWrapper> locationServiceProvider;

    private GeofenceManagerImpl_Factory(j<LocationServiceWrapper> jVar, j<GeofenceStateManager> jVar2, j<GeofenceMapper> jVar3, j<GeofenceCrashHelper> jVar4) {
        this.locationServiceProvider = jVar;
        this.geofenceStateManagerProvider = jVar2;
        this.geofenceMapperProvider = jVar3;
        this.geofenceCrashHelperProvider = jVar4;
    }

    public static GeofenceManagerImpl_Factory create(j<LocationServiceWrapper> jVar, j<GeofenceStateManager> jVar2, j<GeofenceMapper> jVar3, j<GeofenceCrashHelper> jVar4) {
        return new GeofenceManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static GeofenceManagerImpl newInstance(LocationServiceWrapper locationServiceWrapper, GeofenceStateManager geofenceStateManager, GeofenceMapper geofenceMapper, GeofenceCrashHelper geofenceCrashHelper) {
        return new GeofenceManagerImpl(locationServiceWrapper, geofenceStateManager, geofenceMapper, geofenceCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceManagerImpl m22get() {
        return newInstance((LocationServiceWrapper) this.locationServiceProvider.get(), (GeofenceStateManager) this.geofenceStateManagerProvider.get(), (GeofenceMapper) this.geofenceMapperProvider.get(), (GeofenceCrashHelper) this.geofenceCrashHelperProvider.get());
    }
}
