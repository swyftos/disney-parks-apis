package com.disney.wdpro.opp.dine.monitoring.choose_arrival_window;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderChooseArrivalWindowEventRecorderImpl_Factory implements e<MobileOrderChooseArrivalWindowEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderChooseArrivalWindowEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderChooseArrivalWindowEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new MobileOrderChooseArrivalWindowEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderChooseArrivalWindowEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager) {
        return new MobileOrderChooseArrivalWindowEventRecorderImpl(mobileOrderEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderChooseArrivalWindowEventRecorderImpl m1295get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
