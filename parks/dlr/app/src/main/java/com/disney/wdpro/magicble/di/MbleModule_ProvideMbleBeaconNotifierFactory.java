package com.disney.wdpro.magicble.di;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import com.disney.wdpro.magicble.beacon.MbleBeaconNotifierImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvideMbleBeaconNotifierFactory implements e<MaBeaconMonitor.BeaconMonitorNotifier> {
    private final j<MbleBeaconNotifierImpl> implProvider;
    private final MbleModule module;

    private MbleModule_ProvideMbleBeaconNotifierFactory(MbleModule mbleModule, j<MbleBeaconNotifierImpl> jVar) {
        this.module = mbleModule;
        this.implProvider = jVar;
    }

    public static MbleModule_ProvideMbleBeaconNotifierFactory create(MbleModule mbleModule, j<MbleBeaconNotifierImpl> jVar) {
        return new MbleModule_ProvideMbleBeaconNotifierFactory(mbleModule, jVar);
    }

    public static MaBeaconMonitor.BeaconMonitorNotifier provideMbleBeaconNotifier(MbleModule mbleModule, MbleBeaconNotifierImpl mbleBeaconNotifierImpl) {
        return (MaBeaconMonitor.BeaconMonitorNotifier) i.e(mbleModule.provideMbleBeaconNotifier(mbleBeaconNotifierImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconMonitor.BeaconMonitorNotifier m22get() {
        return provideMbleBeaconNotifier(this.module, (MbleBeaconNotifierImpl) this.implProvider.get());
    }
}
