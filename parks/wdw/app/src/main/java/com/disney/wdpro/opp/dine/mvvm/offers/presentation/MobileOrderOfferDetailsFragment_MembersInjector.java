package com.disney.wdpro.opp.dine.mvvm.offers.presentation;

import com.disney.wdpro.fnb.commons.k;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderOfferDetailsFragment_MembersInjector implements b<MobileOrderOfferDetailsFragment> {
    private final j<k<MobileOrderOfferDetailsViewModel>> viewModelFactoryProvider;

    private MobileOrderOfferDetailsFragment_MembersInjector(j<k<MobileOrderOfferDetailsViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static b<MobileOrderOfferDetailsFragment> create(j<k<MobileOrderOfferDetailsViewModel>> jVar) {
        return new MobileOrderOfferDetailsFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(MobileOrderOfferDetailsFragment mobileOrderOfferDetailsFragment, k<MobileOrderOfferDetailsViewModel> kVar) {
        mobileOrderOfferDetailsFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderOfferDetailsFragment mobileOrderOfferDetailsFragment) {
        injectViewModelFactory(mobileOrderOfferDetailsFragment, (k) this.viewModelFactoryProvider.get());
    }
}
