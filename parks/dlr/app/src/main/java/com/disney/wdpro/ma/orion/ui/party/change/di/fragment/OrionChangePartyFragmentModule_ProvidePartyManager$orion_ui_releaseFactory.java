package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory implements e<OrionPartyManager> {
    private final OrionChangePartyFragmentModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = orionChangePartyFragmentModule;
        this.sortingProvider = jVar;
    }

    public static OrionChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory(orionChangePartyFragmentModule, jVar);
    }

    public static OrionPartyManager providePartyManager$orion_ui_release(OrionChangePartyFragmentModule orionChangePartyFragmentModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (OrionPartyManager) i.e(orionChangePartyFragmentModule.providePartyManager$orion_ui_release(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManager m632get() {
        return providePartyManager$orion_ui_release(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
