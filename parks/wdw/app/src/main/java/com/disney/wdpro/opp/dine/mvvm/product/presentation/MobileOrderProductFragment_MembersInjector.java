package com.disney.wdpro.opp.dine.mvvm.product.presentation;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderProductFragment_MembersInjector implements im0.b<MobileOrderProductFragment> {
    private final jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel>> viewModelFactoryBeverageProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel>> viewModelFactoryProductProvider;

    private MobileOrderProductFragment_MembersInjector(jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel>> jVar, jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel>> jVar2) {
        this.viewModelFactoryProductProvider = jVar;
        this.viewModelFactoryBeverageProvider = jVar2;
    }

    public static im0.b<MobileOrderProductFragment> create(jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderProductViewModel>> jVar, jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderBeverageProductViewModel>> jVar2) {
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
