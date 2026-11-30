package com.disney.wdpro.opp.dine.mvvm.balance.presentation;

import com.disney.wdpro.fnb.commons.k;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanBalanceFragment_MembersInjector implements b<MobileOrderDinePlanBalanceFragment> {
    private final j<k<MobileOrderDinePlanBalanceViewModel>> viewModelFactoryProvider;

    private MobileOrderDinePlanBalanceFragment_MembersInjector(j<k<MobileOrderDinePlanBalanceViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static b<MobileOrderDinePlanBalanceFragment> create(j<k<MobileOrderDinePlanBalanceViewModel>> jVar) {
        return new MobileOrderDinePlanBalanceFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderDinePlanBalanceFragment mobileOrderDinePlanBalanceFragment, k<MobileOrderDinePlanBalanceViewModel> kVar) {
        mobileOrderDinePlanBalanceFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderDinePlanBalanceFragment mobileOrderDinePlanBalanceFragment) {
        injectViewModelFactory(mobileOrderDinePlanBalanceFragment, (k) this.viewModelFactoryProvider.get());
    }
}
