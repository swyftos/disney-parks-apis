package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideDeviceTimeFactory implements e<DeviceTime> {
    private final j<Locale> localeProvider;
    private final LocationRegionsModule module;
    private final j<TimeZone> timeZoneProvider;

    private LocationRegionsModule_ProvideDeviceTimeFactory(LocationRegionsModule locationRegionsModule, j<TimeZone> jVar, j<Locale> jVar2) {
        this.module = locationRegionsModule;
        this.timeZoneProvider = jVar;
        this.localeProvider = jVar2;
    }

    public static LocationRegionsModule_ProvideDeviceTimeFactory create(LocationRegionsModule locationRegionsModule, j<TimeZone> jVar, j<Locale> jVar2) {
        return new LocationRegionsModule_ProvideDeviceTimeFactory(locationRegionsModule, jVar, jVar2);
    }

    public static DeviceTime provideDeviceTime(LocationRegionsModule locationRegionsModule, TimeZone timeZone, Locale locale) {
        return (DeviceTime) i.e(locationRegionsModule.provideDeviceTime(timeZone, locale));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceTime m397get() {
        return provideDeviceTime(this.module, (TimeZone) this.timeZoneProvider.get(), (Locale) this.localeProvider.get());
    }
}
