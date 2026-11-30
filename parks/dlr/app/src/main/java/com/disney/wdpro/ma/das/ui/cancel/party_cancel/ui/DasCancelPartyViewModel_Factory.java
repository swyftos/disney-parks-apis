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

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyViewModel_Factory implements tk0.e<DasCancelPartyViewModel> {
    private final tk0.j<MAPartySelectionAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<MAAccessibilityPartyMessageHelper> accessibilityMessageHelperProvider;
    private final tk0.j<DasGuestAccountTypeHelper> accountTypeHelperProvider;
    private final tk0.j<DasPartyCancelAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<CancelPlansRepository> cancelPlansRepositoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DasDestination> dasDestinationProvider;
    private final tk0.j<DasEntitlementDetailRepository> entitlementDetailRepositoryProvider;
    private final tk0.j<MADetailsEntitlementRepository> entitlementRepositoryProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<DasGuestImageAssetHelper> guestImageAssetHelperProvider;
    private final tk0.j<HkdlDasFacilityLookup> hkdlDasFacilityLookupProvider;
    private final tk0.j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final tk0.j<DasGuestNameFormatter> nameFormatterProvider;
    private final tk0.j<DasCancelPartyManager> partyManagerProvider;
    private final tk0.j<DasCancelPartyScreenConfig> screenConfigProvider;
    private final tk0.j<DasCancelPartyScreenContentRepository> screenContentRepositoryProvider;
    private final tk0.j<DasCancelPartyViewTypeFactory> viewTypeFactoryProvider;

    private DasCancelPartyViewModel_Factory(tk0.j<DasCancelPartyViewTypeFactory> jVar, tk0.j<DasCancelPartyScreenContentRepository> jVar2, tk0.j<yn.l> jVar3, tk0.j<HkdlDasFacilityLookup> jVar4, tk0.j<DasCancelPartyManager> jVar5, tk0.j<MADetailsEntitlementRepository> jVar6, tk0.j<DasEntitlementDetailRepository> jVar7, tk0.j<CancelPlansRepository> jVar8, tk0.j<com.disney.wdpro.analytics.o> jVar9, tk0.j<DasGuestAccountTypeHelper> jVar10, tk0.j<DasGuestNameFormatter> jVar11, tk0.j<DasGuestImageAssetHelper> jVar12, tk0.j<MAPartySelectionAccessibilityManager> jVar13, tk0.j<MAAccessibilityPartyMessageHelper> jVar14, tk0.j<DasPartyCancelAnalyticsHelper> jVar15, tk0.j<DasCancelPartyScreenConfig> jVar16, tk0.j<DasDestination> jVar17, tk0.j<MAParkAppConfiguration> jVar18) {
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

    public static DasCancelPartyViewModel_Factory create(tk0.j<DasCancelPartyViewTypeFactory> jVar, tk0.j<DasCancelPartyScreenContentRepository> jVar2, tk0.j<yn.l> jVar3, tk0.j<HkdlDasFacilityLookup> jVar4, tk0.j<DasCancelPartyManager> jVar5, tk0.j<MADetailsEntitlementRepository> jVar6, tk0.j<DasEntitlementDetailRepository> jVar7, tk0.j<CancelPlansRepository> jVar8, tk0.j<com.disney.wdpro.analytics.o> jVar9, tk0.j<DasGuestAccountTypeHelper> jVar10, tk0.j<DasGuestNameFormatter> jVar11, tk0.j<DasGuestImageAssetHelper> jVar12, tk0.j<MAPartySelectionAccessibilityManager> jVar13, tk0.j<MAAccessibilityPartyMessageHelper> jVar14, tk0.j<DasPartyCancelAnalyticsHelper> jVar15, tk0.j<DasCancelPartyScreenConfig> jVar16, tk0.j<DasDestination> jVar17, tk0.j<MAParkAppConfiguration> jVar18) {
        return new DasCancelPartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static DasCancelPartyViewModel newInstance(DasCancelPartyViewTypeFactory dasCancelPartyViewTypeFactory, DasCancelPartyScreenContentRepository dasCancelPartyScreenContentRepository, yn.l lVar, HkdlDasFacilityLookup hkdlDasFacilityLookup, DasCancelPartyManager dasCancelPartyManager, MADetailsEntitlementRepository mADetailsEntitlementRepository, DasEntitlementDetailRepository dasEntitlementDetailRepository, CancelPlansRepository cancelPlansRepository, com.disney.wdpro.analytics.o oVar, DasGuestAccountTypeHelper dasGuestAccountTypeHelper, DasGuestNameFormatter dasGuestNameFormatter, DasGuestImageAssetHelper dasGuestImageAssetHelper, MAPartySelectionAccessibilityManager mAPartySelectionAccessibilityManager, MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper, DasPartyCancelAnalyticsHelper dasPartyCancelAnalyticsHelper, DasCancelPartyScreenConfig dasCancelPartyScreenConfig, DasDestination dasDestination, MAParkAppConfiguration mAParkAppConfiguration) {
        return new DasCancelPartyViewModel(dasCancelPartyViewTypeFactory, dasCancelPartyScreenContentRepository, lVar, hkdlDasFacilityLookup, dasCancelPartyManager, mADetailsEntitlementRepository, dasEntitlementDetailRepository, cancelPlansRepository, oVar, dasGuestAccountTypeHelper, dasGuestNameFormatter, dasGuestImageAssetHelper, mAPartySelectionAccessibilityManager, mAAccessibilityPartyMessageHelper, dasPartyCancelAnalyticsHelper, dasCancelPartyScreenConfig, dasDestination, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyViewModel m114get() {
        return newInstance((DasCancelPartyViewTypeFactory) this.viewTypeFactoryProvider.get(), (DasCancelPartyScreenContentRepository) this.screenContentRepositoryProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (HkdlDasFacilityLookup) this.hkdlDasFacilityLookupProvider.get(), (DasCancelPartyManager) this.partyManagerProvider.get(), (MADetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (DasEntitlementDetailRepository) this.entitlementDetailRepositoryProvider.get(), (CancelPlansRepository) this.cancelPlansRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (DasGuestAccountTypeHelper) this.accountTypeHelperProvider.get(), (DasGuestNameFormatter) this.nameFormatterProvider.get(), (DasGuestImageAssetHelper) this.guestImageAssetHelperProvider.get(), (MAPartySelectionAccessibilityManager) this.accessibilityManagerProvider.get(), (MAAccessibilityPartyMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasPartyCancelAnalyticsHelper) this.analyticsHelperProvider.get(), (DasCancelPartyScreenConfig) this.screenConfigProvider.get(), (DasDestination) this.dasDestinationProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
