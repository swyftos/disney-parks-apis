package com.disney.wdpro.locationservices.ma_beacons.di.services;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconServiceProvider;
import java.util.Optional;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MaBeaconServicesModule_ProvideBeaconManagerInstanceFactory implements e<MaBeaconManager> {
    private final j<Optional<MaBeaconServiceProvider.MaBeaconManagerProvider>> maBeaconManagerProvider;
    private final MaBeaconServicesModule module;

    private MaBeaconServicesModule_ProvideBeaconManagerInstanceFactory(MaBeaconServicesModule maBeaconServicesModule, j<Optional<MaBeaconServiceProvider.MaBeaconManagerProvider>> jVar) {
        this.module = maBeaconServicesModule;
        this.maBeaconManagerProvider = jVar;
    }

    public static MaBeaconServicesModule_ProvideBeaconManagerInstanceFactory create(MaBeaconServicesModule maBeaconServicesModule, j<Optional<MaBeaconServiceProvider.MaBeaconManagerProvider>> jVar) {
        return new MaBeaconServicesModule_ProvideBeaconManagerInstanceFactory(maBeaconServicesModule, jVar);
    }

    public static MaBeaconManager provideBeaconManagerInstance(MaBeaconServicesModule maBeaconServicesModule, Optional<MaBeaconServiceProvider.MaBeaconManagerProvider> optional) {
        return (MaBeaconManager) i.e(maBeaconServicesModule.provideBeaconManagerInstance(optional));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconManager m197get() {
        return provideBeaconManagerInstance(this.module, (Optional) this.maBeaconManagerProvider.get());
    }
}
