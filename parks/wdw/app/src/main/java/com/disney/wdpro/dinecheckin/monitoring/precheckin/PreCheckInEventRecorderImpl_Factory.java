package com.disney.wdpro.dinecheckin.monitoring.precheckin;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class PreCheckInEventRecorderImpl_Factory implements e<PreCheckInEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private PreCheckInEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static PreCheckInEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new PreCheckInEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static PreCheckInEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, AuthenticationManager authenticationManager) {
        return new PreCheckInEventRecorderImpl(dineCheckInEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreCheckInEventRecorderImpl m147get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
