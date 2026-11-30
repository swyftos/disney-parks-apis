package com.disney.wdpro.photopasslib.ar_plus.lens.presentation;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ARPlusLocationServicesManager_Factory implements jm0.e<ARPlusLocationServicesManager> {
    private final j<DisneyLocationRegionsMonitor> disneyLocationMonitorProvider;

    private ARPlusLocationServicesManager_Factory(j<DisneyLocationRegionsMonitor> jVar) {
        this.disneyLocationMonitorProvider = jVar;
    }

    public static ARPlusLocationServicesManager_Factory create(j<DisneyLocationRegionsMonitor> jVar) {
        return new ARPlusLocationServicesManager_Factory(jVar);
    }

    public static ARPlusLocationServicesManager newInstance(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        return new ARPlusLocationServicesManager(disneyLocationRegionsMonitor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusLocationServicesManager m8get() {
        return newInstance((DisneyLocationRegionsMonitor) this.disneyLocationMonitorProvider.get());
    }
}
