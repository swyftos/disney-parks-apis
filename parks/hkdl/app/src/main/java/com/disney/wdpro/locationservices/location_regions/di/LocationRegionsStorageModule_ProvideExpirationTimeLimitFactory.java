package com.disney.wdpro.locationservices.location_regions.di;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideExpirationTimeLimitFactory implements e<Long> {
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideExpirationTimeLimitFactory(LocationRegionsStorageModule locationRegionsStorageModule) {
        this.module = locationRegionsStorageModule;
    }

    public static LocationRegionsStorageModule_ProvideExpirationTimeLimitFactory create(LocationRegionsStorageModule locationRegionsStorageModule) {
        return new LocationRegionsStorageModule_ProvideExpirationTimeLimitFactory(locationRegionsStorageModule);
    }

    public static long provideExpirationTimeLimit(LocationRegionsStorageModule locationRegionsStorageModule) {
        return locationRegionsStorageModule.provideExpirationTimeLimit();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Long m424get() {
        return Long.valueOf(provideExpirationTimeLimit(this.module));
    }
}
