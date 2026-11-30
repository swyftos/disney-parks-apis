package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderArrivalWindowErrorFragment_MembersInjector implements sk0.b<MobileOrderArrivalWindowErrorFragment> {
    private final j<k<MobileOrderArrivalWindowErrorViewModel>> viewModelFactoryProvider;

    private MobileOrderArrivalWindowErrorFragment_MembersInjector(j<k<MobileOrderArrivalWindowErrorViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderArrivalWindowErrorFragment> create(j<k<MobileOrderArrivalWindowErrorViewModel>> jVar) {
        return new MobileOrderArrivalWindowErrorFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment, k<MobileOrderArrivalWindowErrorViewModel> kVar) {
        mobileOrderArrivalWindowErrorFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment) {
        injectViewModelFactory(mobileOrderArrivalWindowErrorFragment, (k) this.viewModelFactoryProvider.get());
    }
}
