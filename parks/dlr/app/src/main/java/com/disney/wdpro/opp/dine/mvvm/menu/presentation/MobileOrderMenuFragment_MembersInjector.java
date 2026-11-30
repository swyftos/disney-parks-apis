package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMenuFragment_MembersInjector implements sk0.b<MobileOrderMenuFragment> {
    private final j<x> timeProvider;
    private final j<k<MobileOrderMenuViewModel>> viewModelFactoryMenuProvider;

    private MobileOrderMenuFragment_MembersInjector(j<k<MobileOrderMenuViewModel>> jVar, j<x> jVar2) {
        this.viewModelFactoryMenuProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static sk0.b<MobileOrderMenuFragment> create(j<k<MobileOrderMenuViewModel>> jVar, j<x> jVar2) {
        return new MobileOrderMenuFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectTime(MobileOrderMenuFragment mobileOrderMenuFragment, x xVar) {
        mobileOrderMenuFragment.time = xVar;
    }

    public static void injectViewModelFactoryMenu(MobileOrderMenuFragment mobileOrderMenuFragment, k<MobileOrderMenuViewModel> kVar) {
        mobileOrderMenuFragment.viewModelFactoryMenu = kVar;
    }

    public void injectMembers(MobileOrderMenuFragment mobileOrderMenuFragment) {
        injectViewModelFactoryMenu(mobileOrderMenuFragment, (k) this.viewModelFactoryMenuProvider.get());
        injectTime(mobileOrderMenuFragment, (x) this.timeProvider.get());
    }
}
