package com.disney.wdpro.transportation.car_finder_ui.data;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class LocationRepositoryImpl_Factory implements e<LocationRepositoryImpl> {
    private final j<DisneyLocationRegionsMonitor> disneyLocationRegionsMonitorProvider;

    private LocationRepositoryImpl_Factory(j<DisneyLocationRegionsMonitor> jVar) {
        this.disneyLocationRegionsMonitorProvider = jVar;
    }

    public static LocationRepositoryImpl_Factory create(j<DisneyLocationRegionsMonitor> jVar) {
        return new LocationRepositoryImpl_Factory(jVar);
    }

    public static LocationRepositoryImpl newInstance(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        return new LocationRepositoryImpl(disneyLocationRegionsMonitor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRepositoryImpl m71get() {
        return newInstance((DisneyLocationRegionsMonitor) this.disneyLocationRegionsMonitorProvider.get());
    }
}
