package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingPartyModule_ProvideSortingProviderFactory implements e<MAGuestPriorityMapSortingProvider> {
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvideSortingProviderFactory(DasBookingPartyModule dasBookingPartyModule) {
        this.module = dasBookingPartyModule;
    }

    public static DasBookingPartyModule_ProvideSortingProviderFactory create(DasBookingPartyModule dasBookingPartyModule) {
        return new DasBookingPartyModule_ProvideSortingProviderFactory(dasBookingPartyModule);
    }

    public static MAGuestPriorityMapSortingProvider provideSortingProvider(DasBookingPartyModule dasBookingPartyModule) {
        return (MAGuestPriorityMapSortingProvider) i.e(dasBookingPartyModule.provideSortingProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGuestPriorityMapSortingProvider m62get() {
        return provideSortingProvider(this.module);
    }
}
