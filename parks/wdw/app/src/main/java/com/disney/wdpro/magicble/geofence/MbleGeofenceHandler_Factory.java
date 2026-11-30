package com.disney.wdpro.magicble.geofence;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleGeofenceHandler_Factory implements e<MbleGeofenceHandler> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MbleConfigProvider> configProvider;
    private final j<Context> contextProvider;
    private final j<MbleCoreManager> mbleCoreManagerProvider;
    private final j<MbleLocalStorageManager> mbleLocalStorageManagerProvider;
    private final j<x> timeProvider;

    private MbleGeofenceHandler_Factory(j<MbleConfigProvider> jVar, j<Context> jVar2, j<MbleCoreManager> jVar3, j<x> jVar4, j<AuthenticationManager> jVar5, j<MbleLocalStorageManager> jVar6) {
        this.configProvider = jVar;
        this.contextProvider = jVar2;
        this.mbleCoreManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.mbleLocalStorageManagerProvider = jVar6;
    }

    public static MbleGeofenceHandler_Factory create(j<MbleConfigProvider> jVar, j<Context> jVar2, j<MbleCoreManager> jVar3, j<x> jVar4, j<AuthenticationManager> jVar5, j<MbleLocalStorageManager> jVar6) {
        return new MbleGeofenceHandler_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MbleGeofenceHandler newInstance(MbleConfigProvider mbleConfigProvider, Context context, MbleCoreManager mbleCoreManager, x xVar, AuthenticationManager authenticationManager, MbleLocalStorageManager mbleLocalStorageManager) {
        return new MbleGeofenceHandler(mbleConfigProvider, context, mbleCoreManager, xVar, authenticationManager, mbleLocalStorageManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleGeofenceHandler m31get() {
        return newInstance((MbleConfigProvider) this.configProvider.get(), (Context) this.contextProvider.get(), (MbleCoreManager) this.mbleCoreManagerProvider.get(), (x) this.timeProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MbleLocalStorageManager) this.mbleLocalStorageManagerProvider.get());
    }
}
