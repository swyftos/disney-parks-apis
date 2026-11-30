package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import com.disney.wdpro.fnb.commons.k;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderSubMenuFragment_MembersInjector implements im0.b<MobileOrderSubMenuFragment> {
    private final j<k<MobileOrderSubMenuViewModel>> viewModelFactorySubMenuProvider;

    private MobileOrderSubMenuFragment_MembersInjector(j<k<MobileOrderSubMenuViewModel>> jVar) {
        this.viewModelFactorySubMenuProvider = jVar;
    }

    public static im0.b<MobileOrderSubMenuFragment> create(j<k<MobileOrderSubMenuViewModel>> jVar) {
        return new MobileOrderSubMenuFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactorySubMenu(MobileOrderSubMenuFragment mobileOrderSubMenuFragment, k<MobileOrderSubMenuViewModel> kVar) {
        mobileOrderSubMenuFragment.viewModelFactorySubMenu = kVar;
    }

    public void injectMembers(MobileOrderSubMenuFragment mobileOrderSubMenuFragment) {
        injectViewModelFactorySubMenu(mobileOrderSubMenuFragment, (k) this.viewModelFactorySubMenuProvider.get());
    }
}
