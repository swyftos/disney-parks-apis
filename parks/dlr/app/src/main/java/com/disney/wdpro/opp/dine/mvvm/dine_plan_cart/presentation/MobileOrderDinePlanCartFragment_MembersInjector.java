package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragment_MembersInjector implements sk0.b<MobileOrderDinePlanCartFragment> {
    private final j<k<MobileOrderDinePlanCartViewModel>> viewModelFactoryProvider;

    private MobileOrderDinePlanCartFragment_MembersInjector(j<k<MobileOrderDinePlanCartViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderDinePlanCartFragment> create(j<k<MobileOrderDinePlanCartViewModel>> jVar) {
        return new MobileOrderDinePlanCartFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment, k<MobileOrderDinePlanCartViewModel> kVar) {
        mobileOrderDinePlanCartFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment) {
        injectViewModelFactory(mobileOrderDinePlanCartFragment, (k) this.viewModelFactoryProvider.get());
    }
}
