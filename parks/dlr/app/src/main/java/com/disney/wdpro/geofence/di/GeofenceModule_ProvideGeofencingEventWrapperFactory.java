package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.service.event.GeofencingEventWrapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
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
    public GeofencingEventWrapper m29get() {
        return provideGeofencingEventWrapper(this.module);
    }
}
