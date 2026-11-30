package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationRegionsModule_ProvideGPSPointsCacheManagerFactory implements e<GPSPointsCacheManager> {
    private final j<GPSPointsCacheManagerImpl> gpsPointsCacheManagerImplProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideGPSPointsCacheManagerFactory(LocationRegionsModule locationRegionsModule, j<GPSPointsCacheManagerImpl> jVar) {
        this.module = locationRegionsModule;
        this.gpsPointsCacheManagerImplProvider = jVar;
    }

    public static LocationRegionsModule_ProvideGPSPointsCacheManagerFactory create(LocationRegionsModule locationRegionsModule, j<GPSPointsCacheManagerImpl> jVar) {
        return new LocationRegionsModule_ProvideGPSPointsCacheManagerFactory(locationRegionsModule, jVar);
    }

    public static GPSPointsCacheManager provideGPSPointsCacheManager(LocationRegionsModule locationRegionsModule, GPSPointsCacheManagerImpl gPSPointsCacheManagerImpl) {
        return (GPSPointsCacheManager) i.e(locationRegionsModule.provideGPSPointsCacheManager(gPSPointsCacheManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPSPointsCacheManager m140get() {
        return provideGPSPointsCacheManager(this.module, (GPSPointsCacheManagerImpl) this.gpsPointsCacheManagerImplProvider.get());
    }
}
