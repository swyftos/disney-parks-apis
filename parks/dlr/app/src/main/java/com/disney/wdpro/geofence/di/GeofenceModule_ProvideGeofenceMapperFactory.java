package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.GeofenceMapper;
import com.disney.wdpro.geofence.GeofenceMapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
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
    public GeofenceMapper m26get() {
        return provideGeofenceMapper(this.module, (GeofenceMapperImpl) this.implProvider.get());
    }
}
