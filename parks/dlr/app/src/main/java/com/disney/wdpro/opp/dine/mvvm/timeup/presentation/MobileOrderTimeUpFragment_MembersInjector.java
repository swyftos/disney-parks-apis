package com.disney.wdpro.opp.dine.mvvm.timeup.presentation;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderTimeUpFragment_MembersInjector implements sk0.b<MobileOrderTimeUpFragment> {
    private final j<k<MobileOrderTimeUpViewModel>> viewModelFactoryProvider;

    private MobileOrderTimeUpFragment_MembersInjector(j<k<MobileOrderTimeUpViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderTimeUpFragment> create(j<k<MobileOrderTimeUpViewModel>> jVar) {
        return new MobileOrderTimeUpFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderTimeUpFragment mobileOrderTimeUpFragment, k<MobileOrderTimeUpViewModel> kVar) {
        mobileOrderTimeUpFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderTimeUpFragment mobileOrderTimeUpFragment) {
        injectViewModelFactory(mobileOrderTimeUpFragment, (k) this.viewModelFactoryProvider.get());
    }
}
