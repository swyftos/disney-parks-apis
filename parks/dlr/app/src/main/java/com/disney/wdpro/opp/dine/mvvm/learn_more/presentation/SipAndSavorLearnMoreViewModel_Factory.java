package com.disney.wdpro.opp.dine.mvvm.learn_more.presentation;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class SipAndSavorLearnMoreViewModel_Factory implements e<SipAndSavorLearnMoreViewModel> {
    private final j<MobileOrderCopyProvider> copyProvider;

    private SipAndSavorLearnMoreViewModel_Factory(j<MobileOrderCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static SipAndSavorLearnMoreViewModel_Factory create(j<MobileOrderCopyProvider> jVar) {
        return new SipAndSavorLearnMoreViewModel_Factory(jVar);
    }

    public static SipAndSavorLearnMoreViewModel newInstance(MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new SipAndSavorLearnMoreViewModel(mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SipAndSavorLearnMoreViewModel m199get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get());
    }
}
