package com.disney.wdpro.magicble.geofence;

import android.content.Context;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleGeofenceManagerImpl_Factory implements e<MbleGeofenceManagerImpl> {
    private final j<MbleConfigProvider> configProvider;
    private final j<Context> contextProvider;

    private MbleGeofenceManagerImpl_Factory(j<Context> jVar, j<MbleConfigProvider> jVar2) {
        this.contextProvider = jVar;
        this.configProvider = jVar2;
    }

    public static MbleGeofenceManagerImpl_Factory create(j<Context> jVar, j<MbleConfigProvider> jVar2) {
        return new MbleGeofenceManagerImpl_Factory(jVar, jVar2);
    }

    public static MbleGeofenceManagerImpl newInstance(Context context, MbleConfigProvider mbleConfigProvider) {
        return new MbleGeofenceManagerImpl(context, mbleConfigProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleGeofenceManagerImpl m32get() {
        return newInstance((Context) this.contextProvider.get(), (MbleConfigProvider) this.configProvider.get());
    }
}
