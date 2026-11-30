package com.disney.wdpro.ma.orion.ui.pam_party_model;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragment_MembersInjector implements sk0.b<PamPurchasedPartyModalFragment> {
    private final j<MAViewModelFactory<PamPurchasedPartyModalViewModel>> viewModelFactoryProvider;

    private PamPurchasedPartyModalFragment_MembersInjector(j<MAViewModelFactory<PamPurchasedPartyModalViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<PamPurchasedPartyModalFragment> create(j<MAViewModelFactory<PamPurchasedPartyModalViewModel>> jVar) {
        return new PamPurchasedPartyModalFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(PamPurchasedPartyModalFragment pamPurchasedPartyModalFragment, MAViewModelFactory<PamPurchasedPartyModalViewModel> mAViewModelFactory) {
        pamPurchasedPartyModalFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(PamPurchasedPartyModalFragment pamPurchasedPartyModalFragment) {
        injectViewModelFactory(pamPurchasedPartyModalFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
