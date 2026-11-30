package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideDateTimeHelperFactory implements e<DateTimeHelper> {
    private final j<DeviceTime> deviceTimeProvider;
    private final j<Long> millisTimeLimitProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideDateTimeHelperFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<DeviceTime> jVar, j<Long> jVar2) {
        this.module = locationRegionsStorageModule;
        this.deviceTimeProvider = jVar;
        this.millisTimeLimitProvider = jVar2;
    }

    public static LocationRegionsStorageModule_ProvideDateTimeHelperFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<DeviceTime> jVar, j<Long> jVar2) {
        return new LocationRegionsStorageModule_ProvideDateTimeHelperFactory(locationRegionsStorageModule, jVar, jVar2);
    }

    public static DateTimeHelper provideDateTimeHelper(LocationRegionsStorageModule locationRegionsStorageModule, DeviceTime deviceTime, long j) {
        return (DateTimeHelper) i.e(locationRegionsStorageModule.provideDateTimeHelper(deviceTime, j));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeHelper m161get() {
        return provideDateTimeHelper(this.module, (DeviceTime) this.deviceTimeProvider.get(), ((Long) this.millisTimeLimitProvider.get()).longValue());
    }
}
