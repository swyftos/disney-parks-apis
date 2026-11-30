package com.disney.wdpro.opp.dine.monitoring.locationDetails;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderLocationDetailsEventRecorderImpl_Factory implements e<MobileOrderLocationDetailsEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderLocationDetailsEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderLocationDetailsEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new MobileOrderLocationDetailsEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderLocationDetailsEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager) {
        return new MobileOrderLocationDetailsEventRecorderImpl(mobileOrderEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderLocationDetailsEventRecorderImpl m1297get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
