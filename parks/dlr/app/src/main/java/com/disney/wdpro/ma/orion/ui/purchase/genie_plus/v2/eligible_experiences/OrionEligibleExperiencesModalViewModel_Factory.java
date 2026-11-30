package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2.OrionEligibleExperiencesRepositoryV2;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.analytics.OrionGeniePlusV2EligibleExperiencesAnalyticsHelper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionEligibleExperiencesModalViewModel_Factory implements e<OrionEligibleExperiencesModalViewModel> {
    private final j<OrionGeniePlusV2EligibleExperiencesAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionEligibleExperiencesRepositoryV2> eligibleExperiencesRepositoryProvider;
    private final j<OrionErrorMessageContentRepository> errorMessageContentRepositoryProvider;
    private final j<OrionEligibleExperiencesSortingProvider> experiencesSortingProvider;
    private final j<MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent>> screenContentRepositoryProvider;
    private final j<OrionEligibleExperiencesModalViewItemsFactory> viewItemsFactoryProvider;

    private OrionEligibleExperiencesModalViewModel_Factory(j<OrionEligibleExperiencesModalViewItemsFactory> jVar, j<MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent>> jVar2, j<OrionEligibleExperiencesRepositoryV2> jVar3, j<OrionEligibleExperiencesSortingProvider> jVar4, j<OrionGeniePlusV2EligibleExperiencesAnalyticsHelper> jVar5, j<OrionErrorMessageContentRepository> jVar6) {
        this.viewItemsFactoryProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
        this.eligibleExperiencesRepositoryProvider = jVar3;
        this.experiencesSortingProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.errorMessageContentRepositoryProvider = jVar6;
    }

    public static OrionEligibleExperiencesModalViewModel_Factory create(j<OrionEligibleExperiencesModalViewItemsFactory> jVar, j<MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent>> jVar2, j<OrionEligibleExperiencesRepositoryV2> jVar3, j<OrionEligibleExperiencesSortingProvider> jVar4, j<OrionGeniePlusV2EligibleExperiencesAnalyticsHelper> jVar5, j<OrionErrorMessageContentRepository> jVar6) {
        return new OrionEligibleExperiencesModalViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionEligibleExperiencesModalViewModel newInstance(OrionEligibleExperiencesModalViewItemsFactory orionEligibleExperiencesModalViewItemsFactory, MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> mAScreenContentSuspendRepository, OrionEligibleExperiencesRepositoryV2 orionEligibleExperiencesRepositoryV2, OrionEligibleExperiencesSortingProvider orionEligibleExperiencesSortingProvider, OrionGeniePlusV2EligibleExperiencesAnalyticsHelper orionGeniePlusV2EligibleExperiencesAnalyticsHelper, OrionErrorMessageContentRepository orionErrorMessageContentRepository) {
        return new OrionEligibleExperiencesModalViewModel(orionEligibleExperiencesModalViewItemsFactory, mAScreenContentSuspendRepository, orionEligibleExperiencesRepositoryV2, orionEligibleExperiencesSortingProvider, orionGeniePlusV2EligibleExperiencesAnalyticsHelper, orionErrorMessageContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesModalViewModel m753get() {
        return newInstance((OrionEligibleExperiencesModalViewItemsFactory) this.viewItemsFactoryProvider.get(), (MAScreenContentSuspendRepository) this.screenContentRepositoryProvider.get(), (OrionEligibleExperiencesRepositoryV2) this.eligibleExperiencesRepositoryProvider.get(), (OrionEligibleExperiencesSortingProvider) this.experiencesSortingProvider.get(), (OrionGeniePlusV2EligibleExperiencesAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionErrorMessageContentRepository) this.errorMessageContentRepositoryProvider.get());
    }
}
