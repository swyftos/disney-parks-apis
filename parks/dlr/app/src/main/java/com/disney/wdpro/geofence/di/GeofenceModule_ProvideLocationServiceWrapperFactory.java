package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.location.LocationServiceWrapper;
import com.disney.wdpro.geofence.location.LocationServiceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeofenceModule_ProvideLocationServiceWrapperFactory implements e<LocationServiceWrapper> {
    private final j<LocationServiceWrapperImpl> locationServiceProvider;
    private final GeofenceModule module;

    private GeofenceModule_ProvideLocationServiceWrapperFactory(GeofenceModule geofenceModule, j<LocationServiceWrapperImpl> jVar) {
        this.module = geofenceModule;
        this.locationServiceProvider = jVar;
    }

    public static GeofenceModule_ProvideLocationServiceWrapperFactory create(GeofenceModule geofenceModule, j<LocationServiceWrapperImpl> jVar) {
        return new GeofenceModule_ProvideLocationServiceWrapperFactory(geofenceModule, jVar);
    }

    public static LocationServiceWrapper provideLocationServiceWrapper(GeofenceModule geofenceModule, LocationServiceWrapperImpl locationServiceWrapperImpl) {
        return (LocationServiceWrapper) i.e(geofenceModule.provideLocationServiceWrapper(locationServiceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServiceWrapper m32get() {
        return provideLocationServiceWrapper(this.module, (LocationServiceWrapperImpl) this.locationServiceProvider.get());
    }
}
