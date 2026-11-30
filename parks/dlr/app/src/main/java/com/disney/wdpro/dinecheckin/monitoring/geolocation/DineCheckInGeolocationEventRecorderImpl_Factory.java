package com.disney.wdpro.dinecheckin.monitoring.geolocation;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInGeolocationEventRecorderImpl_Factory implements e<DineCheckInGeolocationEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;
    private final j<DineCheckInEventRecorderResourceWrapper> resourceWrapperProvider;

    private DineCheckInGeolocationEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<f> jVar2, j<DineCheckInEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static DineCheckInGeolocationEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<f> jVar2, j<DineCheckInEventRecorderResourceWrapper> jVar3) {
        return new DineCheckInGeolocationEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DineCheckInGeolocationEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, f fVar, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        return new DineCheckInGeolocationEventRecorderImpl(dineCheckInEventRecorder, fVar, dineCheckInEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInGeolocationEventRecorderImpl m145get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get(), (DineCheckInEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}
