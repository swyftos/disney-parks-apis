package com.disney.wdpro.opp.dine.monitoring.wasabi;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class WasabiFoodPodEventRecorderImpl_Factory implements e<WasabiFoodPodEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> eventRecorderProvider;

    private WasabiFoodPodEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.eventRecorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static WasabiFoodPodEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new WasabiFoodPodEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static WasabiFoodPodEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager) {
        return new WasabiFoodPodEventRecorderImpl(mobileOrderEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodEventRecorderImpl m1303get() {
        return newInstance((MobileOrderEventRecorder) this.eventRecorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
