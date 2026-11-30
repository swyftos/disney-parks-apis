package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.encryption.OrionEncryptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.OrionEntitlementRepository;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.OrionFlexReviewBookingAnalyticsHelper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingViewModel_Factory implements tk0.e<OrionFlexReviewBookingViewModel> {
    private final tk0.j<OrionFlexReviewBookingAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<OrionChangePartyScreenNavigator> changePartyScreenNavigatorProvider;
    private final tk0.j<OrionScreenContentRepository<OrionReviewOrderScreenContent>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MAScreenContentSuspendRepository<OrionEncryptionContent>> encryptionContentRepoProvider;
    private final tk0.j<OrionEntitlementRepository> entitlementRepositoryProvider;
    private final tk0.j<MAFacilityRepository> facilityRepositoryProvider;
    private final tk0.j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> graphActionControllerProvider;
    private final tk0.j<OrionGuestModelToMAPartyGuestModelMapper> guestsMapperProvider;
    private final tk0.j<OrionLegalDetailsScreenNavigator> legalDetailsScreenNavigatorProvider;
    private final tk0.j<OrionOfferRepository> offerRepositoryProvider;
    private final tk0.j<OrionDomainGuestModelToUiGuestModelMapper> orionGuestModelMapperProvider;
    private final tk0.j<OrionPartySelectionNavOutputs> orionPartySelectionNavOutputsProvider;
    private final tk0.j<OrionPlanRepository> planRepositoryProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<OrionReviewBookingViewTypeFactory> viewTypeFactoryProvider;

    private OrionFlexReviewBookingViewModel_Factory(tk0.j<x> jVar, tk0.j<MAFacilityRepository> jVar2, tk0.j<OrionEntitlementRepository> jVar3, tk0.j<OrionOfferRepository> jVar4, tk0.j<OrionPlanRepository> jVar5, tk0.j<OrionScreenContentRepository<OrionReviewOrderScreenContent>> jVar6, tk0.j<OrionReviewBookingViewTypeFactory> jVar7, tk0.j<OrionLegalDetailsScreenNavigator> jVar8, tk0.j<OrionChangePartyScreenNavigator> jVar9, tk0.j<OrionPartySelectionNavOutputs> jVar10, tk0.j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> jVar11, tk0.j<OrionGuestModelToMAPartyGuestModelMapper> jVar12, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar13, tk0.j<OrionFlexReviewBookingAnalyticsHelper> jVar14, tk0.j<OrionDomainGuestModelToUiGuestModelMapper> jVar15, tk0.j<com.disney.wdpro.analytics.o> jVar16, tk0.j<MAScreenContentSuspendRepository<OrionEncryptionContent>> jVar17) {
        this.timeProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.entitlementRepositoryProvider = jVar3;
        this.offerRepositoryProvider = jVar4;
        this.planRepositoryProvider = jVar5;
        this.contentRepositoryProvider = jVar6;
        this.viewTypeFactoryProvider = jVar7;
        this.legalDetailsScreenNavigatorProvider = jVar8;
        this.changePartyScreenNavigatorProvider = jVar9;
        this.orionPartySelectionNavOutputsProvider = jVar10;
        this.graphActionControllerProvider = jVar11;
        this.guestsMapperProvider = jVar12;
        this.authenticationManagerProvider = jVar13;
        this.analyticsHelperProvider = jVar14;
        this.orionGuestModelMapperProvider = jVar15;
        this.crashHelperProvider = jVar16;
        this.encryptionContentRepoProvider = jVar17;
    }

    public static OrionFlexReviewBookingViewModel_Factory create(tk0.j<x> jVar, tk0.j<MAFacilityRepository> jVar2, tk0.j<OrionEntitlementRepository> jVar3, tk0.j<OrionOfferRepository> jVar4, tk0.j<OrionPlanRepository> jVar5, tk0.j<OrionScreenContentRepository<OrionReviewOrderScreenContent>> jVar6, tk0.j<OrionReviewBookingViewTypeFactory> jVar7, tk0.j<OrionLegalDetailsScreenNavigator> jVar8, tk0.j<OrionChangePartyScreenNavigator> jVar9, tk0.j<OrionPartySelectionNavOutputs> jVar10, tk0.j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> jVar11, tk0.j<OrionGuestModelToMAPartyGuestModelMapper> jVar12, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar13, tk0.j<OrionFlexReviewBookingAnalyticsHelper> jVar14, tk0.j<OrionDomainGuestModelToUiGuestModelMapper> jVar15, tk0.j<com.disney.wdpro.analytics.o> jVar16, tk0.j<MAScreenContentSuspendRepository<OrionEncryptionContent>> jVar17) {
        return new OrionFlexReviewBookingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static OrionFlexReviewBookingViewModel newInstance(x xVar, MAFacilityRepository mAFacilityRepository, OrionEntitlementRepository orionEntitlementRepository, OrionOfferRepository orionOfferRepository, OrionPlanRepository orionPlanRepository, OrionScreenContentRepository<OrionReviewOrderScreenContent> orionScreenContentRepository, OrionReviewBookingViewTypeFactory orionReviewBookingViewTypeFactory, OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, OrionChangePartyScreenNavigator orionChangePartyScreenNavigator, OrionPartySelectionNavOutputs orionPartySelectionNavOutputs, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> mAGraphActionController, OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper, com.disney.wdpro.httpclient.authentication.f fVar, OrionFlexReviewBookingAnalyticsHelper orionFlexReviewBookingAnalyticsHelper, OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper, com.disney.wdpro.analytics.o oVar, MAScreenContentSuspendRepository<OrionEncryptionContent> mAScreenContentSuspendRepository) {
        return new OrionFlexReviewBookingViewModel(xVar, mAFacilityRepository, orionEntitlementRepository, orionOfferRepository, orionPlanRepository, orionScreenContentRepository, orionReviewBookingViewTypeFactory, orionLegalDetailsScreenNavigator, orionChangePartyScreenNavigator, orionPartySelectionNavOutputs, mAGraphActionController, orionGuestModelToMAPartyGuestModelMapper, fVar, orionFlexReviewBookingAnalyticsHelper, orionDomainGuestModelToUiGuestModelMapper, oVar, mAScreenContentSuspendRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexReviewBookingViewModel m826get() {
        return newInstance((x) this.timeProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionEntitlementRepository) this.entitlementRepositoryProvider.get(), (OrionOfferRepository) this.offerRepositoryProvider.get(), (OrionPlanRepository) this.planRepositoryProvider.get(), (OrionScreenContentRepository) this.contentRepositoryProvider.get(), (OrionReviewBookingViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionLegalDetailsScreenNavigator) this.legalDetailsScreenNavigatorProvider.get(), (OrionChangePartyScreenNavigator) this.changePartyScreenNavigatorProvider.get(), (OrionPartySelectionNavOutputs) this.orionPartySelectionNavOutputsProvider.get(), (MAGraphActionController) this.graphActionControllerProvider.get(), (OrionGuestModelToMAPartyGuestModelMapper) this.guestsMapperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (OrionFlexReviewBookingAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionDomainGuestModelToUiGuestModelMapper) this.orionGuestModelMapperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (MAScreenContentSuspendRepository) this.encryptionContentRepoProvider.get());
    }
}
