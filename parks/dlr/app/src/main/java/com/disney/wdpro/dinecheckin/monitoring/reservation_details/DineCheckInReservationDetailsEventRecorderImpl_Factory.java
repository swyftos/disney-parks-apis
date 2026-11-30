package com.disney.wdpro.dinecheckin.monitoring.reservation_details;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInReservationDetailsEventRecorderImpl_Factory implements e<DineCheckInReservationDetailsEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;

    private DineCheckInReservationDetailsEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static DineCheckInReservationDetailsEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<f> jVar2) {
        return new DineCheckInReservationDetailsEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static DineCheckInReservationDetailsEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, f fVar) {
        return new DineCheckInReservationDetailsEventRecorderImpl(dineCheckInEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInReservationDetailsEventRecorderImpl m148get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
