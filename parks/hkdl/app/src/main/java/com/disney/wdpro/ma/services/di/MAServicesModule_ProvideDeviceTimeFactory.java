package com.disney.wdpro.ma.services.di;

import com.disney.wdpro.ma.services.commons.DeviceTime;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MAServicesModule_ProvideDeviceTimeFactory implements e<DeviceTime> {
    private final j<Locale> localeProvider;
    private final MAServicesModule module;
    private final j<TimeZone> timeZoneProvider;

    private MAServicesModule_ProvideDeviceTimeFactory(MAServicesModule mAServicesModule, j<TimeZone> jVar, j<Locale> jVar2) {
        this.module = mAServicesModule;
        this.timeZoneProvider = jVar;
        this.localeProvider = jVar2;
    }

    public static MAServicesModule_ProvideDeviceTimeFactory create(MAServicesModule mAServicesModule, j<TimeZone> jVar, j<Locale> jVar2) {
        return new MAServicesModule_ProvideDeviceTimeFactory(mAServicesModule, jVar, jVar2);
    }

    public static DeviceTime provideDeviceTime(MAServicesModule mAServicesModule, TimeZone timeZone, Locale locale) {
        return (DeviceTime) i.e(mAServicesModule.provideDeviceTime(timeZone, locale));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceTime m86get() {
        return provideDeviceTime(this.module, (TimeZone) this.timeZoneProvider.get(), (Locale) this.localeProvider.get());
    }
}
