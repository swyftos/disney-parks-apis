package com.disney.wdpro.ma.orion.ui.party.cancel.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionCancelPartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory implements e<OrionCancelPartyManager> {
    private final OrionCancelPartyFragmentModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionCancelPartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = orionCancelPartyFragmentModule;
        this.sortingProvider = jVar;
    }

    public static OrionCancelPartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory create(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionCancelPartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory(orionCancelPartyFragmentModule, jVar);
    }

    public static OrionCancelPartyManager providePartyManager$orion_ui_release(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (OrionCancelPartyManager) i.e(orionCancelPartyFragmentModule.providePartyManager$orion_ui_release(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyManager m611get() {
        return providePartyManager$orion_ui_release(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
