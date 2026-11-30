package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEventsImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartEventsFactory implements e<MobileOrderDinePlanCartEvents> {
    private final j<MobileOrderDinePlanCartEventsImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartEventsFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartEventsImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartEventsFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<MobileOrderDinePlanCartEventsImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideDinePlanCartEventsFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static MobileOrderDinePlanCartEvents provideDinePlanCartEvents(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, MobileOrderDinePlanCartEventsImpl mobileOrderDinePlanCartEventsImpl) {
        return (MobileOrderDinePlanCartEvents) i.e(mobileOrderDinePlanCartFragmentModule.provideDinePlanCartEvents(mobileOrderDinePlanCartEventsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartEvents m130get() {
        return provideDinePlanCartEvents(this.module, (MobileOrderDinePlanCartEventsImpl) this.implProvider.get());
    }
}
