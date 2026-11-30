package com.disney.wdpro.locationservices.ma_beacons.di.services;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconServiceProvider;
import java.util.Optional;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MaBeaconServicesModule_ProvideBeaconConfigInstanceFactory implements e<MaBeaconConfig> {
    private final j<Optional<MaBeaconServiceProvider.MaBeaconConfigProvider>> maBeaconConfigProvider;
    private final MaBeaconServicesModule module;

    private MaBeaconServicesModule_ProvideBeaconConfigInstanceFactory(MaBeaconServicesModule maBeaconServicesModule, j<Optional<MaBeaconServiceProvider.MaBeaconConfigProvider>> jVar) {
        this.module = maBeaconServicesModule;
        this.maBeaconConfigProvider = jVar;
    }

    public static MaBeaconServicesModule_ProvideBeaconConfigInstanceFactory create(MaBeaconServicesModule maBeaconServicesModule, j<Optional<MaBeaconServiceProvider.MaBeaconConfigProvider>> jVar) {
        return new MaBeaconServicesModule_ProvideBeaconConfigInstanceFactory(maBeaconServicesModule, jVar);
    }

    public static MaBeaconConfig provideBeaconConfigInstance(MaBeaconServicesModule maBeaconServicesModule, Optional<MaBeaconServiceProvider.MaBeaconConfigProvider> optional) {
        return (MaBeaconConfig) i.e(maBeaconServicesModule.provideBeaconConfigInstance(optional));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconConfig m196get() {
        return provideBeaconConfigInstance(this.module, (Optional) this.maBeaconConfigProvider.get());
    }
}
