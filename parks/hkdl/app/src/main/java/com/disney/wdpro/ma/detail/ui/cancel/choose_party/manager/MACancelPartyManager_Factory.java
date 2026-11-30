package com.disney.wdpro.ma.detail.ui.cancel.choose_party.manager;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyManager_Factory implements e<MACancelPartyManager> {
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private MACancelPartyManager_Factory(j<MAGuestPriorityMapSortingProvider> jVar) {
        this.sortingProvider = jVar;
    }

    public static MACancelPartyManager_Factory create(j<MAGuestPriorityMapSortingProvider> jVar) {
        return new MACancelPartyManager_Factory(jVar);
    }

    public static MACancelPartyManager newInstance(MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return new MACancelPartyManager(mAGuestPriorityMapSortingProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MACancelPartyManager m48get() {
        return newInstance((MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
