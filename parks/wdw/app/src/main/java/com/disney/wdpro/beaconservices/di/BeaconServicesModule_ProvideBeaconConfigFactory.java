package com.disney.wdpro.beaconservices.di;

import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.disney.wdpro.beaconservices.manager.BeaconConfigImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class BeaconServicesModule_ProvideBeaconConfigFactory implements e<BeaconConfig> {
    private final j<BeaconConfigImpl> beaconConfigProvider;
    private final BeaconServicesModule module;

    private BeaconServicesModule_ProvideBeaconConfigFactory(BeaconServicesModule beaconServicesModule, j<BeaconConfigImpl> jVar) {
        this.module = beaconServicesModule;
        this.beaconConfigProvider = jVar;
    }

    public static BeaconServicesModule_ProvideBeaconConfigFactory create(BeaconServicesModule beaconServicesModule, j<BeaconConfigImpl> jVar) {
        return new BeaconServicesModule_ProvideBeaconConfigFactory(beaconServicesModule, jVar);
    }

    public static BeaconConfig provideBeaconConfig(BeaconServicesModule beaconServicesModule, BeaconConfigImpl beaconConfigImpl) {
        return (BeaconConfig) i.e(beaconServicesModule.provideBeaconConfig(beaconConfigImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BeaconConfig m28get() {
        return provideBeaconConfig(this.module, (BeaconConfigImpl) this.beaconConfigProvider.get());
    }
}
