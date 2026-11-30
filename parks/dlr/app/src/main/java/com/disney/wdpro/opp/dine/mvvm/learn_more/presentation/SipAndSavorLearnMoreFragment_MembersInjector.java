package com.disney.wdpro.opp.dine.mvvm.learn_more.presentation;

import com.disney.wdpro.fnb.commons.k;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class SipAndSavorLearnMoreFragment_MembersInjector implements b<SipAndSavorLearnMoreFragment> {
    private final j<k<SipAndSavorLearnMoreViewModel>> viewModelFactoryProvider;

    private SipAndSavorLearnMoreFragment_MembersInjector(j<k<SipAndSavorLearnMoreViewModel>> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static b<SipAndSavorLearnMoreFragment> create(j<k<SipAndSavorLearnMoreViewModel>> jVar) {
        return new SipAndSavorLearnMoreFragment_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(SipAndSavorLearnMoreFragment sipAndSavorLearnMoreFragment, k<SipAndSavorLearnMoreViewModel> kVar) {
        sipAndSavorLearnMoreFragment.viewModelFactory = kVar;
    }

    public void injectMembers(SipAndSavorLearnMoreFragment sipAndSavorLearnMoreFragment) {
        injectViewModelFactory(sipAndSavorLearnMoreFragment, (k) this.viewModelFactoryProvider.get());
    }
}
