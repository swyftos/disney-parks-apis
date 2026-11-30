package com.disney.wdpro.opp.dine.mvvm.product.presentation;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderProductFragment_MembersInjector implements sk0.b<MobileOrderProductFragment> {
    private final tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel>> viewModelFactoryBeverageProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel>> viewModelFactoryProductProvider;

    private MobileOrderProductFragment_MembersInjector(tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel>> jVar, tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel>> jVar2) {
        this.viewModelFactoryProductProvider = jVar;
        this.viewModelFactoryBeverageProvider = jVar2;
    }

    public static sk0.b<MobileOrderProductFragment> create(tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel>> jVar, tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel>> jVar2) {
        return new MobileOrderProductFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectViewModelFactoryBeverage(MobileOrderProductFragment mobileOrderProductFragment, com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel> kVar) {
        mobileOrderProductFragment.viewModelFactoryBeverage = kVar;
    }

    public static void injectViewModelFactoryProduct(MobileOrderProductFragment mobileOrderProductFragment, com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel> kVar) {
        mobileOrderProductFragment.viewModelFactoryProduct = kVar;
    }

    public void injectMembers(MobileOrderProductFragment mobileOrderProductFragment) {
        injectViewModelFactoryProduct(mobileOrderProductFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProductProvider.get());
        injectViewModelFactoryBeverage(mobileOrderProductFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryBeverageProvider.get());
    }
}
