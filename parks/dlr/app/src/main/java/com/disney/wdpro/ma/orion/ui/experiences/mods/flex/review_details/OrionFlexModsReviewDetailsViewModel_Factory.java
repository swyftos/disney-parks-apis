package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.encryption.OrionEncryptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.review_order.OrionFlexModsReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsBookingRepository;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionDeleteFlexModsOfferUseCase;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionEntitlementGuestDetailsToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.navigation.OrionFlexModsReviewAndConfirmNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers.MAFacilityToOrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsViewModel_Factory implements tk0.e<OrionFlexModsReviewDetailsViewModel> {
    private final tk0.j<OrionFlexModsReviewDetailsAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<OrionFlexModsChangePartyScreenNavigator> changePartyScreenNavigatorProvider;
    private final tk0.j<OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionEntitlementGuestDetailsToUiGuestModelMapper> detailsToGuestModelMapperProvider;
    private final tk0.j<MAScreenContentSuspendRepository<OrionEncryptionContent>> encryptionContentRepoProvider;
    private final tk0.j<MAFacilityRepository> facilityRepositoryProvider;
    private final tk0.j<OrionFlexModsBookingRepository> flexModsBookingRepositoryProvider;
    private final tk0.j<MAFacilityToOrionFlexModsFacilityInfo> flexModsFacilityInfoMapperProvider;
    private final tk0.j<OrionGuestModelToMAPartyGuestModelMapper> guestsMapperProvider;
    private final tk0.j<OrionFetchFlexPlanInformationUseCase> itineraryCachePlanInformationUseCaseProvider;
    private final tk0.j<OrionLegalDetailsScreenNavigator> legalDetailsScreenNavigatorProvider;
    private final tk0.j<OrionFlexModsOfferRepository> modificationOfferRepositoryProvider;
    private final tk0.j<OrionFlexModsReviewAndConfirmNavOutputs> navOutputsProvider;
    private final tk0.j<OrionDeleteFlexModsOfferUseCase> orionDeleteFlexModsOfferUseCaseProvider;
    private final tk0.j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final tk0.j<OrionDomainGuestModelToUiGuestModelMapper> orionGuestModelMapperProvider;
    private final tk0.j<OrionPlanRepository> planRepositoryProvider;
    private final tk0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<OrionFlexModsReviewDetailsViewTypeFactory> viewTypeFactoryProvider;

    private OrionFlexModsReviewDetailsViewModel_Factory(tk0.j<x> jVar, tk0.j<MAFacilityRepository> jVar2, tk0.j<OrionFlexModsBookingRepository> jVar3, tk0.j<OrionFlexModsOfferRepository> jVar4, tk0.j<OrionPlanRepository> jVar5, tk0.j<OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent>> jVar6, tk0.j<OrionFlexModsReviewDetailsViewTypeFactory> jVar7, tk0.j<OrionLegalDetailsScreenNavigator> jVar8, tk0.j<OrionFlexModsChangePartyScreenNavigator> jVar9, tk0.j<OrionGuestModelToMAPartyGuestModelMapper> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<OrionGenieOnboarding> jVar12, tk0.j<OrionFlexModsReviewDetailsAnalyticsHelper> jVar13, tk0.j<OrionDomainGuestModelToUiGuestModelMapper> jVar14, tk0.j<OrionFetchFlexPlanInformationUseCase> jVar15, tk0.j<MAFacilityToOrionFlexModsFacilityInfo> jVar16, tk0.j<com.disney.wdpro.analytics.o> jVar17, tk0.j<OrionDeleteFlexModsOfferUseCase> jVar18, tk0.j<ScreenNavigationHelper> jVar19, tk0.j<OrionFlexModsReviewAndConfirmNavOutputs> jVar20, tk0.j<OrionEntitlementGuestDetailsToUiGuestModelMapper> jVar21, tk0.j<MAScreenContentSuspendRepository<OrionEncryptionContent>> jVar22) {
        this.timeProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.flexModsBookingRepositoryProvider = jVar3;
        this.modificationOfferRepositoryProvider = jVar4;
        this.planRepositoryProvider = jVar5;
        this.contentRepositoryProvider = jVar6;
        this.viewTypeFactoryProvider = jVar7;
        this.legalDetailsScreenNavigatorProvider = jVar8;
        this.changePartyScreenNavigatorProvider = jVar9;
        this.guestsMapperProvider = jVar10;
        this.authenticationManagerProvider = jVar11;
        this.orionGenieOnboardingProvider = jVar12;
        this.analyticsHelperProvider = jVar13;
        this.orionGuestModelMapperProvider = jVar14;
        this.itineraryCachePlanInformationUseCaseProvider = jVar15;
        this.flexModsFacilityInfoMapperProvider = jVar16;
        this.crashHelperProvider = jVar17;
        this.orionDeleteFlexModsOfferUseCaseProvider = jVar18;
        this.screenNavigationHelperProvider = jVar19;
        this.navOutputsProvider = jVar20;
        this.detailsToGuestModelMapperProvider = jVar21;
        this.encryptionContentRepoProvider = jVar22;
    }

    public static OrionFlexModsReviewDetailsViewModel_Factory create(tk0.j<x> jVar, tk0.j<MAFacilityRepository> jVar2, tk0.j<OrionFlexModsBookingRepository> jVar3, tk0.j<OrionFlexModsOfferRepository> jVar4, tk0.j<OrionPlanRepository> jVar5, tk0.j<OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent>> jVar6, tk0.j<OrionFlexModsReviewDetailsViewTypeFactory> jVar7, tk0.j<OrionLegalDetailsScreenNavigator> jVar8, tk0.j<OrionFlexModsChangePartyScreenNavigator> jVar9, tk0.j<OrionGuestModelToMAPartyGuestModelMapper> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<OrionGenieOnboarding> jVar12, tk0.j<OrionFlexModsReviewDetailsAnalyticsHelper> jVar13, tk0.j<OrionDomainGuestModelToUiGuestModelMapper> jVar14, tk0.j<OrionFetchFlexPlanInformationUseCase> jVar15, tk0.j<MAFacilityToOrionFlexModsFacilityInfo> jVar16, tk0.j<com.disney.wdpro.analytics.o> jVar17, tk0.j<OrionDeleteFlexModsOfferUseCase> jVar18, tk0.j<ScreenNavigationHelper> jVar19, tk0.j<OrionFlexModsReviewAndConfirmNavOutputs> jVar20, tk0.j<OrionEntitlementGuestDetailsToUiGuestModelMapper> jVar21, tk0.j<MAScreenContentSuspendRepository<OrionEncryptionContent>> jVar22) {
        return new OrionFlexModsReviewDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static OrionFlexModsReviewDetailsViewModel newInstance(x xVar, MAFacilityRepository mAFacilityRepository, OrionFlexModsBookingRepository orionFlexModsBookingRepository, OrionFlexModsOfferRepository orionFlexModsOfferRepository, OrionPlanRepository orionPlanRepository, OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent> orionScreenContentRepository, OrionFlexModsReviewDetailsViewTypeFactory orionFlexModsReviewDetailsViewTypeFactory, OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, OrionFlexModsChangePartyScreenNavigator orionFlexModsChangePartyScreenNavigator, OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper, com.disney.wdpro.httpclient.authentication.f fVar, OrionGenieOnboarding orionGenieOnboarding, OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper, OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper, OrionFetchFlexPlanInformationUseCase orionFetchFlexPlanInformationUseCase, MAFacilityToOrionFlexModsFacilityInfo mAFacilityToOrionFlexModsFacilityInfo, com.disney.wdpro.analytics.o oVar, OrionDeleteFlexModsOfferUseCase orionDeleteFlexModsOfferUseCase, ScreenNavigationHelper screenNavigationHelper, OrionFlexModsReviewAndConfirmNavOutputs orionFlexModsReviewAndConfirmNavOutputs, OrionEntitlementGuestDetailsToUiGuestModelMapper orionEntitlementGuestDetailsToUiGuestModelMapper, MAScreenContentSuspendRepository<OrionEncryptionContent> mAScreenContentSuspendRepository) {
        return new OrionFlexModsReviewDetailsViewModel(xVar, mAFacilityRepository, orionFlexModsBookingRepository, orionFlexModsOfferRepository, orionPlanRepository, orionScreenContentRepository, orionFlexModsReviewDetailsViewTypeFactory, orionLegalDetailsScreenNavigator, orionFlexModsChangePartyScreenNavigator, orionGuestModelToMAPartyGuestModelMapper, fVar, orionGenieOnboarding, orionFlexModsReviewDetailsAnalyticsHelper, orionDomainGuestModelToUiGuestModelMapper, orionFetchFlexPlanInformationUseCase, mAFacilityToOrionFlexModsFacilityInfo, oVar, orionDeleteFlexModsOfferUseCase, screenNavigationHelper, orionFlexModsReviewAndConfirmNavOutputs, orionEntitlementGuestDetailsToUiGuestModelMapper, mAScreenContentSuspendRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewDetailsViewModel m373get() {
        return newInstance((x) this.timeProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionFlexModsBookingRepository) this.flexModsBookingRepositoryProvider.get(), (OrionFlexModsOfferRepository) this.modificationOfferRepositoryProvider.get(), (OrionPlanRepository) this.planRepositoryProvider.get(), (OrionScreenContentRepository) this.contentRepositoryProvider.get(), (OrionFlexModsReviewDetailsViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionLegalDetailsScreenNavigator) this.legalDetailsScreenNavigatorProvider.get(), (OrionFlexModsChangePartyScreenNavigator) this.changePartyScreenNavigatorProvider.get(), (OrionGuestModelToMAPartyGuestModelMapper) this.guestsMapperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get(), (OrionFlexModsReviewDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionDomainGuestModelToUiGuestModelMapper) this.orionGuestModelMapperProvider.get(), (OrionFetchFlexPlanInformationUseCase) this.itineraryCachePlanInformationUseCaseProvider.get(), (MAFacilityToOrionFlexModsFacilityInfo) this.flexModsFacilityInfoMapperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionDeleteFlexModsOfferUseCase) this.orionDeleteFlexModsOfferUseCaseProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionFlexModsReviewAndConfirmNavOutputs) this.navOutputsProvider.get(), (OrionEntitlementGuestDetailsToUiGuestModelMapper) this.detailsToGuestModelMapperProvider.get(), (MAScreenContentSuspendRepository) this.encryptionContentRepoProvider.get());
    }
}
