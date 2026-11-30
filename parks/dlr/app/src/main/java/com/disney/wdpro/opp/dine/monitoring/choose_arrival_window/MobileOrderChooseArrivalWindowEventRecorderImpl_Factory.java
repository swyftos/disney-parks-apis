package com.disney.wdpro.opp.dine.monitoring.choose_arrival_window;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderChooseArrivalWindowEventRecorderImpl_Factory implements e<MobileOrderChooseArrivalWindowEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderChooseArrivalWindowEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderChooseArrivalWindowEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        return new MobileOrderChooseArrivalWindowEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderChooseArrivalWindowEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar) {
        return new MobileOrderChooseArrivalWindowEventRecorderImpl(mobileOrderEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderChooseArrivalWindowEventRecorderImpl m1295get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
