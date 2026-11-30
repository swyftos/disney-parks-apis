package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalyticsImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartAnalyticsFactory implements e<MobileOrderDinePlanCartAnalytics> {
    private final j<MobileOrderDinePlanCartAnalyticsImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartAnalyticsFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartAnalyticsImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartAnalyticsFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartAnalyticsImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartAnalyticsFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderDinePlanCartAnalytics provideDinePlanCartAnalytics(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderDinePlanCartAnalyticsImpl mobileOrderDinePlanCartAnalyticsImpl) {
        return (MobileOrderDinePlanCartAnalytics) i.e(mobileOrderDinePlanCartFragmentModule.provideDinePlanCartAnalytics(mobileOrderDinePlanCartAnalyticsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartAnalytics m129get() {
        return provideDinePlanCartAnalytics(this.module, (MobileOrderDinePlanCartAnalyticsImpl) this.implProvider.get());
    }
}
