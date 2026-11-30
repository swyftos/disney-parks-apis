package com.disney.wdpro.opp.dine.monitoring.order_summary;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderOrderSummaryEventRecorderImpl_Factory implements e<MobileOrderOrderSummaryEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileOrderEventRecorder> eventRecorderProvider;
    private final j<MobileOrderInventoryCheckEventRecorder> inventoryCheckEventRecorderProvider;

    private MobileOrderOrderSummaryEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<f> jVar2, j<MobileOrderInventoryCheckEventRecorder> jVar3) {
        this.eventRecorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.inventoryCheckEventRecorderProvider = jVar3;
    }

    public static MobileOrderOrderSummaryEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<f> jVar2, j<MobileOrderInventoryCheckEventRecorder> jVar3) {
        return new MobileOrderOrderSummaryEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderOrderSummaryEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, f fVar, MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        return new MobileOrderOrderSummaryEventRecorderImpl(mobileOrderEventRecorder, fVar, mobileOrderInventoryCheckEventRecorder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrderSummaryEventRecorderImpl m1301get() {
        return newInstance((MobileOrderEventRecorder) this.eventRecorderProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileOrderInventoryCheckEventRecorder) this.inventoryCheckEventRecorderProvider.get());
    }
}
