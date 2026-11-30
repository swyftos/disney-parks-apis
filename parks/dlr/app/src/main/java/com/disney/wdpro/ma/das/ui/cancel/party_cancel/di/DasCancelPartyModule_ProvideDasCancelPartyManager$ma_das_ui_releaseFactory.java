package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyModule_ProvideDasCancelPartyManager$ma_das_ui_releaseFactory implements e<DasCancelPartyManager> {
    private final DasCancelPartyModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private DasCancelPartyModule_ProvideDasCancelPartyManager$ma_das_ui_releaseFactory(DasCancelPartyModule dasCancelPartyModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = dasCancelPartyModule;
        this.sortingProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideDasCancelPartyManager$ma_das_ui_releaseFactory create(DasCancelPartyModule dasCancelPartyModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new DasCancelPartyModule_ProvideDasCancelPartyManager$ma_das_ui_releaseFactory(dasCancelPartyModule, jVar);
    }

    public static DasCancelPartyManager provideDasCancelPartyManager$ma_das_ui_release(DasCancelPartyModule dasCancelPartyModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (DasCancelPartyManager) i.e(dasCancelPartyModule.provideDasCancelPartyManager$ma_das_ui_release(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyManager m105get() {
        return provideDasCancelPartyManager$ma_das_ui_release(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
