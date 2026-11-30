package com.disney.wdpro.opp.dine.mvvm.promo.presentation;

import com.disney.wdpro.fnb.commons.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsFragment_MembersInjector implements sk0.b<MobileOrderPromotionsFragment> {
    private final j<k<MobileOrderPromotionsViewModel>> viewModelFactoryProvider;

    private MobileOrderPromotionsFragment_MembersInjector(j<k<MobileOrderPromotionsViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<MobileOrderPromotionsFragment> create(j<k<MobileOrderPromotionsViewModel>> jVar) {
        return new MobileOrderPromotionsFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderPromotionsFragment mobileOrderPromotionsFragment, k<MobileOrderPromotionsViewModel> kVar) {
        mobileOrderPromotionsFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderPromotionsFragment mobileOrderPromotionsFragment) {
        injectViewModelFactory(mobileOrderPromotionsFragment, (k) this.viewModelFactoryProvider.get());
    }
}
