package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceModule_ProvideChoosePartyManagerFactory implements e<OrionPartyManager> {
    private final OrionFlexModsModifyExperienceModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionFlexModsModifyExperienceModule_ProvideChoosePartyManagerFactory(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = orionFlexModsModifyExperienceModule;
        this.sortingProvider = jVar;
    }

    public static OrionFlexModsModifyExperienceModule_ProvideChoosePartyManagerFactory create(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionFlexModsModifyExperienceModule_ProvideChoosePartyManagerFactory(orionFlexModsModifyExperienceModule, jVar);
    }

    public static OrionPartyManager provideChoosePartyManager(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (OrionPartyManager) i.e(orionFlexModsModifyExperienceModule.provideChoosePartyManager(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManager m325get() {
        return provideChoosePartyManager(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
