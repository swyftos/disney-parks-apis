package com.disney.wdpro.magicble.beacon;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.magicble.beacon.detector.MbleBeaconDetector;
import com.disney.wdpro.magicble.beacon.helper.MbleBeaconAdvertisingHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleBeaconNotifierImpl_Factory implements e<MbleBeaconNotifierImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MbleBeaconAdvertisingHelper> beaconAdvertisingHelperProvider;
    private final j<MbleBeaconDetector> beaconDetectorProvider;
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private MbleBeaconNotifierImpl_Factory(j<Context> jVar, j<AuthenticationManager> jVar2, j<MbleBeaconDetector> jVar3, j<MbleBeaconAdvertisingHelper> jVar4, j<x> jVar5) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.beaconDetectorProvider = jVar3;
        this.beaconAdvertisingHelperProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static MbleBeaconNotifierImpl_Factory create(j<Context> jVar, j<AuthenticationManager> jVar2, j<MbleBeaconDetector> jVar3, j<MbleBeaconAdvertisingHelper> jVar4, j<x> jVar5) {
        return new MbleBeaconNotifierImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MbleBeaconNotifierImpl newInstance(Context context, AuthenticationManager authenticationManager, MbleBeaconDetector mbleBeaconDetector, MbleBeaconAdvertisingHelper mbleBeaconAdvertisingHelper, x xVar) {
        return new MbleBeaconNotifierImpl(context, authenticationManager, mbleBeaconDetector, mbleBeaconAdvertisingHelper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleBeaconNotifierImpl m11get() {
        return newInstance((Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MbleBeaconDetector) this.beaconDetectorProvider.get(), (MbleBeaconAdvertisingHelper) this.beaconAdvertisingHelperProvider.get(), (x) this.timeProvider.get());
    }
}
