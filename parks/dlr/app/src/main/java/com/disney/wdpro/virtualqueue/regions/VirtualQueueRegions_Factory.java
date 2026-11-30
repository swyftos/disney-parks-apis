package com.disney.wdpro.virtualqueue.regions;

import android.content.Context;
import android.location.LocationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueRegions_Factory implements e<VirtualQueueRegions> {
    private final j<Context> contextProvider;
    private final j<DisneyLocationRegionsMonitor> disneyLocationMonitorProvider;
    private final j<LocationManager> locationManagerProvider;

    private VirtualQueueRegions_Factory(j<DisneyLocationRegionsMonitor> jVar, j<Context> jVar2, j<LocationManager> jVar3) {
        this.disneyLocationMonitorProvider = jVar;
        this.contextProvider = jVar2;
        this.locationManagerProvider = jVar3;
    }

    public static VirtualQueueRegions_Factory create(j<DisneyLocationRegionsMonitor> jVar, j<Context> jVar2, j<LocationManager> jVar3) {
        return new VirtualQueueRegions_Factory(jVar, jVar2, jVar3);
    }

    public static VirtualQueueRegions newInstance(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, Context context, LocationManager locationManager) {
        return new VirtualQueueRegions(disneyLocationRegionsMonitor, context, locationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueRegions m221get() {
        return newInstance((DisneyLocationRegionsMonitor) this.disneyLocationMonitorProvider.get(), (Context) this.contextProvider.get(), (LocationManager) this.locationManagerProvider.get());
    }
}
