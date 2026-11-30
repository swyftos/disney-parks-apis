package com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInCancelWalkUpEventRecorderImpl_Factory implements e<DineCheckInCancelWalkUpEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;
    private final j<DineCheckInEventRecorderResourceWrapper> resourceWrapperProvider;

    private DineCheckInCancelWalkUpEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<f> jVar2, j<DineCheckInEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static DineCheckInCancelWalkUpEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<f> jVar2, j<DineCheckInEventRecorderResourceWrapper> jVar3) {
        return new DineCheckInCancelWalkUpEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DineCheckInCancelWalkUpEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, f fVar, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        return new DineCheckInCancelWalkUpEventRecorderImpl(dineCheckInEventRecorder, fVar, dineCheckInEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInCancelWalkUpEventRecorderImpl m143get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get(), (DineCheckInEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}
