package com.disney.wdpro.ma.orion.ui.party.confirm.v1.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionModule_ProvideChoosePartyManagerFactory implements e<OrionPartyManager> {
    private final OrionPartySelectionModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionPartySelectionModule_ProvideChoosePartyManagerFactory(OrionPartySelectionModule orionPartySelectionModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = orionPartySelectionModule;
        this.sortingProvider = jVar;
    }

    public static OrionPartySelectionModule_ProvideChoosePartyManagerFactory create(OrionPartySelectionModule orionPartySelectionModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionPartySelectionModule_ProvideChoosePartyManagerFactory(orionPartySelectionModule, jVar);
    }

    public static OrionPartyManager provideChoosePartyManager(OrionPartySelectionModule orionPartySelectionModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (OrionPartyManager) i.e(orionPartySelectionModule.provideChoosePartyManager(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManager m682get() {
        return provideChoosePartyManager(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
