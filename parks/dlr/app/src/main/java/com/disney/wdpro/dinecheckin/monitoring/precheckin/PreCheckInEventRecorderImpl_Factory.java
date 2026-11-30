package com.disney.wdpro.dinecheckin.monitoring.precheckin;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInEventRecorderImpl_Factory implements e<PreCheckInEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private PreCheckInEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static PreCheckInEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        return new PreCheckInEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static PreCheckInEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, f fVar) {
        return new PreCheckInEventRecorderImpl(dineCheckInEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreCheckInEventRecorderImpl m147get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
