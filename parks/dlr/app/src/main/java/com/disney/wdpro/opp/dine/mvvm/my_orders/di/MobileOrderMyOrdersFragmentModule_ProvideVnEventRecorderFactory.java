package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideVnEventRecorderFactory implements e<MobileOrderVnEventRecorder> {
    private final j<MobileOrderVnEventRecorderImpl> implProvider;
    private final MobileOrderMyOrdersFragmentModule module;

    private MobileOrderMyOrdersFragmentModule_ProvideVnEventRecorderFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideVnEventRecorderFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<MobileOrderVnEventRecorderImpl> jVar) {
        return new MobileOrderMyOrdersFragmentModule_ProvideVnEventRecorderFactory(mobileOrderMyOrdersFragmentModule, jVar);
    }

    public static MobileOrderVnEventRecorder provideVnEventRecorder(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return (MobileOrderVnEventRecorder) i.e(mobileOrderMyOrdersFragmentModule.provideVnEventRecorder(mobileOrderVnEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderVnEventRecorder m238get() {
        return provideVnEventRecorder(this.module, (MobileOrderVnEventRecorderImpl) this.implProvider.get());
    }
}
