package com.disney.wdpro.opp.dine.mvvm.timeup.presentation;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderTimeUpFragment_MembersInjector implements im0.b<MobileOrderTimeUpFragment> {
    private final j<k<MobileOrderTimeUpViewModel>> viewModelFactoryProvider;

    private MobileOrderTimeUpFragment_MembersInjector(j<k<MobileOrderTimeUpViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<MobileOrderTimeUpFragment> create(j<k<MobileOrderTimeUpViewModel>> jVar) {
        return new MobileOrderTimeUpFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderTimeUpFragment mobileOrderTimeUpFragment, k<MobileOrderTimeUpViewModel> kVar) {
        mobileOrderTimeUpFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderTimeUpFragment mobileOrderTimeUpFragment) {
        injectViewModelFactory(mobileOrderTimeUpFragment, (k) this.viewModelFactoryProvider.get());
    }
}
