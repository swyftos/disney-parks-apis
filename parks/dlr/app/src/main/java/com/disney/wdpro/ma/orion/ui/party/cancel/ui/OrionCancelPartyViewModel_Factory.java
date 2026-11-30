package com.disney.wdpro.ma.orion.ui.party.cancel.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContentRepository;
import com.disney.wdpro.ma.orion.domain.repositories.cancel.CancelPlansRepository;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyViewModel_Factory implements tk0.e<OrionCancelPartyViewModel> {
    private final j<OrionPartyAccessibilityEligibleGuestHelper> accessibilityEligibleGuestHelperProvider;
    private final j<OrionCancelPartyAnalyticsHelper> analyticsHelperProvider;
    private final j<CancelPlansRepository> cancelPlansRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADetailsEntitlementRepository> entitlementRepositoryProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<OrionPartyGuestNameFormatter> nameFormatterProvider;
    private final j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final j<OrionCancelPartyManager> partyManagerProvider;
    private final j<OrionPartyProductFlowFactory> productFlowFactoryProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<OrionCancelPartyScreenContentRepository> screenContentRepositoryProvider;
    private final j<x> timeProvider;
    private final j<OrionPartyViewTypeFactoryProvider> viewTypeFactoryProvider;

    private OrionCancelPartyViewModel_Factory(j<x> jVar, j<OrionCancelPartyScreenContentRepository> jVar2, j<MAFacilityRepository> jVar3, j<MADetailsEntitlementRepository> jVar4, j<CancelPlansRepository> jVar5, j<o> jVar6, j<OrionCancelPartyAnalyticsHelper> jVar7, j<OrionCancelPartyManager> jVar8, j<OrionPartyViewTypeFactoryProvider> jVar9, j<OrionPartyProductFlowFactory> jVar10, j<OrionPartyGuestNameFormatter> jVar11, j<OrionPartyScreenConfig> jVar12, j<OrionPartyAccessibilityEligibleGuestHelper> jVar13, j<OrionGenieOnboarding> jVar14) {
        this.timeProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.entitlementRepositoryProvider = jVar4;
        this.cancelPlansRepositoryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.partyManagerProvider = jVar8;
        this.viewTypeFactoryProvider = jVar9;
        this.productFlowFactoryProvider = jVar10;
        this.nameFormatterProvider = jVar11;
        this.screenConfigProvider = jVar12;
        this.accessibilityEligibleGuestHelperProvider = jVar13;
        this.orionGenieOnboardingProvider = jVar14;
    }

    public static OrionCancelPartyViewModel_Factory create(j<x> jVar, j<OrionCancelPartyScreenContentRepository> jVar2, j<MAFacilityRepository> jVar3, j<MADetailsEntitlementRepository> jVar4, j<CancelPlansRepository> jVar5, j<o> jVar6, j<OrionCancelPartyAnalyticsHelper> jVar7, j<OrionCancelPartyManager> jVar8, j<OrionPartyViewTypeFactoryProvider> jVar9, j<OrionPartyProductFlowFactory> jVar10, j<OrionPartyGuestNameFormatter> jVar11, j<OrionPartyScreenConfig> jVar12, j<OrionPartyAccessibilityEligibleGuestHelper> jVar13, j<OrionGenieOnboarding> jVar14) {
        return new OrionCancelPartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static OrionCancelPartyViewModel newInstance(x xVar, OrionCancelPartyScreenContentRepository orionCancelPartyScreenContentRepository, MAFacilityRepository mAFacilityRepository, MADetailsEntitlementRepository mADetailsEntitlementRepository, CancelPlansRepository cancelPlansRepository, o oVar, OrionCancelPartyAnalyticsHelper orionCancelPartyAnalyticsHelper, OrionCancelPartyManager orionCancelPartyManager, OrionPartyViewTypeFactoryProvider orionPartyViewTypeFactoryProvider, OrionPartyProductFlowFactory orionPartyProductFlowFactory, OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, OrionPartyScreenConfig orionPartyScreenConfig, OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, OrionGenieOnboarding orionGenieOnboarding) {
        return new OrionCancelPartyViewModel(xVar, orionCancelPartyScreenContentRepository, mAFacilityRepository, mADetailsEntitlementRepository, cancelPlansRepository, oVar, orionCancelPartyAnalyticsHelper, orionCancelPartyManager, orionPartyViewTypeFactoryProvider, orionPartyProductFlowFactory, orionPartyGuestNameFormatter, orionPartyScreenConfig, orionPartyAccessibilityEligibleGuestHelper, orionGenieOnboarding);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyViewModel m615get() {
        return newInstance((x) this.timeProvider.get(), (OrionCancelPartyScreenContentRepository) this.screenContentRepositoryProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (MADetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (CancelPlansRepository) this.cancelPlansRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (OrionCancelPartyAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionCancelPartyManager) this.partyManagerProvider.get(), (OrionPartyViewTypeFactoryProvider) this.viewTypeFactoryProvider.get(), (OrionPartyProductFlowFactory) this.productFlowFactoryProvider.get(), (OrionPartyGuestNameFormatter) this.nameFormatterProvider.get(), (OrionPartyScreenConfig) this.screenConfigProvider.get(), (OrionPartyAccessibilityEligibleGuestHelper) this.accessibilityEligibleGuestHelperProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get());
    }
}
