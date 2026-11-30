package com.disney.wdpro.beaconservices.di;

import com.disney.wdpro.beaconservices.manager.BeaconMonitor;
import com.disney.wdpro.beaconservices.manager.BeaconMonitorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class BeaconServicesModule_ProvideBeaconMonitorFactory implements e<BeaconMonitor> {
    private final j<BeaconMonitorImpl> beaconMonitorProvider;
    private final BeaconServicesModule module;

    private BeaconServicesModule_ProvideBeaconMonitorFactory(BeaconServicesModule beaconServicesModule, j<BeaconMonitorImpl> jVar) {
        this.module = beaconServicesModule;
        this.beaconMonitorProvider = jVar;
    }

    public static BeaconServicesModule_ProvideBeaconMonitorFactory create(BeaconServicesModule beaconServicesModule, j<BeaconMonitorImpl> jVar) {
        return new BeaconServicesModule_ProvideBeaconMonitorFactory(beaconServicesModule, jVar);
    }

    public static BeaconMonitor provideBeaconMonitor(BeaconServicesModule beaconServicesModule, BeaconMonitorImpl beaconMonitorImpl) {
        return (BeaconMonitor) i.e(beaconServicesModule.provideBeaconMonitor(beaconMonitorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BeaconMonitor m259get() {
        return provideBeaconMonitor(this.module, (BeaconMonitorImpl) this.beaconMonitorProvider.get());
    }
}
