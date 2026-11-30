package com.disney.wdpro.ma.das.ui.booking.party_selection.manager;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyManager_Factory implements e<DasBookingPartyManager> {
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private DasBookingPartyManager_Factory(j<MAGuestPriorityMapSortingProvider> jVar) {
        this.sortingProvider = jVar;
    }

    public static DasBookingPartyManager_Factory create(j<MAGuestPriorityMapSortingProvider> jVar) {
        return new DasBookingPartyManager_Factory(jVar);
    }

    public static DasBookingPartyManager newInstance(MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return new DasBookingPartyManager(mAGuestPriorityMapSortingProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyManager m102get() {
        return newInstance((MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
