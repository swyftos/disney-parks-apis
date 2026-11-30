package com.disney.wdpro.dinecheckin.monitoring.confirmation;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInConfirmationEventRecorderImpl_Factory implements e<DineCheckInConfirmationEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private DineCheckInConfirmationEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static DineCheckInConfirmationEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        return new DineCheckInConfirmationEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static DineCheckInConfirmationEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, f fVar) {
        return new DineCheckInConfirmationEventRecorderImpl(dineCheckInEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInConfirmationEventRecorderImpl m144get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
