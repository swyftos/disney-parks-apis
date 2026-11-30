package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasBookingPartyModule_ProvideDasBookingPartyManagerFactory implements e<DasBookingPartyManager> {
    private final DasBookingPartyModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private DasBookingPartyModule_ProvideDasBookingPartyManagerFactory(DasBookingPartyModule dasBookingPartyModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = dasBookingPartyModule;
        this.sortingProvider = jVar;
    }

    public static DasBookingPartyModule_ProvideDasBookingPartyManagerFactory create(DasBookingPartyModule dasBookingPartyModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new DasBookingPartyModule_ProvideDasBookingPartyManagerFactory(dasBookingPartyModule, jVar);
    }

    public static DasBookingPartyManager provideDasBookingPartyManager(DasBookingPartyModule dasBookingPartyModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (DasBookingPartyManager) i.e(dasBookingPartyModule.provideDasBookingPartyManager(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyManager m55get() {
        return provideDasBookingPartyManager(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
