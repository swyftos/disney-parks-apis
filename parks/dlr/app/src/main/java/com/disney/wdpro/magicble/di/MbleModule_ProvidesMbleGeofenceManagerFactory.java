package com.disney.wdpro.magicble.di;

import com.disney.wdpro.magicble.geofence.MbleGeofenceManager;
import com.disney.wdpro.magicble.geofence.MbleGeofenceManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvidesMbleGeofenceManagerFactory implements e<MbleGeofenceManager> {
    private final j<MbleGeofenceManagerImpl> implProvider;
    private final MbleModule module;

    private MbleModule_ProvidesMbleGeofenceManagerFactory(MbleModule mbleModule, j<MbleGeofenceManagerImpl> jVar) {
        this.module = mbleModule;
        this.implProvider = jVar;
    }

    public static MbleModule_ProvidesMbleGeofenceManagerFactory create(MbleModule mbleModule, j<MbleGeofenceManagerImpl> jVar) {
        return new MbleModule_ProvidesMbleGeofenceManagerFactory(mbleModule, jVar);
    }

    public static MbleGeofenceManager providesMbleGeofenceManager(MbleModule mbleModule, MbleGeofenceManagerImpl mbleGeofenceManagerImpl) {
        return (MbleGeofenceManager) i.e(mbleModule.providesMbleGeofenceManager(mbleGeofenceManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleGeofenceManager m28get() {
        return providesMbleGeofenceManager(this.module, (MbleGeofenceManagerImpl) this.implProvider.get());
    }
}
