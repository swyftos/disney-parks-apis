package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.handler.GeofenceHandler;
import java.util.Set;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceModule_ProvideGenericGeofenceHandlerSetFactory implements e<Set<GeofenceHandler>> {
    private final GeofenceModule module;

    private GeofenceModule_ProvideGenericGeofenceHandlerSetFactory(GeofenceModule geofenceModule) {
        this.module = geofenceModule;
    }

    public static GeofenceModule_ProvideGenericGeofenceHandlerSetFactory create(GeofenceModule geofenceModule) {
        return new GeofenceModule_ProvideGenericGeofenceHandlerSetFactory(geofenceModule);
    }

    public static Set<GeofenceHandler> provideGenericGeofenceHandlerSet(GeofenceModule geofenceModule) {
        return (Set) i.e(geofenceModule.provideGenericGeofenceHandlerSet());
    }

    public Set<GeofenceHandler> get() {
        return provideGenericGeofenceHandlerSet(this.module);
    }
}
