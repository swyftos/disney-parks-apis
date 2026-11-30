package com.disney.wdpro.magicble.geofence;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleGenericGeofenceHandler_Factory implements e<MbleGenericGeofenceHandler> {
    private final j<MbleConfigProvider> configProvider;
    private final j<MbleCoreManager> mbleCoreManagerProvider;
    private final j<MbleGeofenceManager> mbleGeofenceManagerProvider;
    private final j<MbleLocalStorageManager> mbleLocalStorageManagerProvider;
    private final j<x> timeProvider;

    private MbleGenericGeofenceHandler_Factory(j<MbleCoreManager> jVar, j<MbleConfigProvider> jVar2, j<MbleGeofenceManager> jVar3, j<x> jVar4, j<MbleLocalStorageManager> jVar5) {
        this.mbleCoreManagerProvider = jVar;
        this.configProvider = jVar2;
        this.mbleGeofenceManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.mbleLocalStorageManagerProvider = jVar5;
    }

    public static MbleGenericGeofenceHandler_Factory create(j<MbleCoreManager> jVar, j<MbleConfigProvider> jVar2, j<MbleGeofenceManager> jVar3, j<x> jVar4, j<MbleLocalStorageManager> jVar5) {
        return new MbleGenericGeofenceHandler_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MbleGenericGeofenceHandler newInstance(MbleCoreManager mbleCoreManager, MbleConfigProvider mbleConfigProvider, MbleGeofenceManager mbleGeofenceManager, x xVar, MbleLocalStorageManager mbleLocalStorageManager) {
        return new MbleGenericGeofenceHandler(mbleCoreManager, mbleConfigProvider, mbleGeofenceManager, xVar, mbleLocalStorageManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleGenericGeofenceHandler m30get() {
        return newInstance((MbleCoreManager) this.mbleCoreManagerProvider.get(), (MbleConfigProvider) this.configProvider.get(), (MbleGeofenceManager) this.mbleGeofenceManagerProvider.get(), (x) this.timeProvider.get(), (MbleLocalStorageManager) this.mbleLocalStorageManagerProvider.get());
    }
}
