package com.disney.wdpro.ma.services.commons;

import java.util.Locale;
import java.util.TimeZone;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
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
    public DeviceTime m968get() {
        return newInstance((Locale) this.localeProvider.get(), (TimeZone) this.deviceTimeZoneProvider.get());
    }
}
