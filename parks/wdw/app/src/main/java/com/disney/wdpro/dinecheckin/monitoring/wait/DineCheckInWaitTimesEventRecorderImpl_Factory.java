package com.disney.wdpro.dinecheckin.monitoring.wait;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInWaitTimesEventRecorderImpl_Factory implements e<DineCheckInWaitTimesEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private DineCheckInWaitTimesEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static DineCheckInWaitTimesEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new DineCheckInWaitTimesEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static DineCheckInWaitTimesEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, AuthenticationManager authenticationManager) {
        return new DineCheckInWaitTimesEventRecorderImpl(dineCheckInEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInWaitTimesEventRecorderImpl m149get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
