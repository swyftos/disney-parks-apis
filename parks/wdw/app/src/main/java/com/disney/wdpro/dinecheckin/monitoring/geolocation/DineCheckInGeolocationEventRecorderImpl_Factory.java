package com.disney.wdpro.dinecheckin.monitoring.geolocation;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInGeolocationEventRecorderImpl_Factory implements e<DineCheckInGeolocationEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineCheckInEventRecorder> recorderProvider;
    private final j<DineCheckInEventRecorderResourceWrapper> resourceWrapperProvider;

    private DineCheckInGeolocationEventRecorderImpl_Factory(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2, j<DineCheckInEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static DineCheckInGeolocationEventRecorderImpl_Factory create(j<DineCheckInEventRecorder> jVar, j<AuthenticationManager> jVar2, j<DineCheckInEventRecorderResourceWrapper> jVar3) {
        return new DineCheckInGeolocationEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DineCheckInGeolocationEventRecorderImpl newInstance(DineCheckInEventRecorder dineCheckInEventRecorder, AuthenticationManager authenticationManager, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        return new DineCheckInGeolocationEventRecorderImpl(dineCheckInEventRecorder, authenticationManager, dineCheckInEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInGeolocationEventRecorderImpl m145get() {
        return newInstance((DineCheckInEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (DineCheckInEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}
