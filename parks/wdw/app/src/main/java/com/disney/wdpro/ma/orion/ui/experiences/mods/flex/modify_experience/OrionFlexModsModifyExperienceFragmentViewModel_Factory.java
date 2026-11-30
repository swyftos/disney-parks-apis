package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.OrionFlexModsModifyExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers.MAFacilityToOrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.experiences.wait_times.OrionRealTimeWaitTimesUseCase;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsModifyExperienceFragmentViewModel_Factory implements jm0.e<OrionFlexModsModifyExperienceFragmentViewModel> {
    private final jm0.j<OrionFlexModsModifyExperienceAnalyticsHelper> analyticHelperProvider;
    private final jm0.j<OrionFlexModsModifyExperienceComposeUIModelFactory> composeUiModelFactoryProvider;
    private final jm0.j<OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent>> contentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<OrionFlexModsExperiencesAvailabilityRepository> experiencesAvailabilityRepositoryProvider;
    private final jm0.j<MAFacilityRepository> facilityRepositoryProvider;
    private final jm0.j<MAFacilityToOrionFlexModsFacilityInfo> flexModsFacilityInfoMapperProvider;
    private final jm0.j<OrionFetchFlexPlanInformationUseCase> itineraryCachePlanInformationUseCaseProvider;
    private final jm0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final jm0.j<OrionRealTimeWaitTimesUseCase> waitTimeUseCaseProvider;

    private OrionFlexModsModifyExperienceFragmentViewModel_Factory(jm0.j<OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent>> jVar, jm0.j<OrionRealTimeWaitTimesUseCase> jVar2, jm0.j<OrionFlexModsExperiencesAvailabilityRepository> jVar3, jm0.j<OrionFlexModsModifyExperienceComposeUIModelFactory> jVar4, jm0.j<MAFacilityToOrionFlexModsFacilityInfo> jVar5, jm0.j<OrionFlexModsModifyExperienceAnalyticsHelper> jVar6, jm0.j<OrionFetchFlexPlanInformationUseCase> jVar7, jm0.j<MAFacilityRepository> jVar8, jm0.j<com.disney.wdpro.analytics.o> jVar9, jm0.j<ScreenNavigationHelper> jVar10) {
        this.contentRepositoryProvider = jVar;
        this.waitTimeUseCaseProvider = jVar2;
        this.experiencesAvailabilityRepositoryProvider = jVar3;
        this.composeUiModelFactoryProvider = jVar4;
        this.flexModsFacilityInfoMapperProvider = jVar5;
        this.analyticHelperProvider = jVar6;
        this.itineraryCachePlanInformationUseCaseProvider = jVar7;
        this.facilityRepositoryProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.screenNavigationHelperProvider = jVar10;
    }

    public static OrionFlexModsModifyExperienceFragmentViewModel_Factory create(jm0.j<OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent>> jVar, jm0.j<OrionRealTimeWaitTimesUseCase> jVar2, jm0.j<OrionFlexModsExperiencesAvailabilityRepository> jVar3, jm0.j<OrionFlexModsModifyExperienceComposeUIModelFactory> jVar4, jm0.j<MAFacilityToOrionFlexModsFacilityInfo> jVar5, jm0.j<OrionFlexModsModifyExperienceAnalyticsHelper> jVar6, jm0.j<OrionFetchFlexPlanInformationUseCase> jVar7, jm0.j<MAFacilityRepository> jVar8, jm0.j<com.disney.wdpro.analytics.o> jVar9, jm0.j<ScreenNavigationHelper> jVar10) {
        return new OrionFlexModsModifyExperienceFragmentViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static OrionFlexModsModifyExperienceFragmentViewModel newInstance(im0.a<OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent>> aVar, OrionRealTimeWaitTimesUseCase orionRealTimeWaitTimesUseCase, im0.a<OrionFlexModsExperiencesAvailabilityRepository> aVar2, OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, MAFacilityToOrionFlexModsFacilityInfo mAFacilityToOrionFlexModsFacilityInfo, OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper, OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase, MAFacilityRepository mAFacilityRepository, com.disney.wdpro.analytics.o oVar, ScreenNavigationHelper screenNavigationHelper) {
        return new OrionFlexModsModifyExperienceFragmentViewModel(aVar, orionRealTimeWaitTimesUseCase, aVar2, orionFlexModsModifyExperienceComposeUIModelFactory, mAFacilityToOrionFlexModsFacilityInfo, orionFlexModsModifyExperienceAnalyticsHelper, orionFetchFlexPlanInformationUseCase, mAFacilityRepository, oVar, screenNavigationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyExperienceFragmentViewModel m318get() {
        return newInstance(jm0.d.c(this.contentRepositoryProvider), (OrionRealTimeWaitTimesUseCase) this.waitTimeUseCaseProvider.get(), jm0.d.c(this.experiencesAvailabilityRepositoryProvider), (OrionFlexModsModifyExperienceComposeUIModelFactory) this.composeUiModelFactoryProvider.get(), (MAFacilityToOrionFlexModsFacilityInfo) this.flexModsFacilityInfoMapperProvider.get(), (OrionFlexModsModifyExperienceAnalyticsHelper) this.analyticHelperProvider.get(), (OrionFetchFlexPlanInformationUseCase) this.itineraryCachePlanInformationUseCaseProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
