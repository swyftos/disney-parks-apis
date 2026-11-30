package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.di;

import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesSortingProvider;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.view_commons.providers.MASortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionEligibleExperiencesModalActivityModule_ProvideExperiencesSortingProvider$orion_ui_releaseFactory implements e<MASortingProvider<MAFacility>> {
    private final OrionEligibleExperiencesModalActivityModule module;
    private final j<OrionEligibleExperiencesSortingProvider> sortingProvider;

    private OrionEligibleExperiencesModalActivityModule_ProvideExperiencesSortingProvider$orion_ui_releaseFactory(OrionEligibleExperiencesModalActivityModule orionEligibleExperiencesModalActivityModule, j<OrionEligibleExperiencesSortingProvider> jVar) {
        this.module = orionEligibleExperiencesModalActivityModule;
        this.sortingProvider = jVar;
    }

    public static OrionEligibleExperiencesModalActivityModule_ProvideExperiencesSortingProvider$orion_ui_releaseFactory create(OrionEligibleExperiencesModalActivityModule orionEligibleExperiencesModalActivityModule, j<OrionEligibleExperiencesSortingProvider> jVar) {
        return new OrionEligibleExperiencesModalActivityModule_ProvideExperiencesSortingProvider$orion_ui_releaseFactory(orionEligibleExperiencesModalActivityModule, jVar);
    }

    public static MASortingProvider<MAFacility> provideExperiencesSortingProvider$orion_ui_release(OrionEligibleExperiencesModalActivityModule orionEligibleExperiencesModalActivityModule, OrionEligibleExperiencesSortingProvider orionEligibleExperiencesSortingProvider) {
        return (MASortingProvider) i.e(orionEligibleExperiencesModalActivityModule.provideExperiencesSortingProvider$orion_ui_release(orionEligibleExperiencesSortingProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MASortingProvider<MAFacility> m756get() {
        return provideExperiencesSortingProvider$orion_ui_release(this.module, (OrionEligibleExperiencesSortingProvider) this.sortingProvider.get());
    }
}
