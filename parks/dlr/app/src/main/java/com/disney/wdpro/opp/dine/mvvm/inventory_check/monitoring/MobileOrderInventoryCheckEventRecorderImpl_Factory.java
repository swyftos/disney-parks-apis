package com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderInventoryCheckEventRecorderImpl_Factory implements e<MobileOrderInventoryCheckEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderInventoryCheckEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileOrderInventoryCheckEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2) {
        return new MobileOrderInventoryCheckEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderInventoryCheckEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar) {
        return new MobileOrderInventoryCheckEventRecorderImpl(mobileOrderEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderInventoryCheckEventRecorderImpl m198get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
