package com.disney.wdpro.locationservices.location_regions.analytics;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
    public LocationRegionsAnalyticsPermissionStatusMapper m350get() {
        return newInstance((DeviceInfo) this.deviceInfoProvider.get());
    }
}
