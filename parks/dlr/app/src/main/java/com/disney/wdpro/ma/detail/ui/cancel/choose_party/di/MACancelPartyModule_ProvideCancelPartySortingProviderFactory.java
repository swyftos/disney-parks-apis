package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MACancelPartyModule_ProvideCancelPartySortingProviderFactory implements e<MAGuestPriorityMapSortingProvider> {
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideCancelPartySortingProviderFactory(MACancelPartyModule mACancelPartyModule) {
        this.module = mACancelPartyModule;
    }

    public static MACancelPartyModule_ProvideCancelPartySortingProviderFactory create(MACancelPartyModule mACancelPartyModule) {
        return new MACancelPartyModule_ProvideCancelPartySortingProviderFactory(mACancelPartyModule);
    }

    public static MAGuestPriorityMapSortingProvider provideCancelPartySortingProvider(MACancelPartyModule mACancelPartyModule) {
        return (MAGuestPriorityMapSortingProvider) i.e(mACancelPartyModule.provideCancelPartySortingProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGuestPriorityMapSortingProvider m41get() {
        return provideCancelPartySortingProvider(this.module);
    }
}
