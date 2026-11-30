package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderMyOrdersFragment_MembersInjector implements im0.b<MobileOrderMyOrdersFragment> {
    private final j<k<MobileOrderMyOrdersViewModel>> viewModelFactoryProvider;

    private MobileOrderMyOrdersFragment_MembersInjector(j<k<MobileOrderMyOrdersViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<MobileOrderMyOrdersFragment> create(j<k<MobileOrderMyOrdersViewModel>> jVar) {
        return new MobileOrderMyOrdersFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderMyOrdersFragment mobileOrderMyOrdersFragment, k<MobileOrderMyOrdersViewModel> kVar) {
        mobileOrderMyOrdersFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderMyOrdersFragment mobileOrderMyOrdersFragment) {
        injectViewModelFactory(mobileOrderMyOrdersFragment, (k) this.viewModelFactoryProvider.get());
    }
}
