package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import com.disney.wdpro.ma.detail.ui.cancel.choose_party.manager.MACancelPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideCancelPartyManagerFactory implements e<MACancelPartyManager> {
    private final MACancelPartyModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private MACancelPartyModule_ProvideCancelPartyManagerFactory(MACancelPartyModule mACancelPartyModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = mACancelPartyModule;
        this.sortingProvider = jVar;
    }

    public static MACancelPartyModule_ProvideCancelPartyManagerFactory create(MACancelPartyModule mACancelPartyModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new MACancelPartyModule_ProvideCancelPartyManagerFactory(mACancelPartyModule, jVar);
    }

    public static MACancelPartyManager provideCancelPartyManager(MACancelPartyModule mACancelPartyModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (MACancelPartyManager) i.e(mACancelPartyModule.provideCancelPartyManager(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MACancelPartyManager m40get() {
        return provideCancelPartyManager(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
