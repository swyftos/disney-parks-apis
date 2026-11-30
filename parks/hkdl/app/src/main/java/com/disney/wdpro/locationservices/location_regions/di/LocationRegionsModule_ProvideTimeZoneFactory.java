package com.disney.wdpro.locationservices.location_regions.di;

import dl0.e;
import dl0.i;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideTimeZoneFactory implements e<TimeZone> {
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideTimeZoneFactory(LocationRegionsModule locationRegionsModule) {
        this.module = locationRegionsModule;
    }

    public static LocationRegionsModule_ProvideTimeZoneFactory create(LocationRegionsModule locationRegionsModule) {
        return new LocationRegionsModule_ProvideTimeZoneFactory(locationRegionsModule);
    }

    public static TimeZone provideTimeZone(LocationRegionsModule locationRegionsModule) {
        return (TimeZone) i.e(locationRegionsModule.provideTimeZone());
    }

    public TimeZone get() {
        return provideTimeZone(this.module);
    }
}
