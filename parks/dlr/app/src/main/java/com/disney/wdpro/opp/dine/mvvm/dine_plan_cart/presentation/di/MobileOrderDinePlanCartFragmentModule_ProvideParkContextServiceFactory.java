package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideParkContextServiceFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<ParkContextServiceImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideParkContextServiceFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<ParkContextServiceImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideParkContextServiceFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static c provideParkContextService(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(mobileOrderDinePlanCartFragmentModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
