package com.disney.wdpro.magicble.beacon;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleBeaconManagerImpl_Factory implements e<MbleBeaconManagerImpl> {
    private final j<MaBeaconMonitor> beaconMonitorProvider;
    private final j<MaBeaconMonitor.BeaconMonitorNotifier> beaconNotifierProvider;

    private MbleBeaconManagerImpl_Factory(j<MaBeaconMonitor> jVar, j<MaBeaconMonitor.BeaconMonitorNotifier> jVar2) {
        this.beaconMonitorProvider = jVar;
        this.beaconNotifierProvider = jVar2;
    }

    public static MbleBeaconManagerImpl_Factory create(j<MaBeaconMonitor> jVar, j<MaBeaconMonitor.BeaconMonitorNotifier> jVar2) {
        return new MbleBeaconManagerImpl_Factory(jVar, jVar2);
    }

    public static MbleBeaconManagerImpl newInstance(MaBeaconMonitor maBeaconMonitor, MaBeaconMonitor.BeaconMonitorNotifier beaconMonitorNotifier) {
        return new MbleBeaconManagerImpl(maBeaconMonitor, beaconMonitorNotifier);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleBeaconManagerImpl m10get() {
        return newInstance((MaBeaconMonitor) this.beaconMonitorProvider.get(), (MaBeaconMonitor.BeaconMonitorNotifier) this.beaconNotifierProvider.get());
    }
}
