package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeFiltersFragment_MembersInjector implements im0.b<MobileOrderHomeFiltersFragment> {
    private final j<k<MobileOrderHomeFiltersViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeFiltersFragment_MembersInjector(j<k<MobileOrderHomeFiltersViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<MobileOrderHomeFiltersFragment> create(j<k<MobileOrderHomeFiltersViewModel>> jVar) {
        return new MobileOrderHomeFiltersFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment, k<MobileOrderHomeFiltersViewModel> kVar) {
        mobileOrderHomeFiltersFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment) {
        injectViewModelFactory(mobileOrderHomeFiltersFragment, (k) this.viewModelFactoryProvider.get());
    }
}
