package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideChoosePartyManagerFactory implements e<OrionPartyManager> {
    private final OrionFlexModsReviewDetailsModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionFlexModsReviewDetailsModule_ProvideChoosePartyManagerFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        this.module = orionFlexModsReviewDetailsModule;
        this.sortingProvider = jVar;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideChoosePartyManagerFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<MAGuestPriorityMapSortingProvider> jVar) {
        return new OrionFlexModsReviewDetailsModule_ProvideChoosePartyManagerFactory(orionFlexModsReviewDetailsModule, jVar);
    }

    public static OrionPartyManager provideChoosePartyManager(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        return (OrionPartyManager) i.e(orionFlexModsReviewDetailsModule.provideChoosePartyManager(mAGuestPriorityMapSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManager m385get() {
        return provideChoosePartyManager(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get());
    }
}
