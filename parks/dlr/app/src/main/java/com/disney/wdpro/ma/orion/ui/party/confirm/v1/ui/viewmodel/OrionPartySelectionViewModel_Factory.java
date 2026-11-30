package com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionGuestUi;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionViewModel_Factory implements e<OrionPartySelectionViewModel> {
    private final j<OrionPartyAccessibilityEligibleGuestHelper> accessibilityEligibleGuestHelperProvider;
    private final j<OrionPartyAnalyticsManager> analyticsManagerProvider;
    private final j<MAScreenContentRepository<OrionPartySelectionScreenContent>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<OrionGuestToOrionGuestUi> gustMapperProvider;
    private final j<OrionGuestToOrionPartySelectUIMapper> mapperProvider;
    private final j<OrionMaxPartyLimiter> maxPartyLimiterProvider;
    private final j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final j<OrionGuestsRepository> orionGuestsRepositoryProvider;
    private final j<OrionPartySelectionNavOutputs> orionPartySelectionNavOutputsProvider;
    private final j<OrionPartyManager> partyManagerProvider;
    private final j<OrionPartyProductFlowFactory> productFlowFactoryProvider;
    private final j<OrionPartyViewTypeFactoryProvider> screenFactoryProvider;
    private final j<x> timeProvider;
    private final j<OrionUnableToDisplayScreenFactory> unableToDisplayScreenFactoryProvider;

    private OrionPartySelectionViewModel_Factory(j<x> jVar, j<OrionPartyViewTypeFactoryProvider> jVar2, j<OrionUnableToDisplayScreenFactory> jVar3, j<OrionPartyManager> jVar4, j<l> jVar5, j<o> jVar6, j<OrionGuestsRepository> jVar7, j<OrionGuestToOrionPartySelectUIMapper> jVar8, j<OrionGuestToOrionGuestUi> jVar9, j<OrionPartyAnalyticsManager> jVar10, j<OrionGenieOnboarding> jVar11, j<MAScreenContentRepository<OrionPartySelectionScreenContent>> jVar12, j<OrionMaxPartyLimiter> jVar13, j<OrionPartyProductFlowFactory> jVar14, j<OrionPartySelectionNavOutputs> jVar15, j<OrionExternalDeepLinkFactory> jVar16, j<OrionPartyAccessibilityEligibleGuestHelper> jVar17) {
        this.timeProvider = jVar;
        this.screenFactoryProvider = jVar2;
        this.unableToDisplayScreenFactoryProvider = jVar3;
        this.partyManagerProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.orionGuestsRepositoryProvider = jVar7;
        this.mapperProvider = jVar8;
        this.gustMapperProvider = jVar9;
        this.analyticsManagerProvider = jVar10;
        this.orionGenieOnboardingProvider = jVar11;
        this.contentRepositoryProvider = jVar12;
        this.maxPartyLimiterProvider = jVar13;
        this.productFlowFactoryProvider = jVar14;
        this.orionPartySelectionNavOutputsProvider = jVar15;
        this.deepLinkFactoryProvider = jVar16;
        this.accessibilityEligibleGuestHelperProvider = jVar17;
    }

    public static OrionPartySelectionViewModel_Factory create(j<x> jVar, j<OrionPartyViewTypeFactoryProvider> jVar2, j<OrionUnableToDisplayScreenFactory> jVar3, j<OrionPartyManager> jVar4, j<l> jVar5, j<o> jVar6, j<OrionGuestsRepository> jVar7, j<OrionGuestToOrionPartySelectUIMapper> jVar8, j<OrionGuestToOrionGuestUi> jVar9, j<OrionPartyAnalyticsManager> jVar10, j<OrionGenieOnboarding> jVar11, j<MAScreenContentRepository<OrionPartySelectionScreenContent>> jVar12, j<OrionMaxPartyLimiter> jVar13, j<OrionPartyProductFlowFactory> jVar14, j<OrionPartySelectionNavOutputs> jVar15, j<OrionExternalDeepLinkFactory> jVar16, j<OrionPartyAccessibilityEligibleGuestHelper> jVar17) {
        return new OrionPartySelectionViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static OrionPartySelectionViewModel newInstance(x xVar, OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider, OrionUnableToDisplayScreenFactory orionUnableToDisplayScreenFactory, OrionPartyManager orionPartyManager, l lVar, o oVar, OrionGuestsRepository orionGuestsRepository, OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper, OrionGuestToOrionGuestUi orionGuestToOrionGuestUi, OrionPartyAnalyticsManager orionPartyAnalyticsManager, OrionGenieOnboarding orionGenieOnboarding, MAScreenContentRepository<OrionPartySelectionScreenContent> mAScreenContentRepository, OrionMaxPartyLimiter orionMaxPartyLimiter, OrionPartyProductFlowFactory orionPartyProductFlowFactory, OrionPartySelectionNavOutputs orionPartySelectionNavOutputs, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper) {
        return new OrionPartySelectionViewModel(xVar, orionPartyViewTypeFactoryProvider, orionUnableToDisplayScreenFactory, orionPartyManager, lVar, oVar, orionGuestsRepository, orionGuestToOrionPartySelectUIMapper, orionGuestToOrionGuestUi, orionPartyAnalyticsManager, orionGenieOnboarding, mAScreenContentRepository, orionMaxPartyLimiter, orionPartyProductFlowFactory, orionPartySelectionNavOutputs, orionExternalDeepLinkFactory, orionPartyAccessibilityEligibleGuestHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartySelectionViewModel m691get() {
        return newInstance((x) this.timeProvider.get(), (OrionPartyViewTypeFactoryProvider) this.screenFactoryProvider.get(), (OrionUnableToDisplayScreenFactory) this.unableToDisplayScreenFactoryProvider.get(), (OrionPartyManager) this.partyManagerProvider.get(), (l) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (OrionGuestsRepository) this.orionGuestsRepositoryProvider.get(), (OrionGuestToOrionPartySelectUIMapper) this.mapperProvider.get(), (OrionGuestToOrionGuestUi) this.gustMapperProvider.get(), (OrionPartyAnalyticsManager) this.analyticsManagerProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get(), (MAScreenContentRepository) this.contentRepositoryProvider.get(), (OrionMaxPartyLimiter) this.maxPartyLimiterProvider.get(), (OrionPartyProductFlowFactory) this.productFlowFactoryProvider.get(), (OrionPartySelectionNavOutputs) this.orionPartySelectionNavOutputsProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (OrionPartyAccessibilityEligibleGuestHelper) this.accessibilityEligibleGuestHelperProvider.get());
    }
}
