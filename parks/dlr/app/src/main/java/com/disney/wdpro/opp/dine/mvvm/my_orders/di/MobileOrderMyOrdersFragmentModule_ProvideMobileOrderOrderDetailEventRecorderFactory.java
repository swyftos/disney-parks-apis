package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideMobileOrderOrderDetailEventRecorderFactory implements e<MobileOrderOrderDetailEventRecorder> {
    private final j<MobileOrderOrderDetailEventRecorderImpl> implProvider;
    private final MobileOrderMyOrdersFragmentModule module;

    private MobileOrderMyOrdersFragmentModule_ProvideMobileOrderOrderDetailEventRecorderFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<MobileOrderOrderDetailEventRecorderImpl> jVar) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideMobileOrderOrderDetailEventRecorderFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<MobileOrderOrderDetailEventRecorderImpl> jVar) {
        return new MobileOrderMyOrdersFragmentModule_ProvideMobileOrderOrderDetailEventRecorderFactory(mobileOrderMyOrdersFragmentModule, jVar);
    }

    public static MobileOrderOrderDetailEventRecorder provideMobileOrderOrderDetailEventRecorder(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl) {
        return (MobileOrderOrderDetailEventRecorder) i.e(mobileOrderMyOrdersFragmentModule.provideMobileOrderOrderDetailEventRecorder(mobileOrderOrderDetailEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrderDetailEventRecorder m234get() {
        return provideMobileOrderOrderDetailEventRecorder(this.module, (MobileOrderOrderDetailEventRecorderImpl) this.implProvider.get());
    }
}
