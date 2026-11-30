package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.handler.CascadeGeofenceHandler;
import com.disney.wdpro.geofence.handler.GeofenceHandler;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class GeofenceModule_ProvideOppGeofenceHandlerFactory implements e<GeofenceHandler> {
    private final j<CascadeGeofenceHandler> cascadeGeofenceHandlerProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideOppGeofenceHandlerFactory(GeofenceModule geofenceModule, j<CascadeGeofenceHandler> jVar) {
        this.module = geofenceModule;
        this.cascadeGeofenceHandlerProvider = jVar;
    }

    public static GeofenceModule_ProvideOppGeofenceHandlerFactory create(GeofenceModule geofenceModule, j<CascadeGeofenceHandler> jVar) {
        return new GeofenceModule_ProvideOppGeofenceHandlerFactory(geofenceModule, jVar);
    }

    public static GeofenceHandler provideOppGeofenceHandler(GeofenceModule geofenceModule, CascadeGeofenceHandler cascadeGeofenceHandler) {
        return (GeofenceHandler) i.e(geofenceModule.provideOppGeofenceHandler(cascadeGeofenceHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceHandler m17get() {
        return provideOppGeofenceHandler(this.module, (CascadeGeofenceHandler) this.cascadeGeofenceHandlerProvider.get());
    }
}
