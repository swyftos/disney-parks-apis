package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideSortingProviderFactory implements e<MAGuestPriorityMapSortingProvider> {
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvideSortingProviderFactory(DasCancelPartyModule dasCancelPartyModule) {
        this.module = dasCancelPartyModule;
    }

    public static DasCancelPartyModule_ProvideSortingProviderFactory create(DasCancelPartyModule dasCancelPartyModule) {
        return new DasCancelPartyModule_ProvideSortingProviderFactory(dasCancelPartyModule);
    }

    public static MAGuestPriorityMapSortingProvider provideSortingProvider(DasCancelPartyModule dasCancelPartyModule) {
        return (MAGuestPriorityMapSortingProvider) i.e(dasCancelPartyModule.provideSortingProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGuestPriorityMapSortingProvider m149get() {
        return provideSortingProvider(this.module);
    }
}
