package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideSortingProviderFactory implements e<MAGuestPriorityMapSortingProvider> {
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideSortingProviderFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule) {
        this.module = orionPartyFragmentCommonsModule;
    }

    public static OrionPartyFragmentCommonsModule_ProvideSortingProviderFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule) {
        return new OrionPartyFragmentCommonsModule_ProvideSortingProviderFactory(orionPartyFragmentCommonsModule);
    }

    public static MAGuestPriorityMapSortingProvider provideSortingProvider(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule) {
        return (MAGuestPriorityMapSortingProvider) i.e(orionPartyFragmentCommonsModule.provideSortingProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGuestPriorityMapSortingProvider m670get() {
        return provideSortingProvider(this.module);
    }
}
