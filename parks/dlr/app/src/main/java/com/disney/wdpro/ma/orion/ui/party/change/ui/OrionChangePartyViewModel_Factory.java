package com.disney.wdpro.ma.orion.ui.party.change.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionSegmentToMAPricingSegmentsSectionDataMapper;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionFinishChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyViewModel_Factory implements tk0.e<OrionChangePartyViewModel> {
    private final j<OrionPartyAccessibilityEligibleGuestHelper> accessibilityEligibleGuestHelperProvider;
    private final j<OrionChangePartyAnalyticsHelper> analyticsHelperProvider;
    private final j<MAScreenContentRepository<OrionPartySelectionScreenContent>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<OrionFinishChangePartyActivityHelper> finishChangePartyActivityHelperProvider;
    private final j<OrionGuestToOrionPartySelectUIMapper> mapperProvider;
    private final j<OrionMaxPartyLimiter> maxPartyLimiterProvider;
    private final j<OrionGuestsRepository> orionGuestsRepositoryProvider;
    private final j<OrionSegmentToMAPricingSegmentsSectionDataMapper> orionSegmentsMapperProvider;
    private final j<OrionPartyManager> partyManagerProvider;
    private final j<OrionPartyProductFlowFactory> productFlowFactoryProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<x> timeProvider;
    private final j<OrionUnableToDisplayScreenFactory> unableToDisplayScreenFactoryProvider;
    private final j<OrionPartyViewTypeFactoryProvider> viewTypeFactoryProvider;

    private OrionChangePartyViewModel_Factory(j<x> jVar, j<OrionPartyManager> jVar2, j<OrionMaxPartyLimiter> jVar3, j<MAScreenContentRepository<OrionPartySelectionScreenContent>> jVar4, j<l> jVar5, j<OrionGuestsRepository> jVar6, j<OrionPartyViewTypeFactoryProvider> jVar7, j<OrionPartyProductFlowFactory> jVar8, j<OrionUnableToDisplayScreenFactory> jVar9, j<o> jVar10, j<OrionChangePartyAnalyticsHelper> jVar11, j<OrionGuestToOrionPartySelectUIMapper> jVar12, j<OrionPartyAccessibilityEligibleGuestHelper> jVar13, j<OrionFinishChangePartyActivityHelper> jVar14, j<ScreenNavigationHelper> jVar15, j<OrionExternalDeepLinkFactory> jVar16, j<OrionSegmentToMAPricingSegmentsSectionDataMapper> jVar17) {
        this.timeProvider = jVar;
        this.partyManagerProvider = jVar2;
        this.maxPartyLimiterProvider = jVar3;
        this.contentRepositoryProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.orionGuestsRepositoryProvider = jVar6;
        this.viewTypeFactoryProvider = jVar7;
        this.productFlowFactoryProvider = jVar8;
        this.unableToDisplayScreenFactoryProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.analyticsHelperProvider = jVar11;
        this.mapperProvider = jVar12;
        this.accessibilityEligibleGuestHelperProvider = jVar13;
        this.finishChangePartyActivityHelperProvider = jVar14;
        this.screenNavigationHelperProvider = jVar15;
        this.deepLinkFactoryProvider = jVar16;
        this.orionSegmentsMapperProvider = jVar17;
    }

    public static OrionChangePartyViewModel_Factory create(j<x> jVar, j<OrionPartyManager> jVar2, j<OrionMaxPartyLimiter> jVar3, j<MAScreenContentRepository<OrionPartySelectionScreenContent>> jVar4, j<l> jVar5, j<OrionGuestsRepository> jVar6, j<OrionPartyViewTypeFactoryProvider> jVar7, j<OrionPartyProductFlowFactory> jVar8, j<OrionUnableToDisplayScreenFactory> jVar9, j<o> jVar10, j<OrionChangePartyAnalyticsHelper> jVar11, j<OrionGuestToOrionPartySelectUIMapper> jVar12, j<OrionPartyAccessibilityEligibleGuestHelper> jVar13, j<OrionFinishChangePartyActivityHelper> jVar14, j<ScreenNavigationHelper> jVar15, j<OrionExternalDeepLinkFactory> jVar16, j<OrionSegmentToMAPricingSegmentsSectionDataMapper> jVar17) {
        return new OrionChangePartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static OrionChangePartyViewModel newInstance(x xVar, OrionPartyManager orionPartyManager, OrionMaxPartyLimiter orionMaxPartyLimiter, MAScreenContentRepository<OrionPartySelectionScreenContent> mAScreenContentRepository, l lVar, OrionGuestsRepository orionGuestsRepository, OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider, OrionPartyProductFlowFactory orionPartyProductFlowFactory, OrionUnableToDisplayScreenFactory orionUnableToDisplayScreenFactory, o oVar, OrionChangePartyAnalyticsHelper orionChangePartyAnalyticsHelper, OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper, OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, OrionFinishChangePartyActivityHelper orionFinishChangePartyActivityHelper, ScreenNavigationHelper screenNavigationHelper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, OrionSegmentToMAPricingSegmentsSectionDataMapper orionSegmentToMAPricingSegmentsSectionDataMapper) {
        return new OrionChangePartyViewModel(xVar, orionPartyManager, orionMaxPartyLimiter, mAScreenContentRepository, lVar, orionGuestsRepository, orionPartyViewTypeFactoryProvider, orionPartyProductFlowFactory, orionUnableToDisplayScreenFactory, oVar, orionChangePartyAnalyticsHelper, orionGuestToOrionPartySelectUIMapper, orionPartyAccessibilityEligibleGuestHelper, orionFinishChangePartyActivityHelper, screenNavigationHelper, orionExternalDeepLinkFactory, orionSegmentToMAPricingSegmentsSectionDataMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyViewModel m637get() {
        return newInstance((x) this.timeProvider.get(), (OrionPartyManager) this.partyManagerProvider.get(), (OrionMaxPartyLimiter) this.maxPartyLimiterProvider.get(), (MAScreenContentRepository) this.contentRepositoryProvider.get(), (l) this.facilityRepositoryProvider.get(), (OrionGuestsRepository) this.orionGuestsRepositoryProvider.get(), (OrionPartyViewTypeFactoryProvider) this.viewTypeFactoryProvider.get(), (OrionPartyProductFlowFactory) this.productFlowFactoryProvider.get(), (OrionUnableToDisplayScreenFactory) this.unableToDisplayScreenFactoryProvider.get(), (o) this.crashHelperProvider.get(), (OrionChangePartyAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionGuestToOrionPartySelectUIMapper) this.mapperProvider.get(), (OrionPartyAccessibilityEligibleGuestHelper) this.accessibilityEligibleGuestHelperProvider.get(), (OrionFinishChangePartyActivityHelper) this.finishChangePartyActivityHelperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (OrionSegmentToMAPricingSegmentsSectionDataMapper) this.orionSegmentsMapperProvider.get());
    }
}
