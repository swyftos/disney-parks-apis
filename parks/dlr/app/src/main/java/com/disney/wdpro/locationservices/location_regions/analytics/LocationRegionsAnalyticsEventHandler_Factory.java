package com.disney.wdpro.locationservices.location_regions.analytics;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsAnalyticsEventHandler_Factory implements e<LocationRegionsAnalyticsEventHandler> {
    private final j<LocationRegionsAnalytics> locationRegionsAnalyticsProvider;
    private final j<LocationRegionsAnalyticsPermissionStatusMapper> permissionStatusMapperProvider;

    private LocationRegionsAnalyticsEventHandler_Factory(j<LocationRegionsAnalytics> jVar, j<LocationRegionsAnalyticsPermissionStatusMapper> jVar2) {
        this.locationRegionsAnalyticsProvider = jVar;
        this.permissionStatusMapperProvider = jVar2;
    }

    public static LocationRegionsAnalyticsEventHandler_Factory create(j<LocationRegionsAnalytics> jVar, j<LocationRegionsAnalyticsPermissionStatusMapper> jVar2) {
        return new LocationRegionsAnalyticsEventHandler_Factory(jVar, jVar2);
    }

    public static LocationRegionsAnalyticsEventHandler newInstance(LocationRegionsAnalytics locationRegionsAnalytics, LocationRegionsAnalyticsPermissionStatusMapper locationRegionsAnalyticsPermissionStatusMapper) {
        return new LocationRegionsAnalyticsEventHandler(locationRegionsAnalytics, locationRegionsAnalyticsPermissionStatusMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsAnalyticsEventHandler m87get() {
        return newInstance((LocationRegionsAnalytics) this.locationRegionsAnalyticsProvider.get(), (LocationRegionsAnalyticsPermissionStatusMapper) this.permissionStatusMapperProvider.get());
    }
}
