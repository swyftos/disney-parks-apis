package com.disney.wdpro.opp.dine.mvvm.cart.presentation;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderCartFragment_MembersInjector implements im0.b<MobileOrderCartFragment> {
    private final jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel>> viewModelFactoryProvider;

    private MobileOrderCartFragment_MembersInjector(jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<MobileOrderCartFragment> create(jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel>> jVar) {
        return new MobileOrderCartFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderCartFragment mobileOrderCartFragment, com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel> kVar) {
        mobileOrderCartFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderCartFragment mobileOrderCartFragment) {
        injectViewModelFactory(mobileOrderCartFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
