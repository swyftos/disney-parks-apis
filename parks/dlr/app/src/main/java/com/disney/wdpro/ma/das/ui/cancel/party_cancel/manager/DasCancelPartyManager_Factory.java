package com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyManager_Factory implements e<DasCancelPartyManager> {
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private DasCancelPartyManager_Factory(j<MAGuestPriorityMapSortingProvider> jVar) {
        this.sortingProvider = jVar;
    }

    public static DasCancelPartyManager_Factory create(j<MAGuestPriorityMapSortingProvider> jVar) {
        return new DasCancelPartyManager_Factory(jVar);
    }

    public static DasCancelPartyManager newInstance(MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return new DasCancelPartyManager(mAGuestPriorityMapSortingProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyManager m113get() {
        return newInstance((MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
