package com.disney.wdpro.opp.dine.mvvm.webpage.presentation;

import com.disney.wdpro.fnb.commons.k;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderWebPageFragment_MembersInjector implements b<MobileOrderWebPageFragment> {
    private final j<k<MobileOrderWebPageViewModel>> viewModelFactoryProvider;

    private MobileOrderWebPageFragment_MembersInjector(j<k<MobileOrderWebPageViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static b<MobileOrderWebPageFragment> create(j<k<MobileOrderWebPageViewModel>> jVar) {
        return new MobileOrderWebPageFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderWebPageFragment mobileOrderWebPageFragment, k<MobileOrderWebPageViewModel> kVar) {
        mobileOrderWebPageFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderWebPageFragment mobileOrderWebPageFragment) {
        injectViewModelFactory(mobileOrderWebPageFragment, (k) this.viewModelFactoryProvider.get());
    }
}
