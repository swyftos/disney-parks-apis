package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory implements e<MobileOrderCartEventRecorder> {
    private final j<MobileOrderCartEventRecorderImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderCartEventRecorderImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderCartEventRecorderImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideMobileOrderCartEventRecorderFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderCartEventRecorder provideMobileOrderCartEventRecorder(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderCartEventRecorderImpl mobileOrderCartEventRecorderImpl) {
        return (MobileOrderCartEventRecorder) i.e(mobileOrderDinePlanCartFragmentModule.provideMobileOrderCartEventRecorder(mobileOrderCartEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCartEventRecorder m135get() {
        return provideMobileOrderCartEventRecorder(this.module, (MobileOrderCartEventRecorderImpl) this.implProvider.get());
    }
}
