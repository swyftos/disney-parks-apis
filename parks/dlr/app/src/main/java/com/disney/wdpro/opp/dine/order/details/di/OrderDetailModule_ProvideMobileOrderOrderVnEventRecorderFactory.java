package com.disney.wdpro.opp.dine.order.details.di;

import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OrderDetailModule_ProvideMobileOrderOrderVnEventRecorderFactory implements e<MobileOrderVnEventRecorder> {
    private final j<MobileOrderVnEventRecorderImpl> implProvider;
    private final OrderDetailModule module;

    private OrderDetailModule_ProvideMobileOrderOrderVnEventRecorderFactory(OrderDetailModule orderDetailModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        this.module = orderDetailModule;
        this.implProvider = jVar;
    }

    public static OrderDetailModule_ProvideMobileOrderOrderVnEventRecorderFactory create(OrderDetailModule orderDetailModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        return new OrderDetailModule_ProvideMobileOrderOrderVnEventRecorderFactory(orderDetailModule, jVar);
    }

    public static MobileOrderVnEventRecorder provideMobileOrderOrderVnEventRecorder(OrderDetailModule orderDetailModule, MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return (MobileOrderVnEventRecorder) i.e(orderDetailModule.provideMobileOrderOrderVnEventRecorder(mobileOrderVnEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderVnEventRecorder m366get() {
        return provideMobileOrderOrderVnEventRecorder(this.module, (MobileOrderVnEventRecorderImpl) this.implProvider.get());
    }
}
