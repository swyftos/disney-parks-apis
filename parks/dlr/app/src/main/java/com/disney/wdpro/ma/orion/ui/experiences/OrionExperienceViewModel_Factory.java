package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionEligibilityGuestsCacheHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionLightningTogglePreferenceHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepository;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalActivityResultCallback;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPremierBundleDomainModelMapper;
import com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMPurchasedBundleDomainMapper;
import com.disney.wdpro.ma.orion.ui.experiences.dining.OrionDiningExperiencesToDiffUtilAdapterItemsMapper;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.OrionDiningExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.wait_times.OrionRealTimeWaitTimesUseCase;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkList;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceViewModel_Factory implements tk0.e<OrionExperienceViewModel> {
    private final tk0.j<OrionAnnotatedStringHelper> annotatedStringHelperProvider;
    private final tk0.j<String> callingClassProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> diningExperiencesMapperProvider;
    private final tk0.j<OrionExperienceTypeSelectorAdapterModelMapper> experienceTypeModelMapperProvider;
    private final tk0.j<OrionTipBoardExperiencesAvailabilityRepository> experiencesAvailabilityRepositoryProvider;
    private final tk0.j<OrionExperiencesToDiffUtilAdapterItemsMapper> experiencesToDiffUtilAdapterItemsMapperProvider;
    private final tk0.j<OrionFacilityConsumableDataSource> facilityConsumableProvider;
    private final tk0.j<MAFacilityRepository> facilityRepositoryProvider;
    private final tk0.j<OrionGenieOnboarding> genieOnboardingProvider;
    private final tk0.j<OrionInternalDeepLinks> internalDeepLinksProvider;
    private final tk0.j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final tk0.j<MAPAMPremierBundleDomainModelMapper> mapPremierBundleDomainModelMapperProvider;
    private final tk0.j<MAPAMPurchasedBundleDomainMapper> mapPurchasedBundleDomainModelMapperProvider;
    private final tk0.j<OrionBookedExperienceModalActivityResultCallback> orionBookedExperienceModalActivityResultCallbackProvider;
    private final tk0.j<OrionDiningExperienceAnalyticsHelper> orionDiningExperienceAnalyticsHelperProvider;
    private final tk0.j<OrionEligibilityGuestsCacheHelper> orionEligibilityGuestsCacheHelperProvider;
    private final tk0.j<OrionExperienceAnalyticsHelper> orionExperienceAnalyticsHelperProvider;
    private final tk0.j<OrionExperiencesNavOutputs> orionExperiencesNavOutputsProvider;
    private final tk0.j<OrionHubActions> orionHubActionsProvider;
    private final tk0.j<OrionLightningTogglePreferenceHelper> orionLightningTogglePreferenceHelperProvider;
    private final tk0.j<OrionOnboardingParkList> orionOnboardingParkListProvider;
    private final tk0.j<OrionParkToUiModelMapper> orionParkToUiModelMapperProvider;
    private final tk0.j<OrionParkPreselectionChannel> parkPreselectionChannelProvider;
    private final tk0.j<OrionParkUiModelToParkPickerAdapterModelMapper> parkUiModelToAdapterModelMapperProvider;
    private final tk0.j<OrionTipBoardParksAvailabilityRepository> parksAvailabilityRepositoryProvider;
    private final tk0.j<MAPlanDataRepository> privatePlanDataProvider;
    private final tk0.j<OrionTipBoardRefreshValidator> refreshValidatorProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<SomethingWentWrongDebugHelper> somethingWentWrongDebugHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<OrionScreenContentRepository<OrionTipBoardScreenContent>> tipBoardContentRepositoryProvider;
    private final tk0.j<OrionRealTimeWaitTimesUseCase> waitTimeUseCaseProvider;

    private OrionExperienceViewModel_Factory(tk0.j<OrionScreenContentRepository<OrionTipBoardScreenContent>> jVar, tk0.j<OrionTipBoardParksAvailabilityRepository> jVar2, tk0.j<OrionTipBoardExperiencesAvailabilityRepository> jVar3, tk0.j<OrionExperiencesToDiffUtilAdapterItemsMapper> jVar4, tk0.j<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> jVar5, tk0.j<OrionParkToUiModelMapper> jVar6, tk0.j<OrionParkUiModelToParkPickerAdapterModelMapper> jVar7, tk0.j<OrionExperienceTypeSelectorAdapterModelMapper> jVar8, tk0.j<OrionGenieOnboarding> jVar9, tk0.j<OrionOnboardingParkList> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<OrionFacilityConsumableDataSource> jVar12, tk0.j<MAFacilityRepository> jVar13, tk0.j<OrionExperienceAnalyticsHelper> jVar14, tk0.j<OrionDiningExperienceAnalyticsHelper> jVar15, tk0.j<String> jVar16, tk0.j<OrionTipBoardRefreshValidator> jVar17, tk0.j<OrionRealTimeWaitTimesUseCase> jVar18, tk0.j<OrionExperiencesNavOutputs> jVar19, tk0.j<OrionInternalDeepLinks> jVar20, tk0.j<MAAssetTypeRendererFactory> jVar21, tk0.j<com.disney.wdpro.analytics.o> jVar22, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar23, tk0.j<OrionEligibilityGuestsCacheHelper> jVar24, tk0.j<OrionHubActions> jVar25, tk0.j<OrionBookedExperienceModalActivityResultCallback> jVar26, tk0.j<OrionParkPreselectionChannel> jVar27, tk0.j<SomethingWentWrongDebugHelper> jVar28, tk0.j<OrionAnnotatedStringHelper> jVar29, tk0.j<OrionLightningTogglePreferenceHelper> jVar30, tk0.j<MAParkAppConfiguration> jVar31, tk0.j<MAPAMPurchasedBundleDomainMapper> jVar32, tk0.j<MAPAMPremierBundleDomainModelMapper> jVar33, tk0.j<MAPlanDataRepository> jVar34) {
        this.tipBoardContentRepositoryProvider = jVar;
        this.parksAvailabilityRepositoryProvider = jVar2;
        this.experiencesAvailabilityRepositoryProvider = jVar3;
        this.experiencesToDiffUtilAdapterItemsMapperProvider = jVar4;
        this.diningExperiencesMapperProvider = jVar5;
        this.orionParkToUiModelMapperProvider = jVar6;
        this.parkUiModelToAdapterModelMapperProvider = jVar7;
        this.experienceTypeModelMapperProvider = jVar8;
        this.genieOnboardingProvider = jVar9;
        this.orionOnboardingParkListProvider = jVar10;
        this.timeProvider = jVar11;
        this.facilityConsumableProvider = jVar12;
        this.facilityRepositoryProvider = jVar13;
        this.orionExperienceAnalyticsHelperProvider = jVar14;
        this.orionDiningExperienceAnalyticsHelperProvider = jVar15;
        this.callingClassProvider = jVar16;
        this.refreshValidatorProvider = jVar17;
        this.waitTimeUseCaseProvider = jVar18;
        this.orionExperiencesNavOutputsProvider = jVar19;
        this.internalDeepLinksProvider = jVar20;
        this.rendererFactoryProvider = jVar21;
        this.crashHelperProvider = jVar22;
        this.dimensionTransformerProvider = jVar23;
        this.orionEligibilityGuestsCacheHelperProvider = jVar24;
        this.orionHubActionsProvider = jVar25;
        this.orionBookedExperienceModalActivityResultCallbackProvider = jVar26;
        this.parkPreselectionChannelProvider = jVar27;
        this.somethingWentWrongDebugHelperProvider = jVar28;
        this.annotatedStringHelperProvider = jVar29;
        this.orionLightningTogglePreferenceHelperProvider = jVar30;
        this.maParkAppConfigurationProvider = jVar31;
        this.mapPurchasedBundleDomainModelMapperProvider = jVar32;
        this.mapPremierBundleDomainModelMapperProvider = jVar33;
        this.privatePlanDataProvider = jVar34;
    }

    public static OrionExperienceViewModel_Factory create(tk0.j<OrionScreenContentRepository<OrionTipBoardScreenContent>> jVar, tk0.j<OrionTipBoardParksAvailabilityRepository> jVar2, tk0.j<OrionTipBoardExperiencesAvailabilityRepository> jVar3, tk0.j<OrionExperiencesToDiffUtilAdapterItemsMapper> jVar4, tk0.j<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> jVar5, tk0.j<OrionParkToUiModelMapper> jVar6, tk0.j<OrionParkUiModelToParkPickerAdapterModelMapper> jVar7, tk0.j<OrionExperienceTypeSelectorAdapterModelMapper> jVar8, tk0.j<OrionGenieOnboarding> jVar9, tk0.j<OrionOnboardingParkList> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<OrionFacilityConsumableDataSource> jVar12, tk0.j<MAFacilityRepository> jVar13, tk0.j<OrionExperienceAnalyticsHelper> jVar14, tk0.j<OrionDiningExperienceAnalyticsHelper> jVar15, tk0.j<String> jVar16, tk0.j<OrionTipBoardRefreshValidator> jVar17, tk0.j<OrionRealTimeWaitTimesUseCase> jVar18, tk0.j<OrionExperiencesNavOutputs> jVar19, tk0.j<OrionInternalDeepLinks> jVar20, tk0.j<MAAssetTypeRendererFactory> jVar21, tk0.j<com.disney.wdpro.analytics.o> jVar22, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar23, tk0.j<OrionEligibilityGuestsCacheHelper> jVar24, tk0.j<OrionHubActions> jVar25, tk0.j<OrionBookedExperienceModalActivityResultCallback> jVar26, tk0.j<OrionParkPreselectionChannel> jVar27, tk0.j<SomethingWentWrongDebugHelper> jVar28, tk0.j<OrionAnnotatedStringHelper> jVar29, tk0.j<OrionLightningTogglePreferenceHelper> jVar30, tk0.j<MAParkAppConfiguration> jVar31, tk0.j<MAPAMPurchasedBundleDomainMapper> jVar32, tk0.j<MAPAMPremierBundleDomainModelMapper> jVar33, tk0.j<MAPlanDataRepository> jVar34) {
        return new OrionExperienceViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29, jVar30, jVar31, jVar32, jVar33, jVar34);
    }

    public static OrionExperienceViewModel newInstance(sk0.a<OrionScreenContentRepository<OrionTipBoardScreenContent>> aVar, sk0.a<OrionTipBoardParksAvailabilityRepository> aVar2, sk0.a<OrionTipBoardExperiencesAvailabilityRepository> aVar3, sk0.a<OrionExperiencesToDiffUtilAdapterItemsMapper> aVar4, sk0.a<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> aVar5, sk0.a<OrionParkToUiModelMapper> aVar6, sk0.a<OrionParkUiModelToParkPickerAdapterModelMapper> aVar7, sk0.a<OrionExperienceTypeSelectorAdapterModelMapper> aVar8, OrionGenieOnboarding orionGenieOnboarding, OrionOnboardingParkList orionOnboardingParkList, com.disney.wdpro.commons.x xVar, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource, MAFacilityRepository mAFacilityRepository, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, OrionDiningExperienceAnalyticsHelper orionDiningExperienceAnalyticsHelper, String str, OrionTipBoardRefreshValidator orionTipBoardRefreshValidator, OrionRealTimeWaitTimesUseCase orionRealTimeWaitTimesUseCase, OrionExperiencesNavOutputs orionExperiencesNavOutputs, OrionInternalDeepLinks orionInternalDeepLinks, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, com.disney.wdpro.analytics.o oVar, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, OrionEligibilityGuestsCacheHelper orionEligibilityGuestsCacheHelper, OrionHubActions orionHubActions, OrionBookedExperienceModalActivityResultCallback orionBookedExperienceModalActivityResultCallback, OrionParkPreselectionChannel orionParkPreselectionChannel, SomethingWentWrongDebugHelper somethingWentWrongDebugHelper, OrionAnnotatedStringHelper orionAnnotatedStringHelper, OrionLightningTogglePreferenceHelper orionLightningTogglePreferenceHelper, MAParkAppConfiguration mAParkAppConfiguration, MAPAMPurchasedBundleDomainMapper mAPAMPurchasedBundleDomainMapper, MAPAMPremierBundleDomainModelMapper mAPAMPremierBundleDomainModelMapper, MAPlanDataRepository mAPlanDataRepository) {
        return new OrionExperienceViewModel(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, orionGenieOnboarding, orionOnboardingParkList, xVar, orionFacilityConsumableDataSource, mAFacilityRepository, orionExperienceAnalyticsHelper, orionDiningExperienceAnalyticsHelper, str, orionTipBoardRefreshValidator, orionRealTimeWaitTimesUseCase, orionExperiencesNavOutputs, orionInternalDeepLinks, mAAssetTypeRendererFactory, oVar, mADimensionSpecTransformer, orionEligibilityGuestsCacheHelper, orionHubActions, orionBookedExperienceModalActivityResultCallback, orionParkPreselectionChannel, somethingWentWrongDebugHelper, orionAnnotatedStringHelper, orionLightningTogglePreferenceHelper, mAParkAppConfiguration, mAPAMPurchasedBundleDomainMapper, mAPAMPremierBundleDomainModelMapper, mAPlanDataRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceViewModel m229get() {
        return newInstance(tk0.d.c(this.tipBoardContentRepositoryProvider), tk0.d.c(this.parksAvailabilityRepositoryProvider), tk0.d.c(this.experiencesAvailabilityRepositoryProvider), tk0.d.c(this.experiencesToDiffUtilAdapterItemsMapperProvider), tk0.d.c(this.diningExperiencesMapperProvider), tk0.d.c(this.orionParkToUiModelMapperProvider), tk0.d.c(this.parkUiModelToAdapterModelMapperProvider), tk0.d.c(this.experienceTypeModelMapperProvider), (OrionGenieOnboarding) this.genieOnboardingProvider.get(), (OrionOnboardingParkList) this.orionOnboardingParkListProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (OrionFacilityConsumableDataSource) this.facilityConsumableProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionExperienceAnalyticsHelper) this.orionExperienceAnalyticsHelperProvider.get(), (OrionDiningExperienceAnalyticsHelper) this.orionDiningExperienceAnalyticsHelperProvider.get(), (String) this.callingClassProvider.get(), (OrionTipBoardRefreshValidator) this.refreshValidatorProvider.get(), (OrionRealTimeWaitTimesUseCase) this.waitTimeUseCaseProvider.get(), (OrionExperiencesNavOutputs) this.orionExperiencesNavOutputsProvider.get(), (OrionInternalDeepLinks) this.internalDeepLinksProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MADimensionSpecTransformer) this.dimensionTransformerProvider.get(), (OrionEligibilityGuestsCacheHelper) this.orionEligibilityGuestsCacheHelperProvider.get(), (OrionHubActions) this.orionHubActionsProvider.get(), (OrionBookedExperienceModalActivityResultCallback) this.orionBookedExperienceModalActivityResultCallbackProvider.get(), (OrionParkPreselectionChannel) this.parkPreselectionChannelProvider.get(), (SomethingWentWrongDebugHelper) this.somethingWentWrongDebugHelperProvider.get(), (OrionAnnotatedStringHelper) this.annotatedStringHelperProvider.get(), (OrionLightningTogglePreferenceHelper) this.orionLightningTogglePreferenceHelperProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get(), (MAPAMPurchasedBundleDomainMapper) this.mapPurchasedBundleDomainModelMapperProvider.get(), (MAPAMPremierBundleDomainModelMapper) this.mapPremierBundleDomainModelMapperProvider.get(), (MAPlanDataRepository) this.privatePlanDataProvider.get());
    }
}
