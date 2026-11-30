package com.disney.wdpro.ma.orion.ui.select_time;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTimeScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository;
import com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCase;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.OrionSelectTimeAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.select_time.navigation.OrionSelectATimeNavOutputs;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeViewModel_Factory implements tk0.e<OrionSelectATimeViewModel> {
    private final tk0.j<OrionSelectTimeAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<OrionChangePartyScreenNavigator> changePartyScreenNavigatorProvider;
    private final tk0.j<OrionScreenContentRepository<OrionSelectTimeScreenContent>> contentRepositoryProvider;
    private final tk0.j<OrionGetGuestsEligibilityAndTimesUseCase> guestsAndTimesUseCaseProvider;
    private final tk0.j<OrionGuestModelToMAPartyGuestModelMapper> guestsMapperProvider;
    private final tk0.j<OrionEligibilityRepository> guestsRepositoryProvider;
    private final tk0.j<OrionPlanRepository> planRepositoryProvider;
    private final tk0.j<OrionAvailabilityRepository> productAvailabilityRepositoryProvider;
    private final tk0.j<OrionSelectATimeNavOutputs> selectATimeNavOutputsProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<OrionSelectATimeViewTypeFactory> viewTypeFactoryProvider;

    private OrionSelectATimeViewModel_Factory(tk0.j<OrionSelectATimeViewTypeFactory> jVar, tk0.j<OrionScreenContentRepository<OrionSelectTimeScreenContent>> jVar2, tk0.j<OrionAvailabilityRepository> jVar3, tk0.j<OrionGetGuestsEligibilityAndTimesUseCase> jVar4, tk0.j<OrionPlanRepository> jVar5, tk0.j<OrionChangePartyScreenNavigator> jVar6, tk0.j<OrionSelectATimeNavOutputs> jVar7, tk0.j<OrionGuestModelToMAPartyGuestModelMapper> jVar8, tk0.j<OrionEligibilityRepository> jVar9, tk0.j<com.disney.wdpro.commons.x> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<OrionSelectTimeAnalyticsHelper> jVar12) {
        this.viewTypeFactoryProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.productAvailabilityRepositoryProvider = jVar3;
        this.guestsAndTimesUseCaseProvider = jVar4;
        this.planRepositoryProvider = jVar5;
        this.changePartyScreenNavigatorProvider = jVar6;
        this.selectATimeNavOutputsProvider = jVar7;
        this.guestsMapperProvider = jVar8;
        this.guestsRepositoryProvider = jVar9;
        this.timeProvider = jVar10;
        this.authenticationManagerProvider = jVar11;
        this.analyticsHelperProvider = jVar12;
    }

    public static OrionSelectATimeViewModel_Factory create(tk0.j<OrionSelectATimeViewTypeFactory> jVar, tk0.j<OrionScreenContentRepository<OrionSelectTimeScreenContent>> jVar2, tk0.j<OrionAvailabilityRepository> jVar3, tk0.j<OrionGetGuestsEligibilityAndTimesUseCase> jVar4, tk0.j<OrionPlanRepository> jVar5, tk0.j<OrionChangePartyScreenNavigator> jVar6, tk0.j<OrionSelectATimeNavOutputs> jVar7, tk0.j<OrionGuestModelToMAPartyGuestModelMapper> jVar8, tk0.j<OrionEligibilityRepository> jVar9, tk0.j<com.disney.wdpro.commons.x> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<OrionSelectTimeAnalyticsHelper> jVar12) {
        return new OrionSelectATimeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static OrionSelectATimeViewModel newInstance(OrionSelectATimeViewTypeFactory orionSelectATimeViewTypeFactory, OrionScreenContentRepository<OrionSelectTimeScreenContent> orionScreenContentRepository, OrionAvailabilityRepository orionAvailabilityRepository, OrionGetGuestsEligibilityAndTimesUseCase orionGetGuestsEligibilityAndTimesUseCase, OrionPlanRepository orionPlanRepository, OrionChangePartyScreenNavigator orionChangePartyScreenNavigator, OrionSelectATimeNavOutputs orionSelectATimeNavOutputs, OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper, OrionEligibilityRepository orionEligibilityRepository, com.disney.wdpro.commons.x xVar, com.disney.wdpro.httpclient.authentication.f fVar, OrionSelectTimeAnalyticsHelper orionSelectTimeAnalyticsHelper) {
        return new OrionSelectATimeViewModel(orionSelectATimeViewTypeFactory, orionScreenContentRepository, orionAvailabilityRepository, orionGetGuestsEligibilityAndTimesUseCase, orionPlanRepository, orionChangePartyScreenNavigator, orionSelectATimeNavOutputs, orionGuestModelToMAPartyGuestModelMapper, orionEligibilityRepository, xVar, fVar, orionSelectTimeAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectATimeViewModel m938get() {
        return newInstance((OrionSelectATimeViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionScreenContentRepository) this.contentRepositoryProvider.get(), (OrionAvailabilityRepository) this.productAvailabilityRepositoryProvider.get(), (OrionGetGuestsEligibilityAndTimesUseCase) this.guestsAndTimesUseCaseProvider.get(), (OrionPlanRepository) this.planRepositoryProvider.get(), (OrionChangePartyScreenNavigator) this.changePartyScreenNavigatorProvider.get(), (OrionSelectATimeNavOutputs) this.selectATimeNavOutputsProvider.get(), (OrionGuestModelToMAPartyGuestModelMapper) this.guestsMapperProvider.get(), (OrionEligibilityRepository) this.guestsRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (OrionSelectTimeAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
