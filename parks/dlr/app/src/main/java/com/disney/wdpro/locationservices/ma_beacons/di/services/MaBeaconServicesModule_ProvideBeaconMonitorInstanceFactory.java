package com.disney.wdpro.locationservices.ma_beacons.di.services;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconServiceProvider;
import java.util.Optional;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MaBeaconServicesModule_ProvideBeaconMonitorInstanceFactory implements e<MaBeaconMonitor> {
    private final j<Optional<MaBeaconServiceProvider.MaBeaconMonitorProvider>> maBeaconMonitorProvider;
    private final MaBeaconServicesModule module;

    private MaBeaconServicesModule_ProvideBeaconMonitorInstanceFactory(MaBeaconServicesModule maBeaconServicesModule, j<Optional<MaBeaconServiceProvider.MaBeaconMonitorProvider>> jVar) {
        this.module = maBeaconServicesModule;
        this.maBeaconMonitorProvider = jVar;
    }

    public static MaBeaconServicesModule_ProvideBeaconMonitorInstanceFactory create(MaBeaconServicesModule maBeaconServicesModule, j<Optional<MaBeaconServiceProvider.MaBeaconMonitorProvider>> jVar) {
        return new MaBeaconServicesModule_ProvideBeaconMonitorInstanceFactory(maBeaconServicesModule, jVar);
    }

    public static MaBeaconMonitor provideBeaconMonitorInstance(MaBeaconServicesModule maBeaconServicesModule, Optional<MaBeaconServiceProvider.MaBeaconMonitorProvider> optional) {
        return (MaBeaconMonitor) i.e(maBeaconServicesModule.provideBeaconMonitorInstance(optional));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconMonitor m198get() {
        return provideBeaconMonitorInstance(this.module, (Optional) this.maBeaconMonitorProvider.get());
    }
}
