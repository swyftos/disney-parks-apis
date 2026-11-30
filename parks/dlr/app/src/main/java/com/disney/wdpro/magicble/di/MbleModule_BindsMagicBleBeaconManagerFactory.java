package com.disney.wdpro.magicble.di;

import com.disney.wdpro.magicble.beacon.MbleBeaconManager;
import com.disney.wdpro.magicble.beacon.MbleBeaconManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_BindsMagicBleBeaconManagerFactory implements e<MbleBeaconManager> {
    private final j<MbleBeaconManagerImpl> implProvider;
    private final MbleModule module;

    private MbleModule_BindsMagicBleBeaconManagerFactory(MbleModule mbleModule, j<MbleBeaconManagerImpl> jVar) {
        this.module = mbleModule;
        this.implProvider = jVar;
    }

    public static MbleBeaconManager bindsMagicBleBeaconManager(MbleModule mbleModule, MbleBeaconManagerImpl mbleBeaconManagerImpl) {
        return (MbleBeaconManager) i.e(mbleModule.bindsMagicBleBeaconManager(mbleBeaconManagerImpl));
    }

    public static MbleModule_BindsMagicBleBeaconManagerFactory create(MbleModule mbleModule, j<MbleBeaconManagerImpl> jVar) {
        return new MbleModule_BindsMagicBleBeaconManagerFactory(mbleModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleBeaconManager m21get() {
        return bindsMagicBleBeaconManager(this.module, (MbleBeaconManagerImpl) this.implProvider.get());
    }
}
