package com.disney.wdpro.ma.das.ui.booking.party_selection.ui;

import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasBookingPartyScreenContentRepository;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepository;
import com.disney.wdpro.ma.das.ui.booking.jam.model.transformers.DasGuestModelToDasJamGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.booking.party_selection.analytics.DasPartySelectionAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.factory.DasBookingPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.model.DasGuestModelToReviewSelectionGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyViewModel_Factory implements dl0.e<DasBookingPartyViewModel> {
    private final dl0.j<MAPartySelectionAccessibilityManager> accessibilityManagerProvider;
    private final dl0.j<MAAccessibilityPartyMessageHelper> accessibilityMessageHelperProvider;
    private final dl0.j<DasPartySelectionAnalyticsHelper> analyticsHelperProvider;
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<DasDestination> dasDestinationProvider;
    private final dl0.j<DasGuestEligibilityRepository> dasGuestEligibilityRepositoryProvider;
    private final dl0.j<MAFacilityRepository> facilityRepositoryProvider;
    private final dl0.j<DasGuestModelToDasJamGuestModelTransformer> jamGuestModelTransformerProvider;
    private final dl0.j<DasGuestNameFormatter> nameFormatterProvider;
    private final dl0.j<Class<?>> navigationClassProvider;
    private final dl0.j<DasBookingPartyManager> partyManagerProvider;
    private final dl0.j<DasGuestModelToReviewSelectionGuestModelTransformer> reviewSelectionGuestModelTransformerProvider;
    private final dl0.j<DasGraphActionControllerWithBackNavigation> screenActionControllerProvider;
    private final dl0.j<DasBookingPartyScreenContentRepository> screenContentRepositoryProvider;
    private final dl0.j<FdsUserEligibilityCache> userEligibilityCacheProvider;
    private final dl0.j<DasBookingPartyViewTypeFactory> viewTypeFactoryProvider;

    private DasBookingPartyViewModel_Factory(dl0.j<n> jVar, dl0.j<DasBookingPartyViewTypeFactory> jVar2, dl0.j<DasBookingPartyScreenContentRepository> jVar3, dl0.j<MAFacilityRepository> jVar4, dl0.j<DasBookingPartyManager> jVar5, dl0.j<DasGraphActionControllerWithBackNavigation> jVar6, dl0.j<Class<?>> jVar7, dl0.j<DasGuestModelToDasJamGuestModelTransformer> jVar8, dl0.j<DasGuestModelToReviewSelectionGuestModelTransformer> jVar9, dl0.j<DasGuestEligibilityRepository> jVar10, dl0.j<FdsUserEligibilityCache> jVar11, dl0.j<MAPartySelectionAccessibilityManager> jVar12, dl0.j<MAAccessibilityPartyMessageHelper> jVar13, dl0.j<DasPartySelectionAnalyticsHelper> jVar14, dl0.j<DasGuestNameFormatter> jVar15, dl0.j<DasDestination> jVar16) {
        this.crashHelperProvider = jVar;
        this.viewTypeFactoryProvider = jVar2;
        this.screenContentRepositoryProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.partyManagerProvider = jVar5;
        this.screenActionControllerProvider = jVar6;
        this.navigationClassProvider = jVar7;
        this.jamGuestModelTransformerProvider = jVar8;
        this.reviewSelectionGuestModelTransformerProvider = jVar9;
        this.dasGuestEligibilityRepositoryProvider = jVar10;
        this.userEligibilityCacheProvider = jVar11;
        this.accessibilityManagerProvider = jVar12;
        this.accessibilityMessageHelperProvider = jVar13;
        this.analyticsHelperProvider = jVar14;
        this.nameFormatterProvider = jVar15;
        this.dasDestinationProvider = jVar16;
    }

    public static DasBookingPartyViewModel_Factory create(dl0.j<n> jVar, dl0.j<DasBookingPartyViewTypeFactory> jVar2, dl0.j<DasBookingPartyScreenContentRepository> jVar3, dl0.j<MAFacilityRepository> jVar4, dl0.j<DasBookingPartyManager> jVar5, dl0.j<DasGraphActionControllerWithBackNavigation> jVar6, dl0.j<Class<?>> jVar7, dl0.j<DasGuestModelToDasJamGuestModelTransformer> jVar8, dl0.j<DasGuestModelToReviewSelectionGuestModelTransformer> jVar9, dl0.j<DasGuestEligibilityRepository> jVar10, dl0.j<FdsUserEligibilityCache> jVar11, dl0.j<MAPartySelectionAccessibilityManager> jVar12, dl0.j<MAAccessibilityPartyMessageHelper> jVar13, dl0.j<DasPartySelectionAnalyticsHelper> jVar14, dl0.j<DasGuestNameFormatter> jVar15, dl0.j<DasDestination> jVar16) {
        return new DasBookingPartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static DasBookingPartyViewModel newInstance(n nVar, DasBookingPartyViewTypeFactory dasBookingPartyViewTypeFactory, DasBookingPartyScreenContentRepository dasBookingPartyScreenContentRepository, MAFacilityRepository mAFacilityRepository, DasBookingPartyManager dasBookingPartyManager, DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigation, Class<?> cls, DasGuestModelToDasJamGuestModelTransformer dasGuestModelToDasJamGuestModelTransformer, DasGuestModelToReviewSelectionGuestModelTransformer dasGuestModelToReviewSelectionGuestModelTransformer, DasGuestEligibilityRepository dasGuestEligibilityRepository, FdsUserEligibilityCache fdsUserEligibilityCache, MAPartySelectionAccessibilityManager mAPartySelectionAccessibilityManager, MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper, DasPartySelectionAnalyticsHelper dasPartySelectionAnalyticsHelper, DasGuestNameFormatter dasGuestNameFormatter, DasDestination dasDestination) {
        return new DasBookingPartyViewModel(nVar, dasBookingPartyViewTypeFactory, dasBookingPartyScreenContentRepository, mAFacilityRepository, dasBookingPartyManager, dasGraphActionControllerWithBackNavigation, cls, dasGuestModelToDasJamGuestModelTransformer, dasGuestModelToReviewSelectionGuestModelTransformer, dasGuestEligibilityRepository, fdsUserEligibilityCache, mAPartySelectionAccessibilityManager, mAAccessibilityPartyMessageHelper, dasPartySelectionAnalyticsHelper, dasGuestNameFormatter, dasDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyViewModel m104get() {
        return newInstance((n) this.crashHelperProvider.get(), (DasBookingPartyViewTypeFactory) this.viewTypeFactoryProvider.get(), (DasBookingPartyScreenContentRepository) this.screenContentRepositoryProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (DasBookingPartyManager) this.partyManagerProvider.get(), (DasGraphActionControllerWithBackNavigation) this.screenActionControllerProvider.get(), (Class) this.navigationClassProvider.get(), (DasGuestModelToDasJamGuestModelTransformer) this.jamGuestModelTransformerProvider.get(), (DasGuestModelToReviewSelectionGuestModelTransformer) this.reviewSelectionGuestModelTransformerProvider.get(), (DasGuestEligibilityRepository) this.dasGuestEligibilityRepositoryProvider.get(), (FdsUserEligibilityCache) this.userEligibilityCacheProvider.get(), (MAPartySelectionAccessibilityManager) this.accessibilityManagerProvider.get(), (MAAccessibilityPartyMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasPartySelectionAnalyticsHelper) this.analyticsHelperProvider.get(), (DasGuestNameFormatter) this.nameFormatterProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
