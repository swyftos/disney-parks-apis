package com.disney.wdpro.opp.dine.monitoring.menu_item;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderMenuItemEventRecorderImpl_Factory implements e<MobileOrderMenuItemEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderMenuItemEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderMenuItemEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        return new MobileOrderMenuItemEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderMenuItemEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar) {
        return new MobileOrderMenuItemEventRecorderImpl(mobileOrderEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuItemEventRecorderImpl m1299get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
