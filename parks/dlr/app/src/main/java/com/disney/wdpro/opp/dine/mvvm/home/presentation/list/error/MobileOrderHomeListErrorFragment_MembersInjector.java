package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListErrorFragment_MembersInjector implements sk0.b<MobileOrderHomeListErrorFragment> {
    private final j<k<MobileOrderHomeListErrorFragmentViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeListErrorFragment_MembersInjector(j<k<MobileOrderHomeListErrorFragmentViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderHomeListErrorFragment> create(j<k<MobileOrderHomeListErrorFragmentViewModel>> jVar) {
        return new MobileOrderHomeListErrorFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderHomeListErrorFragment mobileOrderHomeListErrorFragment, k<MobileOrderHomeListErrorFragmentViewModel> kVar) {
        mobileOrderHomeListErrorFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeListErrorFragment mobileOrderHomeListErrorFragment) {
        injectViewModelFactory(mobileOrderHomeListErrorFragment, (k) this.viewModelFactoryProvider.get());
    }
}
