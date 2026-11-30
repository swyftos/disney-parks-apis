package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListErrorFragmentViewModel_Factory implements e<MobileOrderHomeListErrorFragmentViewModel> {
    private final j<MobileOrderCopyProvider> copyProvider;

    private MobileOrderHomeListErrorFragmentViewModel_Factory(j<MobileOrderCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static MobileOrderHomeListErrorFragmentViewModel_Factory create(j<MobileOrderCopyProvider> jVar) {
        return new MobileOrderHomeListErrorFragmentViewModel_Factory(jVar);
    }

    public static MobileOrderHomeListErrorFragmentViewModel newInstance(MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderHomeListErrorFragmentViewModel(mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListErrorFragmentViewModel m176get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get());
    }
}
