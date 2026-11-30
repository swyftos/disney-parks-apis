package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsDataMapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideGPSPointsDataMapperFactory implements e<GPSPointsDataMapper> {
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideGPSPointsDataMapperFactory(LocationRegionsStorageModule locationRegionsStorageModule) {
        this.module = locationRegionsStorageModule;
    }

    public static LocationRegionsStorageModule_ProvideGPSPointsDataMapperFactory create(LocationRegionsStorageModule locationRegionsStorageModule) {
        return new LocationRegionsStorageModule_ProvideGPSPointsDataMapperFactory(locationRegionsStorageModule);
    }

    public static GPSPointsDataMapper provideGPSPointsDataMapper(LocationRegionsStorageModule locationRegionsStorageModule) {
        return (GPSPointsDataMapper) i.e(locationRegionsStorageModule.provideGPSPointsDataMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPSPointsDataMapper m164get() {
        return provideGPSPointsDataMapper(this.module);
    }
}
