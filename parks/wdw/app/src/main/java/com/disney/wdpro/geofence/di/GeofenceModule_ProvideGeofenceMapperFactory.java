package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.GeofenceMapper;
import com.disney.wdpro.geofence.GeofenceMapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class GeofenceModule_ProvideGeofenceMapperFactory implements e<GeofenceMapper> {
    private final j<GeofenceMapperImpl> implProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideGeofenceMapperFactory(GeofenceModule geofenceModule, j<GeofenceMapperImpl> jVar) {
        this.module = geofenceModule;
        this.implProvider = jVar;
    }

    public static GeofenceModule_ProvideGeofenceMapperFactory create(GeofenceModule geofenceModule, j<GeofenceMapperImpl> jVar) {
        return new GeofenceModule_ProvideGeofenceMapperFactory(geofenceModule, jVar);
    }

    public static GeofenceMapper provideGeofenceMapper(GeofenceModule geofenceModule, GeofenceMapperImpl geofenceMapperImpl) {
        return (GeofenceMapper) i.e(geofenceModule.provideGeofenceMapper(geofenceMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceMapper m10get() {
        return provideGeofenceMapper(this.module, (GeofenceMapperImpl) this.implProvider.get());
    }
}
