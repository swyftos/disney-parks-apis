package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jm0.e;
import jm0.i;
import jm0.j;
import zp.c;

/* JADX INFO: loaded from: classes15.dex */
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
