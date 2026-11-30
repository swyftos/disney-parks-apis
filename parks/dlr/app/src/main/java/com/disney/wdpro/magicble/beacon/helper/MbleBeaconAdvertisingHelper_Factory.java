package com.disney.wdpro.magicble.beacon.helper;

import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleBeaconAdvertisingHelper_Factory implements e<MbleBeaconAdvertisingHelper> {
    private final j<MbleConfigProvider> configProvider;
    private final j<MbleCoreManager> mbleCoreManagerProvider;
    private final j<MbleLocalStorageManager> mbleLocalStorageManagerProvider;

    private MbleBeaconAdvertisingHelper_Factory(j<MbleConfigProvider> jVar, j<MbleLocalStorageManager> jVar2, j<MbleCoreManager> jVar3) {
        this.configProvider = jVar;
        this.mbleLocalStorageManagerProvider = jVar2;
        this.mbleCoreManagerProvider = jVar3;
    }

    public static MbleBeaconAdvertisingHelper_Factory create(j<MbleConfigProvider> jVar, j<MbleLocalStorageManager> jVar2, j<MbleCoreManager> jVar3) {
        return new MbleBeaconAdvertisingHelper_Factory(jVar, jVar2, jVar3);
    }

    public static MbleBeaconAdvertisingHelper newInstance(MbleConfigProvider mbleConfigProvider, MbleLocalStorageManager mbleLocalStorageManager, MbleCoreManager mbleCoreManager) {
        return new MbleBeaconAdvertisingHelper(mbleConfigProvider, mbleLocalStorageManager, mbleCoreManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleBeaconAdvertisingHelper m13get() {
        return newInstance((MbleConfigProvider) this.configProvider.get(), (MbleLocalStorageManager) this.mbleLocalStorageManagerProvider.get(), (MbleCoreManager) this.mbleCoreManagerProvider.get());
    }
}
