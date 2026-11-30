package com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui;

import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelPartyScreenContentRepository;
import com.disney.wdpro.ma.das.domain.common.DasGuestAccountTypeHelper;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepository;
import com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.DasPartyCancelAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.factory.DasCancelPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyViewModel_Factory implements dl0.e<DasCancelPartyViewModel> {
    private final dl0.j<MAPartySelectionAccessibilityManager> accessibilityManagerProvider;
    private final dl0.j<MAAccessibilityPartyMessageHelper> accessibilityMessageHelperProvider;
    private final dl0.j<DasGuestAccountTypeHelper> accountTypeHelperProvider;
    private final dl0.j<DasPartyCancelAnalyticsHelper> analyticsHelperProvider;
    private final dl0.j<CancelPlansRepository> cancelPlansRepositoryProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<DasDestination> dasDestinationProvider;
    private final dl0.j<DasEntitlementDetailRepository> entitlementDetailRepositoryProvider;
    private final dl0.j<MADetailsEntitlementRepository> entitlementRepositoryProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<DasGuestImageAssetHelper> guestImageAssetHelperProvider;
    private final dl0.j<HkdlDasFacilityLookup> hkdlDasFacilityLookupProvider;
    private final dl0.j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final dl0.j<DasGuestNameFormatter> nameFormatterProvider;
    private final dl0.j<DasCancelPartyManager> partyManagerProvider;
    private final dl0.j<DasCancelPartyScreenConfig> screenConfigProvider;
    private final dl0.j<DasCancelPartyScreenContentRepository> screenContentRepositoryProvider;
    private final dl0.j<DasCancelPartyViewTypeFactory> viewTypeFactoryProvider;

    private DasCancelPartyViewModel_Factory(dl0.j<DasCancelPartyViewTypeFactory> jVar, dl0.j<DasCancelPartyScreenContentRepository> jVar2, dl0.j<js.m> jVar3, dl0.j<HkdlDasFacilityLookup> jVar4, dl0.j<DasCancelPartyManager> jVar5, dl0.j<MADetailsEntitlementRepository> jVar6, dl0.j<DasEntitlementDetailRepository> jVar7, dl0.j<CancelPlansRepository> jVar8, dl0.j<qm.n> jVar9, dl0.j<DasGuestAccountTypeHelper> jVar10, dl0.j<DasGuestNameFormatter> jVar11, dl0.j<DasGuestImageAssetHelper> jVar12, dl0.j<MAPartySelectionAccessibilityManager> jVar13, dl0.j<MAAccessibilityPartyMessageHelper> jVar14, dl0.j<DasPartyCancelAnalyticsHelper> jVar15, dl0.j<DasCancelPartyScreenConfig> jVar16, dl0.j<DasDestination> jVar17, dl0.j<MAParkAppConfiguration> jVar18) {
        this.viewTypeFactoryProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.hkdlDasFacilityLookupProvider = jVar4;
        this.partyManagerProvider = jVar5;
        this.entitlementRepositoryProvider = jVar6;
        this.entitlementDetailRepositoryProvider = jVar7;
        this.cancelPlansRepositoryProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.accountTypeHelperProvider = jVar10;
        this.nameFormatterProvider = jVar11;
        this.guestImageAssetHelperProvider = jVar12;
        this.accessibilityManagerProvider = jVar13;
        this.accessibilityMessageHelperProvider = jVar14;
        this.analyticsHelperProvider = jVar15;
        this.screenConfigProvider = jVar16;
        this.dasDestinationProvider = jVar17;
        this.maParkAppConfigurationProvider = jVar18;
    }

    public static DasCancelPartyViewModel_Factory create(dl0.j<DasCancelPartyViewTypeFactory> jVar, dl0.j<DasCancelPartyScreenContentRepository> jVar2, dl0.j<js.m> jVar3, dl0.j<HkdlDasFacilityLookup> jVar4, dl0.j<DasCancelPartyManager> jVar5, dl0.j<MADetailsEntitlementRepository> jVar6, dl0.j<DasEntitlementDetailRepository> jVar7, dl0.j<CancelPlansRepository> jVar8, dl0.j<qm.n> jVar9, dl0.j<DasGuestAccountTypeHelper> jVar10, dl0.j<DasGuestNameFormatter> jVar11, dl0.j<DasGuestImageAssetHelper> jVar12, dl0.j<MAPartySelectionAccessibilityManager> jVar13, dl0.j<MAAccessibilityPartyMessageHelper> jVar14, dl0.j<DasPartyCancelAnalyticsHelper> jVar15, dl0.j<DasCancelPartyScreenConfig> jVar16, dl0.j<DasDestination> jVar17, dl0.j<MAParkAppConfiguration> jVar18) {
        return new DasCancelPartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static DasCancelPartyViewModel newInstance(DasCancelPartyViewTypeFactory dasCancelPartyViewTypeFactory, DasCancelPartyScreenContentRepository dasCancelPartyScreenContentRepository, js.m mVar, HkdlDasFacilityLookup hkdlDasFacilityLookup, DasCancelPartyManager dasCancelPartyManager, MADetailsEntitlementRepository mADetailsEntitlementRepository, DasEntitlementDetailRepository dasEntitlementDetailRepository, CancelPlansRepository cancelPlansRepository, qm.n nVar, DasGuestAccountTypeHelper dasGuestAccountTypeHelper, DasGuestNameFormatter dasGuestNameFormatter, DasGuestImageAssetHelper dasGuestImageAssetHelper, MAPartySelectionAccessibilityManager mAPartySelectionAccessibilityManager, MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper, DasPartyCancelAnalyticsHelper dasPartyCancelAnalyticsHelper, DasCancelPartyScreenConfig dasCancelPartyScreenConfig, DasDestination dasDestination, MAParkAppConfiguration mAParkAppConfiguration) {
        return new DasCancelPartyViewModel(dasCancelPartyViewTypeFactory, dasCancelPartyScreenContentRepository, mVar, hkdlDasFacilityLookup, dasCancelPartyManager, mADetailsEntitlementRepository, dasEntitlementDetailRepository, cancelPlansRepository, nVar, dasGuestAccountTypeHelper, dasGuestNameFormatter, dasGuestImageAssetHelper, mAPartySelectionAccessibilityManager, mAAccessibilityPartyMessageHelper, dasPartyCancelAnalyticsHelper, dasCancelPartyScreenConfig, dasDestination, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyViewModel m152get() {
        return newInstance((DasCancelPartyViewTypeFactory) this.viewTypeFactoryProvider.get(), (DasCancelPartyScreenContentRepository) this.screenContentRepositoryProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (HkdlDasFacilityLookup) this.hkdlDasFacilityLookupProvider.get(), (DasCancelPartyManager) this.partyManagerProvider.get(), (MADetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (DasEntitlementDetailRepository) this.entitlementDetailRepositoryProvider.get(), (CancelPlansRepository) this.cancelPlansRepositoryProvider.get(), (qm.n) this.crashHelperProvider.get(), (DasGuestAccountTypeHelper) this.accountTypeHelperProvider.get(), (DasGuestNameFormatter) this.nameFormatterProvider.get(), (DasGuestImageAssetHelper) this.guestImageAssetHelperProvider.get(), (MAPartySelectionAccessibilityManager) this.accessibilityManagerProvider.get(), (MAAccessibilityPartyMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasPartyCancelAnalyticsHelper) this.analyticsHelperProvider.get(), (DasCancelPartyScreenConfig) this.screenConfigProvider.get(), (DasDestination) this.dasDestinationProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
