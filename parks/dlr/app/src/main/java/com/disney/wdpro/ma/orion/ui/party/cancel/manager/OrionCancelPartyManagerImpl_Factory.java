package com.disney.wdpro.ma.orion.ui.party.cancel.manager;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyManagerImpl_Factory implements e<OrionCancelPartyManagerImpl> {
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionCancelPartyManagerImpl_Factory(j<MAGuestPriorityMapSortingProvider> jVar) {
        this.sortingProvider = jVar;
    }

    public static OrionCancelPartyManagerImpl_Factory create(j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionCancelPartyManagerImpl_Factory(jVar);
    }

    public static OrionCancelPartyManagerImpl newInstance(MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return new OrionCancelPartyManagerImpl(mAGuestPriorityMapSortingProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyManagerImpl m613get() {
        return newInstance((MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
