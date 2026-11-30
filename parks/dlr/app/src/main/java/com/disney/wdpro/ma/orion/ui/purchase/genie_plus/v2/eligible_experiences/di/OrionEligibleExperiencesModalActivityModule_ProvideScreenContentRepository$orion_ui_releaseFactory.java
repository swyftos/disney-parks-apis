package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionEligibleExperiencesModalActivityModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent>> {
    private final OrionEligibleExperiencesModalActivityModule module;
    private final j<OrionEligibleExperiencesV2ScreenContentRepository> screenContentRepositoryProvider;

    private OrionEligibleExperiencesModalActivityModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionEligibleExperiencesModalActivityModule orionEligibleExperiencesModalActivityModule, j<OrionEligibleExperiencesV2ScreenContentRepository> jVar) {
        this.module = orionEligibleExperiencesModalActivityModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionEligibleExperiencesModalActivityModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionEligibleExperiencesModalActivityModule orionEligibleExperiencesModalActivityModule, j<OrionEligibleExperiencesV2ScreenContentRepository> jVar) {
        return new OrionEligibleExperiencesModalActivityModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionEligibleExperiencesModalActivityModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> provideScreenContentRepository$orion_ui_release(OrionEligibleExperiencesModalActivityModule orionEligibleExperiencesModalActivityModule, OrionEligibleExperiencesV2ScreenContentRepository orionEligibleExperiencesV2ScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionEligibleExperiencesModalActivityModule.provideScreenContentRepository$orion_ui_release(orionEligibleExperiencesV2ScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> m757get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (OrionEligibleExperiencesV2ScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
