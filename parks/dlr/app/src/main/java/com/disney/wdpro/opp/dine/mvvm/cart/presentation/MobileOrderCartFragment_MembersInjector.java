package com.disney.wdpro.opp.dine.mvvm.cart.presentation;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragment_MembersInjector implements sk0.b<MobileOrderCartFragment> {
    private final tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel>> viewModelFactoryProvider;

    private MobileOrderCartFragment_MembersInjector(tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderCartFragment> create(tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel>> jVar) {
        return new MobileOrderCartFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderCartFragment mobileOrderCartFragment, com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel> kVar) {
        mobileOrderCartFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderCartFragment mobileOrderCartFragment) {
        injectViewModelFactory(mobileOrderCartFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
