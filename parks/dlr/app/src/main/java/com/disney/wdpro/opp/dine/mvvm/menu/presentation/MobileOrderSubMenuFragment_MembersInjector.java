package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderSubMenuFragment_MembersInjector implements sk0.b<MobileOrderSubMenuFragment> {
    private final j<k<MobileOrderSubMenuViewModel>> viewModelFactorySubMenuProvider;

    private MobileOrderSubMenuFragment_MembersInjector(j<k<MobileOrderSubMenuViewModel>> jVar) {
        this.viewModelFactorySubMenuProvider = jVar;
    }

    public static sk0.b<MobileOrderSubMenuFragment> create(j<k<MobileOrderSubMenuViewModel>> jVar) {
        return new MobileOrderSubMenuFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactorySubMenu(MobileOrderSubMenuFragment mobileOrderSubMenuFragment, k<MobileOrderSubMenuViewModel> kVar) {
        mobileOrderSubMenuFragment.viewModelFactorySubMenu = kVar;
    }

    public void injectMembers(MobileOrderSubMenuFragment mobileOrderSubMenuFragment) {
        injectViewModelFactorySubMenu(mobileOrderSubMenuFragment, (k) this.viewModelFactorySubMenuProvider.get());
    }
}
