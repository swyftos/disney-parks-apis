package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import android.location.LocationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvideVirtualQueueRegions$virtual_queue_lib_releaseFactory implements dl0.e<VirtualQueueRegions> {
    private final j<Context> contextProvider;
    private final j<DisneyLocationRegionsMonitor> disneyLocationMonitorProvider;
    private final j<LocationManager> locationManagerProvider;
    private final VQCommonModules module;

    private VQCommonModules_ProvideVirtualQueueRegions$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<DisneyLocationRegionsMonitor> jVar, j<Context> jVar2, j<LocationManager> jVar3) {
        this.module = vQCommonModules;
        this.disneyLocationMonitorProvider = jVar;
        this.contextProvider = jVar2;
        this.locationManagerProvider = jVar3;
    }

    public static VQCommonModules_ProvideVirtualQueueRegions$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<DisneyLocationRegionsMonitor> jVar, j<Context> jVar2, j<LocationManager> jVar3) {
        return new VQCommonModules_ProvideVirtualQueueRegions$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2, jVar3);
    }

    public static VirtualQueueRegions provideVirtualQueueRegions$virtual_queue_lib_release(VQCommonModules vQCommonModules, DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, Context context, LocationManager locationManager) {
        return (VirtualQueueRegions) i.e(vQCommonModules.provideVirtualQueueRegions$virtual_queue_lib_release(disneyLocationRegionsMonitor, context, locationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueRegions m127get() {
        return provideVirtualQueueRegions$virtual_queue_lib_release(this.module, (DisneyLocationRegionsMonitor) this.disneyLocationMonitorProvider.get(), (Context) this.contextProvider.get(), (LocationManager) this.locationManagerProvider.get());
    }
}
