package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di;

import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderChangeArrivalWindowModule_ProvideMobileOrderOrderDetailEventRecorderFactory implements e<MobileOrderOrderDetailEventRecorder> {
    private final j<MobileOrderOrderDetailEventRecorderImpl> implProvider;
    private final MobileOrderChangeArrivalWindowModule module;

    private MobileOrderChangeArrivalWindowModule_ProvideMobileOrderOrderDetailEventRecorderFactory(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<MobileOrderOrderDetailEventRecorderImpl> jVar) {
        this.module = mobileOrderChangeArrivalWindowModule;
        this.implProvider = jVar;
    }

    public static MobileOrderChangeArrivalWindowModule_ProvideMobileOrderOrderDetailEventRecorderFactory create(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<MobileOrderOrderDetailEventRecorderImpl> jVar) {
        return new MobileOrderChangeArrivalWindowModule_ProvideMobileOrderOrderDetailEventRecorderFactory(mobileOrderChangeArrivalWindowModule, jVar);
    }

    public static MobileOrderOrderDetailEventRecorder provideMobileOrderOrderDetailEventRecorder(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl) {
        return (MobileOrderOrderDetailEventRecorder) i.e(mobileOrderChangeArrivalWindowModule.provideMobileOrderOrderDetailEventRecorder(mobileOrderOrderDetailEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrderDetailEventRecorder m78get() {
        return provideMobileOrderOrderDetailEventRecorder(this.module, (MobileOrderOrderDetailEventRecorderImpl) this.implProvider.get());
    }
}
