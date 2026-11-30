package com.disney.wdpro.locationservices.location_regions.commons;

import dl0.e;
import dl0.j;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DeviceTime_Factory implements e<DeviceTime> {
    private final j<TimeZone> deviceTimeZoneProvider;
    private final j<Locale> localeProvider;

    private DeviceTime_Factory(j<Locale> jVar, j<TimeZone> jVar2) {
        this.localeProvider = jVar;
        this.deviceTimeZoneProvider = jVar2;
    }

    public static DeviceTime_Factory create(j<Locale> jVar, j<TimeZone> jVar2) {
        return new DeviceTime_Factory(jVar, jVar2);
    }

    public static DeviceTime newInstance(Locale locale, TimeZone timeZone) {
        return new DeviceTime(locale, timeZone);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceTime m353get() {
        return newInstance((Locale) this.localeProvider.get(), (TimeZone) this.deviceTimeZoneProvider.get());
    }
}
