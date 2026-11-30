package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter.OrionReviewSelectionViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.navigation.OrionTimerExpiredNavOutputs;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionViewModel_Factory implements tk0.e<OrionReviewSelectionViewModel> {
    private final tk0.j<OrionReviewAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<OrionChangePartyScreenNavigator> changePartyScreenNavigatorProvider;
    private final tk0.j<OrionScreenContentRepository<OrionReviewOrderScreenContent>> contentRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<OrionDestination> destinationProvider;
    private final tk0.j<MAFacilityRepository> facilityRepositoryProvider;
    private final tk0.j<OrionPaymentGetGuestAuthTokenUseCase> getGuestAuthTokenProvider;
    private final tk0.j<OrionPaymentGetOneClickEligibilityUseCase> getOneClickEligibilityProvider;
    private final tk0.j<OrionIsOneClickEnabledForConfigUseCase> isOneClickEnabledForConfigProvider;
    private final tk0.j<OrionLegalDetailsScreenNavigator> legalDetailsScreenNavigatorProvider;
    private final tk0.j<MALoginNavigator> loginNavigatorProvider;
    private final tk0.j<OrionOfferRepository> offerRepositoryProvider;
    private final tk0.j<OrionOrderInformationRepository> orderInformationRepositoryProvider;
    private final tk0.j<OrionBasketCommerceMapper> orionBasketCommerceMapperProvider;
    private final tk0.j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final tk0.j<OrionDomainGuestModelToUiGuestModelMapper> orionGuestModelMapperProvider;
    private final tk0.j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final tk0.j<OrionTimerExpiredNavOutputs> orionTimerExpiredNavOutputsProvider;
    private final tk0.j<OrionPlanRepository> planRepositoryProvider;
    private final tk0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final tk0.j<MAAnalyticsSearchDataFactory> searchDataFactoryProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<OrionReviewSelectionViewTypeFactory> viewTypeFactoryProvider;

    private OrionReviewSelectionViewModel_Factory(tk0.j<x> jVar, tk0.j<OrionDestination> jVar2, tk0.j<MAFacilityRepository> jVar3, tk0.j<o> jVar4, tk0.j<OrionOfferRepository> jVar5, tk0.j<OrionOrderInformationRepository> jVar6, tk0.j<OrionPlanRepository> jVar7, tk0.j<OrionScreenContentRepository<OrionReviewOrderScreenContent>> jVar8, tk0.j<OrionReviewSelectionViewTypeFactory> jVar9, tk0.j<OrionBasketCommerceMapper> jVar10, tk0.j<OrionInternalDeepLinks> jVar11, tk0.j<OrionReviewAnalyticsHelper> jVar12, tk0.j<OrionGenieOnboarding> jVar13, tk0.j<OrionLegalDetailsScreenNavigator> jVar14, tk0.j<OrionChangePartyScreenNavigator> jVar15, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar16, tk0.j<ScreenNavigationHelper> jVar17, tk0.j<MAAnalyticsSearchDataFactory> jVar18, tk0.j<OrionPaymentGetOneClickEligibilityUseCase> jVar19, tk0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar20, tk0.j<OrionIsOneClickEnabledForConfigUseCase> jVar21, tk0.j<MALoginNavigator> jVar22, tk0.j<OrionDomainGuestModelToUiGuestModelMapper> jVar23, tk0.j<OrionTimerExpiredNavOutputs> jVar24) {
        this.timeProvider = jVar;
        this.destinationProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.offerRepositoryProvider = jVar5;
        this.orderInformationRepositoryProvider = jVar6;
        this.planRepositoryProvider = jVar7;
        this.contentRepositoryProvider = jVar8;
        this.viewTypeFactoryProvider = jVar9;
        this.orionBasketCommerceMapperProvider = jVar10;
        this.orionInternalDeepLinksProvider = jVar11;
        this.analyticsHelperProvider = jVar12;
        this.orionGenieOnboardingProvider = jVar13;
        this.legalDetailsScreenNavigatorProvider = jVar14;
        this.changePartyScreenNavigatorProvider = jVar15;
        this.authenticationManagerProvider = jVar16;
        this.screenNavigationHelperProvider = jVar17;
        this.searchDataFactoryProvider = jVar18;
        this.getOneClickEligibilityProvider = jVar19;
        this.getGuestAuthTokenProvider = jVar20;
        this.isOneClickEnabledForConfigProvider = jVar21;
        this.loginNavigatorProvider = jVar22;
        this.orionGuestModelMapperProvider = jVar23;
        this.orionTimerExpiredNavOutputsProvider = jVar24;
    }

    public static OrionReviewSelectionViewModel_Factory create(tk0.j<x> jVar, tk0.j<OrionDestination> jVar2, tk0.j<MAFacilityRepository> jVar3, tk0.j<o> jVar4, tk0.j<OrionOfferRepository> jVar5, tk0.j<OrionOrderInformationRepository> jVar6, tk0.j<OrionPlanRepository> jVar7, tk0.j<OrionScreenContentRepository<OrionReviewOrderScreenContent>> jVar8, tk0.j<OrionReviewSelectionViewTypeFactory> jVar9, tk0.j<OrionBasketCommerceMapper> jVar10, tk0.j<OrionInternalDeepLinks> jVar11, tk0.j<OrionReviewAnalyticsHelper> jVar12, tk0.j<OrionGenieOnboarding> jVar13, tk0.j<OrionLegalDetailsScreenNavigator> jVar14, tk0.j<OrionChangePartyScreenNavigator> jVar15, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar16, tk0.j<ScreenNavigationHelper> jVar17, tk0.j<MAAnalyticsSearchDataFactory> jVar18, tk0.j<OrionPaymentGetOneClickEligibilityUseCase> jVar19, tk0.j<OrionPaymentGetGuestAuthTokenUseCase> jVar20, tk0.j<OrionIsOneClickEnabledForConfigUseCase> jVar21, tk0.j<MALoginNavigator> jVar22, tk0.j<OrionDomainGuestModelToUiGuestModelMapper> jVar23, tk0.j<OrionTimerExpiredNavOutputs> jVar24) {
        return new OrionReviewSelectionViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static OrionReviewSelectionViewModel newInstance(x xVar, OrionDestination orionDestination, MAFacilityRepository mAFacilityRepository, o oVar, OrionOfferRepository orionOfferRepository, OrionOrderInformationRepository orionOrderInformationRepository, OrionPlanRepository orionPlanRepository, OrionScreenContentRepository<OrionReviewOrderScreenContent> orionScreenContentRepository, OrionReviewSelectionViewTypeFactory orionReviewSelectionViewTypeFactory, OrionBasketCommerceMapper orionBasketCommerceMapper, OrionInternalDeepLinks orionInternalDeepLinks, OrionReviewAnalyticsHelper orionReviewAnalyticsHelper, OrionGenieOnboarding orionGenieOnboarding, OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, OrionChangePartyScreenNavigator orionChangePartyScreenNavigator, com.disney.wdpro.httpclient.authentication.f fVar, ScreenNavigationHelper screenNavigationHelper, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionPaymentGetOneClickEligibilityUseCase orionPaymentGetOneClickEligibilityUseCase, OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase, OrionIsOneClickEnabledForConfigUseCase orionIsOneClickEnabledForConfigUseCase, MALoginNavigator mALoginNavigator, OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper, OrionTimerExpiredNavOutputs orionTimerExpiredNavOutputs) {
        return new OrionReviewSelectionViewModel(xVar, orionDestination, mAFacilityRepository, oVar, orionOfferRepository, orionOrderInformationRepository, orionPlanRepository, orionScreenContentRepository, orionReviewSelectionViewTypeFactory, orionBasketCommerceMapper, orionInternalDeepLinks, orionReviewAnalyticsHelper, orionGenieOnboarding, orionLegalDetailsScreenNavigator, orionChangePartyScreenNavigator, fVar, screenNavigationHelper, mAAnalyticsSearchDataFactory, orionPaymentGetOneClickEligibilityUseCase, orionPaymentGetGuestAuthTokenUseCase, orionIsOneClickEnabledForConfigUseCase, mALoginNavigator, orionDomainGuestModelToUiGuestModelMapper, orionTimerExpiredNavOutputs);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewSelectionViewModel m891get() {
        return newInstance((x) this.timeProvider.get(), (OrionDestination) this.destinationProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (OrionOfferRepository) this.offerRepositoryProvider.get(), (OrionOrderInformationRepository) this.orderInformationRepositoryProvider.get(), (OrionPlanRepository) this.planRepositoryProvider.get(), (OrionScreenContentRepository) this.contentRepositoryProvider.get(), (OrionReviewSelectionViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionBasketCommerceMapper) this.orionBasketCommerceMapperProvider.get(), (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get(), (OrionReviewAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get(), (OrionLegalDetailsScreenNavigator) this.legalDetailsScreenNavigatorProvider.get(), (OrionChangePartyScreenNavigator) this.changePartyScreenNavigatorProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (MAAnalyticsSearchDataFactory) this.searchDataFactoryProvider.get(), (OrionPaymentGetOneClickEligibilityUseCase) this.getOneClickEligibilityProvider.get(), (OrionPaymentGetGuestAuthTokenUseCase) this.getGuestAuthTokenProvider.get(), (OrionIsOneClickEnabledForConfigUseCase) this.isOneClickEnabledForConfigProvider.get(), (MALoginNavigator) this.loginNavigatorProvider.get(), (OrionDomainGuestModelToUiGuestModelMapper) this.orionGuestModelMapperProvider.get(), (OrionTimerExpiredNavOutputs) this.orionTimerExpiredNavOutputsProvider.get());
    }
}
