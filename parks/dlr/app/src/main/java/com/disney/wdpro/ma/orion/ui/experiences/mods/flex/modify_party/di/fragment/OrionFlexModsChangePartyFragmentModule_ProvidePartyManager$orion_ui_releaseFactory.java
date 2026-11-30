package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory implements e<OrionPartyManager> {
    private final OrionFlexModsChangePartyFragmentModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionFlexModsChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = orionFlexModsChangePartyFragmentModule;
        this.sortingProvider = jVar;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionFlexModsChangePartyFragmentModule_ProvidePartyManager$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule, jVar);
    }

    public static OrionPartyManager providePartyManager$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (OrionPartyManager) i.e(orionFlexModsChangePartyFragmentModule.providePartyManager$orion_ui_release(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManager m345get() {
        return providePartyManager$orion_ui_release(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
