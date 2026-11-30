package com.disney.wdpro.dinecheckin.monitoring.reservation_details;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInReservationDetailsEventRecorderImpl_Factory implements e<DineCheckInReservationDetailsEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private DineCheckInReservationDetailsEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static DineCheckInReservationDetailsEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new DineCheckInReservationDetailsEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static DineCheckInReservationDetailsEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, AuthenticationManager authenticationManager) {
        return new DineCheckInReservationDetailsEventRecorderImpl(dineCheckInEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInReservationDetailsEventRecorderImpl m148get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
