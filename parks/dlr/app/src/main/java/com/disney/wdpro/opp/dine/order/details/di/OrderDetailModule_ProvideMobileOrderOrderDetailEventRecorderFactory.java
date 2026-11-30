package com.disney.wdpro.opp.dine.order.details.di;

import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OrderDetailModule_ProvideMobileOrderOrderDetailEventRecorderFactory implements e<MobileOrderOrderDetailEventRecorder> {
    private final j<MobileOrderOrderDetailEventRecorderImpl> implProvider;
    private final OrderDetailModule module;

    private OrderDetailModule_ProvideMobileOrderOrderDetailEventRecorderFactory(OrderDetailModule orderDetailModule, j<MobileOrderOrderDetailEventRecorderImpl> jVar) {
        this.module = orderDetailModule;
        this.implProvider = jVar;
    }

    public static OrderDetailModule_ProvideMobileOrderOrderDetailEventRecorderFactory create(OrderDetailModule orderDetailModule, j<MobileOrderOrderDetailEventRecorderImpl> jVar) {
        return new OrderDetailModule_ProvideMobileOrderOrderDetailEventRecorderFactory(orderDetailModule, jVar);
    }

    public static MobileOrderOrderDetailEventRecorder provideMobileOrderOrderDetailEventRecorder(OrderDetailModule orderDetailModule, MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl) {
        return (MobileOrderOrderDetailEventRecorder) i.e(orderDetailModule.provideMobileOrderOrderDetailEventRecorder(mobileOrderOrderDetailEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrderDetailEventRecorder m365get() {
        return provideMobileOrderOrderDetailEventRecorder(this.module, (MobileOrderOrderDetailEventRecorderImpl) this.implProvider.get());
    }
}
