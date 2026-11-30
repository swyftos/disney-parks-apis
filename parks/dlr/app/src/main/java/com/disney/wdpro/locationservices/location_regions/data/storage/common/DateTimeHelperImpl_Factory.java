package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DateTimeHelperImpl_Factory implements e<DateTimeHelperImpl> {
    private final j<DeviceTime> deviceTimeProvider;
    private final j<Long> millisTimeLimitProvider;

    private DateTimeHelperImpl_Factory(j<DeviceTime> jVar, j<Long> jVar2) {
        this.deviceTimeProvider = jVar;
        this.millisTimeLimitProvider = jVar2;
    }

    public static DateTimeHelperImpl_Factory create(j<DeviceTime> jVar, j<Long> jVar2) {
        return new DateTimeHelperImpl_Factory(jVar, jVar2);
    }

    public static DateTimeHelperImpl newInstance(DeviceTime deviceTime, long j) {
        return new DateTimeHelperImpl(deviceTime, j);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeHelperImpl m106get() {
        return newInstance((DeviceTime) this.deviceTimeProvider.get(), ((Long) this.millisTimeLimitProvider.get()).longValue());
    }
}
