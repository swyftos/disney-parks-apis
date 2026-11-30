package com.disney.wdpro.locationservices.location_regions.analytics;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsAnalyticsPermissionStatusMapper_Factory implements e<LocationRegionsAnalyticsPermissionStatusMapper> {
    private final j<DeviceInfo> deviceInfoProvider;

    private LocationRegionsAnalyticsPermissionStatusMapper_Factory(j<DeviceInfo> jVar) {
        this.deviceInfoProvider = jVar;
    }

    public static LocationRegionsAnalyticsPermissionStatusMapper_Factory create(j<DeviceInfo> jVar) {
        return new LocationRegionsAnalyticsPermissionStatusMapper_Factory(jVar);
    }

    public static LocationRegionsAnalyticsPermissionStatusMapper newInstance(DeviceInfo deviceInfo) {
        return new LocationRegionsAnalyticsPermissionStatusMapper(deviceInfo);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsAnalyticsPermissionStatusMapper m88get() {
        return newInstance((DeviceInfo) this.deviceInfoProvider.get());
    }
}
