package com.disney.wdpro.opp.dine.monitoring.menu;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderMenuEventRecorderImpl_Factory implements e<MobileOrderMenuEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderMenuEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderMenuEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        return new MobileOrderMenuEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderMenuEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar) {
        return new MobileOrderMenuEventRecorderImpl(mobileOrderEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuEventRecorderImpl m1298get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
