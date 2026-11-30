package com.disney.wdpro.dinecheckin.monitoring.confirmation;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInConfirmationEventRecorderImpl_Factory implements e<DineCheckInConfirmationEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private DineCheckInConfirmationEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static DineCheckInConfirmationEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new DineCheckInConfirmationEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static DineCheckInConfirmationEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, AuthenticationManager authenticationManager) {
        return new DineCheckInConfirmationEventRecorderImpl(dineCheckInEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInConfirmationEventRecorderImpl m144get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
