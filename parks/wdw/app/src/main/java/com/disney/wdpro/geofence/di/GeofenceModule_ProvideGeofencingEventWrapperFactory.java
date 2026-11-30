package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.service.event.GeofencingEventWrapper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes13.dex */
public final class GeofenceModule_ProvideGeofencingEventWrapperFactory implements e<GeofencingEventWrapper> {
    private final GeofenceModule module;

    private GeofenceModule_ProvideGeofencingEventWrapperFactory(GeofenceModule geofenceModule) {
        this.module = geofenceModule;
    }

    public static GeofenceModule_ProvideGeofencingEventWrapperFactory create(GeofenceModule geofenceModule) {
        return new GeofenceModule_ProvideGeofencingEventWrapperFactory(geofenceModule);
    }

    public static GeofencingEventWrapper provideGeofencingEventWrapper(GeofenceModule geofenceModule) {
        return (GeofencingEventWrapper) i.e(geofenceModule.provideGeofencingEventWrapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofencingEventWrapper m13get() {
        return provideGeofencingEventWrapper(this.module);
    }
}
