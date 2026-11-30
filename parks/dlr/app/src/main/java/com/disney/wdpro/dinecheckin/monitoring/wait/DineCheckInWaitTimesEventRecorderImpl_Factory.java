package com.disney.wdpro.dinecheckin.monitoring.wait;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWaitTimesEventRecorderImpl_Factory implements e<DineCheckInWaitTimesEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private DineCheckInWaitTimesEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static DineCheckInWaitTimesEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        return new DineCheckInWaitTimesEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static DineCheckInWaitTimesEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, f fVar) {
        return new DineCheckInWaitTimesEventRecorderImpl(dineCheckInEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInWaitTimesEventRecorderImpl m149get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
