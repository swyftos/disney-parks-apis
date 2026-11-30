package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeFiltersFragment_MembersInjector implements sk0.b<MobileOrderHomeFiltersFragment> {
    private final j<k<MobileOrderHomeFiltersViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeFiltersFragment_MembersInjector(j<k<MobileOrderHomeFiltersViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderHomeFiltersFragment> create(j<k<MobileOrderHomeFiltersViewModel>> jVar) {
        return new MobileOrderHomeFiltersFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment, k<MobileOrderHomeFiltersViewModel> kVar) {
        mobileOrderHomeFiltersFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment) {
        injectViewModelFactory(mobileOrderHomeFiltersFragment, (k) this.viewModelFactoryProvider.get());
    }
}
