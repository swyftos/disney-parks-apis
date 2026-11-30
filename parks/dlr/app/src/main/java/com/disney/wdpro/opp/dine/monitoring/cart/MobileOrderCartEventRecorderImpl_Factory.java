package com.disney.wdpro.opp.dine.monitoring.cart;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderCartEventRecorderImpl_Factory implements e<MobileOrderCartEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderInventoryCheckEventRecorder> inventoryCheckEventRecorderProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderCartEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2, j<MobileOrderInventoryCheckEventRecorder> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.inventoryCheckEventRecorderProvider = jVar3;
    }

    public static MobileOrderCartEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2, j<MobileOrderInventoryCheckEventRecorder> jVar3) {
        return new MobileOrderCartEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderCartEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar, MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        return new MobileOrderCartEventRecorderImpl(mobileOrderEventRecorder, fVar, mobileOrderInventoryCheckEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartEventRecorderImpl m1294get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileOrderInventoryCheckEventRecorder) this.inventoryCheckEventRecorderProvider.get());
    }
}
