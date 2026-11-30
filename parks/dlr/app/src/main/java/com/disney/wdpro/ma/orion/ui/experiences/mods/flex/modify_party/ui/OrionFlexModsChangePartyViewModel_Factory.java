package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui;

import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyScreenContent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsChangePartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.accessibility.OrionFlexModsPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyCTAsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyPageLoadAnalytics;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.mappers.OrionGuestToOrionFlexModsPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFinishFlexModsChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyViewModel_Factory implements tk0.e<OrionFlexModsChangePartyViewModel> {
    private final j<OrionFlexModsPartyAccessibilityEligibleGuestHelper> accessibilityEligibleGuestHelperProvider;
    private final j<MAScreenContentRepository<OrionFlexModsModifyPartyScreenContent>> contentRepositoryProvider;
    private final j<OrionFlexModsChangePartyCTAsAnalyticsHelper> ctasAnalyticsHelperProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<OrionFinishFlexModsChangePartyActivityHelper> finishChangePartyActivityHelperProvider;
    private final j<OrionGuestToOrionFlexModsPartySelectUIMapper> mapperProvider;
    private final j<OrionMaxPartyLimiter> maxPartyLimiterProvider;
    private final j<OrionFlexModsChangePartyPageLoadAnalytics> pageLoadAnalyticsProvider;
    private final j<OrionPartyManager> partyManagerProvider;
    private final j<OrionUnableToDisplayScreenFactory> unableToDisplayScreenFactoryProvider;
    private final j<OrionFlexModsChangePartyViewTypeFactoryProvider> viewTypeFactoryProvider;

    private OrionFlexModsChangePartyViewModel_Factory(j<OrionPartyManager> jVar, j<OrionMaxPartyLimiter> jVar2, j<MAScreenContentRepository<OrionFlexModsModifyPartyScreenContent>> jVar3, j<MAFacilityRepository> jVar4, j<OrionFlexModsChangePartyViewTypeFactoryProvider> jVar5, j<OrionUnableToDisplayScreenFactory> jVar6, j<OrionGuestToOrionFlexModsPartySelectUIMapper> jVar7, j<OrionFlexModsPartyAccessibilityEligibleGuestHelper> jVar8, j<OrionFinishFlexModsChangePartyActivityHelper> jVar9, j<OrionFlexModsChangePartyPageLoadAnalytics> jVar10, j<OrionFlexModsChangePartyCTAsAnalyticsHelper> jVar11) {
        this.partyManagerProvider = jVar;
        this.maxPartyLimiterProvider = jVar2;
        this.contentRepositoryProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.viewTypeFactoryProvider = jVar5;
        this.unableToDisplayScreenFactoryProvider = jVar6;
        this.mapperProvider = jVar7;
        this.accessibilityEligibleGuestHelperProvider = jVar8;
        this.finishChangePartyActivityHelperProvider = jVar9;
        this.pageLoadAnalyticsProvider = jVar10;
        this.ctasAnalyticsHelperProvider = jVar11;
    }

    public static OrionFlexModsChangePartyViewModel_Factory create(j<OrionPartyManager> jVar, j<OrionMaxPartyLimiter> jVar2, j<MAScreenContentRepository<OrionFlexModsModifyPartyScreenContent>> jVar3, j<MAFacilityRepository> jVar4, j<OrionFlexModsChangePartyViewTypeFactoryProvider> jVar5, j<OrionUnableToDisplayScreenFactory> jVar6, j<OrionGuestToOrionFlexModsPartySelectUIMapper> jVar7, j<OrionFlexModsPartyAccessibilityEligibleGuestHelper> jVar8, j<OrionFinishFlexModsChangePartyActivityHelper> jVar9, j<OrionFlexModsChangePartyPageLoadAnalytics> jVar10, j<OrionFlexModsChangePartyCTAsAnalyticsHelper> jVar11) {
        return new OrionFlexModsChangePartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static OrionFlexModsChangePartyViewModel newInstance(OrionPartyManager orionPartyManager, OrionMaxPartyLimiter orionMaxPartyLimiter, MAScreenContentRepository<OrionFlexModsModifyPartyScreenContent> mAScreenContentRepository, MAFacilityRepository mAFacilityRepository, OrionFlexModsChangePartyViewTypeFactoryProvider orionFlexModsChangePartyViewTypeFactoryProvider, OrionUnableToDisplayScreenFactory orionUnableToDisplayScreenFactory, OrionGuestToOrionFlexModsPartySelectUIMapper orionGuestToOrionFlexModsPartySelectUIMapper, OrionFlexModsPartyAccessibilityEligibleGuestHelper orionFlexModsPartyAccessibilityEligibleGuestHelper, OrionFinishFlexModsChangePartyActivityHelper orionFinishFlexModsChangePartyActivityHelper, OrionFlexModsChangePartyPageLoadAnalytics orionFlexModsChangePartyPageLoadAnalytics, OrionFlexModsChangePartyCTAsAnalyticsHelper orionFlexModsChangePartyCTAsAnalyticsHelper) {
        return new OrionFlexModsChangePartyViewModel(orionPartyManager, orionMaxPartyLimiter, mAScreenContentRepository, mAFacilityRepository, orionFlexModsChangePartyViewTypeFactoryProvider, orionUnableToDisplayScreenFactory, orionGuestToOrionFlexModsPartySelectUIMapper, orionFlexModsPartyAccessibilityEligibleGuestHelper, orionFinishFlexModsChangePartyActivityHelper, orionFlexModsChangePartyPageLoadAnalytics, orionFlexModsChangePartyCTAsAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsChangePartyViewModel m348get() {
        return newInstance((OrionPartyManager) this.partyManagerProvider.get(), (OrionMaxPartyLimiter) this.maxPartyLimiterProvider.get(), (MAScreenContentRepository) this.contentRepositoryProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionFlexModsChangePartyViewTypeFactoryProvider) this.viewTypeFactoryProvider.get(), (OrionUnableToDisplayScreenFactory) this.unableToDisplayScreenFactoryProvider.get(), (OrionGuestToOrionFlexModsPartySelectUIMapper) this.mapperProvider.get(), (OrionFlexModsPartyAccessibilityEligibleGuestHelper) this.accessibilityEligibleGuestHelperProvider.get(), (OrionFinishFlexModsChangePartyActivityHelper) this.finishChangePartyActivityHelperProvider.get(), (OrionFlexModsChangePartyPageLoadAnalytics) this.pageLoadAnalyticsProvider.get(), (OrionFlexModsChangePartyCTAsAnalyticsHelper) this.ctasAnalyticsHelperProvider.get());
    }
}
