package com.disney.wdpro.magicble.beacon.identifier;

import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCastBeaconIdentifier_Factory implements e<MbleCastBeaconIdentifier> {
    private final j<MbleConfigProvider> configProvider;

    private MbleCastBeaconIdentifier_Factory(j<MbleConfigProvider> jVar) {
        this.configProvider = jVar;
    }

    public static MbleCastBeaconIdentifier_Factory create(j<MbleConfigProvider> jVar) {
        return new MbleCastBeaconIdentifier_Factory(jVar);
    }

    public static MbleCastBeaconIdentifier newInstance(MbleConfigProvider mbleConfigProvider) {
        return new MbleCastBeaconIdentifier(mbleConfigProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCastBeaconIdentifier m14get() {
        return newInstance((MbleConfigProvider) this.configProvider.get());
    }
}
