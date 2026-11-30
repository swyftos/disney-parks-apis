package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderChangeArrivalWindowFragment_MembersInjector implements sk0.b<MobileOrderChangeArrivalWindowFragment> {
    private final j<k<MobileOrderChangeArrivalWindowViewModel>> viewModelFactoryProvider;

    private MobileOrderChangeArrivalWindowFragment_MembersInjector(j<k<MobileOrderChangeArrivalWindowViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderChangeArrivalWindowFragment> create(j<k<MobileOrderChangeArrivalWindowViewModel>> jVar) {
        return new MobileOrderChangeArrivalWindowFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment, k<MobileOrderChangeArrivalWindowViewModel> kVar) {
        mobileOrderChangeArrivalWindowFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment) {
        injectViewModelFactory(mobileOrderChangeArrivalWindowFragment, (k) this.viewModelFactoryProvider.get());
    }
}
