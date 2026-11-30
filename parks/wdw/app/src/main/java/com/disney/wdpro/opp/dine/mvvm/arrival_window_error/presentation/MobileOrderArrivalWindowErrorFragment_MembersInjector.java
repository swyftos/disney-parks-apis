package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderArrivalWindowErrorFragment_MembersInjector implements im0.b<MobileOrderArrivalWindowErrorFragment> {
    private final j<k<MobileOrderArrivalWindowErrorViewModel>> viewModelFactoryProvider;

    private MobileOrderArrivalWindowErrorFragment_MembersInjector(j<k<MobileOrderArrivalWindowErrorViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<MobileOrderArrivalWindowErrorFragment> create(j<k<MobileOrderArrivalWindowErrorViewModel>> jVar) {
        return new MobileOrderArrivalWindowErrorFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment, k<MobileOrderArrivalWindowErrorViewModel> kVar) {
        mobileOrderArrivalWindowErrorFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderArrivalWindowErrorFragment mobileOrderArrivalWindowErrorFragment) {
        injectViewModelFactory(mobileOrderArrivalWindowErrorFragment, (k) this.viewModelFactoryProvider.get());
    }
}
