package com.disney.wdpro.opp.dine.monitoring.wasabi;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class WasabiFoodPodEventRecorderImpl_Factory implements e<WasabiFoodPodEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> eventRecorderProvider;

    private WasabiFoodPodEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        this.eventRecorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static WasabiFoodPodEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        return new WasabiFoodPodEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static WasabiFoodPodEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar) {
        return new WasabiFoodPodEventRecorderImpl(mobileOrderEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodEventRecorderImpl m1303get() {
        return newInstance((MobileOrderEventRecorder) this.eventRecorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
