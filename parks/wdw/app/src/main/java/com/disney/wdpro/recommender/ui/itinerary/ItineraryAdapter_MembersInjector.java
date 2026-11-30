package com.disney.wdpro.recommender.ui.itinerary;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderDayOfArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderLLBundleBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPreArrivalReminderCardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderPremierPassBannerAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.factory.RecommenderLLBundleBannerUIItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory.RecommenderPremierBannerUIItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderItineraryAppliesForHeaderUseCase;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryAdapter_MembersInjector implements im0.b<ItineraryAdapter> {
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<RecommenderItineraryAppliesForHeaderUseCase> appliesForHeaderUseCaseProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<FacilityManager> facilityManagerProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<RecommenderMapDetailsProvider> genieMapDetailsProvider;
    private final jm0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final jm0.j<RecommenderDayOfArrivalReminderCardAnalyticsHelper> recommenderDayOfArrivalReminderCardAnalyticsHelperProvider;
    private final jm0.j<RecommenderLLBundleBannerAnalyticsHelper> recommenderLLBundleBannerAnalyticsHelperProvider;
    private final jm0.j<RecommenderLLBundleBannerUIItemFactoryProvider> recommenderLLBundleBannerUIItemFactoryProvider;
    private final jm0.j<RecommenderPremierBannerUIItemFactoryProvider> recommenderLLPremierBannerUIItemFactoryProvider;
    private final jm0.j<RecommenderPreArrivalReminderCardAnalyticsHelper> recommenderPreArrivalReminderCardAnalyticsHelperProvider;
    private final jm0.j<RecommenderPremierPassBannerAnalyticsHelper> recommenderPremierPassBannerAnalyticsHelperProvider;
    private final jm0.j<RecommenderRACardAnalyticsHelper> recommenderRACardAnalyticsHelperProvider;
    private final jm0.j<RecommenderRAUIItemFactory> recommenderRAUIRecommenderItemFactoryProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final jm0.j<SharedPreferences> sharedPreferencesProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<DineWalkUpListDataStorageManager> walkupListDataStorageManagerProvider;

    private ItineraryAdapter_MembersInjector(jm0.j<oo.m> jVar, jm0.j<SharedPreferences> jVar2, jm0.j<LinkedGuestUtils> jVar3, jm0.j<RecommenderThemer> jVar4, jm0.j<RecommenderRAUIItemFactory> jVar5, jm0.j<RecommenderLLBundleBannerUIItemFactoryProvider> jVar6, jm0.j<RecommenderPremierBannerUIItemFactoryProvider> jVar7, jm0.j<OppDataStorageManager> jVar8, jm0.j<DineWalkUpListDataStorageManager> jVar9, jm0.j<AuthenticationManager> jVar10, jm0.j<x> jVar11, jm0.j<AnalyticsUtils> jVar12, jm0.j<ItineraryAnalytics> jVar13, jm0.j<com.disney.wdpro.commons.utils.a> jVar14, jm0.j<RecommenderMapDetailsProvider> jVar15, jm0.j<DestinationCode> jVar16, jm0.j<FacilityManager> jVar17, jm0.j<RecommenderDayOfArrivalReminderCardAnalyticsHelper> jVar18, jm0.j<RecommenderPreArrivalReminderCardAnalyticsHelper> jVar19, jm0.j<RecommenderRACardAnalyticsHelper> jVar20, jm0.j<RecommenderPremierPassBannerAnalyticsHelper> jVar21, jm0.j<RecommenderLLBundleBannerAnalyticsHelper> jVar22, jm0.j<RecommenderItineraryAppliesForHeaderUseCase> jVar23, jm0.j<MAAssetTypeRendererFactory> jVar24) {
        this.facilityRepositoryProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
        this.linkedGuestUtilsProvider = jVar3;
        this.recommenderThemerProvider = jVar4;
        this.recommenderRAUIRecommenderItemFactoryProvider = jVar5;
        this.recommenderLLBundleBannerUIItemFactoryProvider = jVar6;
        this.recommenderLLPremierBannerUIItemFactoryProvider = jVar7;
        this.oppDataStorageManagerProvider = jVar8;
        this.walkupListDataStorageManagerProvider = jVar9;
        this.authenticationManagerProvider = jVar10;
        this.timeProvider = jVar11;
        this.analyticsUtilsProvider = jVar12;
        this.itineraryAnalyticsProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
        this.genieMapDetailsProvider = jVar15;
        this.destinationCodeProvider = jVar16;
        this.facilityManagerProvider = jVar17;
        this.recommenderDayOfArrivalReminderCardAnalyticsHelperProvider = jVar18;
        this.recommenderPreArrivalReminderCardAnalyticsHelperProvider = jVar19;
        this.recommenderRACardAnalyticsHelperProvider = jVar20;
        this.recommenderPremierPassBannerAnalyticsHelperProvider = jVar21;
        this.recommenderLLBundleBannerAnalyticsHelperProvider = jVar22;
        this.appliesForHeaderUseCaseProvider = jVar23;
        this.rendererFactoryProvider = jVar24;
    }

    public static im0.b<ItineraryAdapter> create(jm0.j<oo.m> jVar, jm0.j<SharedPreferences> jVar2, jm0.j<LinkedGuestUtils> jVar3, jm0.j<RecommenderThemer> jVar4, jm0.j<RecommenderRAUIItemFactory> jVar5, jm0.j<RecommenderLLBundleBannerUIItemFactoryProvider> jVar6, jm0.j<RecommenderPremierBannerUIItemFactoryProvider> jVar7, jm0.j<OppDataStorageManager> jVar8, jm0.j<DineWalkUpListDataStorageManager> jVar9, jm0.j<AuthenticationManager> jVar10, jm0.j<x> jVar11, jm0.j<AnalyticsUtils> jVar12, jm0.j<ItineraryAnalytics> jVar13, jm0.j<com.disney.wdpro.commons.utils.a> jVar14, jm0.j<RecommenderMapDetailsProvider> jVar15, jm0.j<DestinationCode> jVar16, jm0.j<FacilityManager> jVar17, jm0.j<RecommenderDayOfArrivalReminderCardAnalyticsHelper> jVar18, jm0.j<RecommenderPreArrivalReminderCardAnalyticsHelper> jVar19, jm0.j<RecommenderRACardAnalyticsHelper> jVar20, jm0.j<RecommenderPremierPassBannerAnalyticsHelper> jVar21, jm0.j<RecommenderLLBundleBannerAnalyticsHelper> jVar22, jm0.j<RecommenderItineraryAppliesForHeaderUseCase> jVar23, jm0.j<MAAssetTypeRendererFactory> jVar24) {
        return new ItineraryAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static void injectAnalyticsUtils(ItineraryAdapter itineraryAdapter, AnalyticsUtils analyticsUtils) {
        itineraryAdapter.analyticsUtils = analyticsUtils;
    }

    public static void injectAppVersionUtils(ItineraryAdapter itineraryAdapter, com.disney.wdpro.commons.utils.a aVar) {
        itineraryAdapter.appVersionUtils = aVar;
    }

    public static void injectAppliesForHeaderUseCase(ItineraryAdapter itineraryAdapter, RecommenderItineraryAppliesForHeaderUseCase recommenderItineraryAppliesForHeaderUseCase) {
        itineraryAdapter.appliesForHeaderUseCase = recommenderItineraryAppliesForHeaderUseCase;
    }

    public static void injectAuthenticationManager(ItineraryAdapter itineraryAdapter, AuthenticationManager authenticationManager) {
        itineraryAdapter.authenticationManager = authenticationManager;
    }

    public static void injectDestinationCode(ItineraryAdapter itineraryAdapter, DestinationCode destinationCode) {
        itineraryAdapter.destinationCode = destinationCode;
    }

    public static void injectFacilityManager(ItineraryAdapter itineraryAdapter, FacilityManager facilityManager) {
        itineraryAdapter.facilityManager = facilityManager;
    }

    public static void injectFacilityRepository(ItineraryAdapter itineraryAdapter, oo.m mVar) {
        itineraryAdapter.facilityRepository = mVar;
    }

    public static void injectGenieMapDetailsProvider(ItineraryAdapter itineraryAdapter, RecommenderMapDetailsProvider recommenderMapDetailsProvider) {
        itineraryAdapter.genieMapDetailsProvider = recommenderMapDetailsProvider;
    }

    public static void injectItineraryAnalytics(ItineraryAdapter itineraryAdapter, ItineraryAnalytics itineraryAnalytics) {
        itineraryAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectLinkedGuestUtils(ItineraryAdapter itineraryAdapter, LinkedGuestUtils linkedGuestUtils) {
        itineraryAdapter.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectOppDataStorageManager(ItineraryAdapter itineraryAdapter, OppDataStorageManager oppDataStorageManager) {
        itineraryAdapter.oppDataStorageManager = oppDataStorageManager;
    }

    public static void injectRecommenderDayOfArrivalReminderCardAnalyticsHelper(ItineraryAdapter itineraryAdapter, RecommenderDayOfArrivalReminderCardAnalyticsHelper recommenderDayOfArrivalReminderCardAnalyticsHelper) {
        itineraryAdapter.recommenderDayOfArrivalReminderCardAnalyticsHelper = recommenderDayOfArrivalReminderCardAnalyticsHelper;
    }

    public static void injectRecommenderLLBundleBannerAnalyticsHelper(ItineraryAdapter itineraryAdapter, RecommenderLLBundleBannerAnalyticsHelper recommenderLLBundleBannerAnalyticsHelper) {
        itineraryAdapter.recommenderLLBundleBannerAnalyticsHelper = recommenderLLBundleBannerAnalyticsHelper;
    }

    public static void injectRecommenderLLBundleBannerUIItemFactory(ItineraryAdapter itineraryAdapter, RecommenderLLBundleBannerUIItemFactoryProvider recommenderLLBundleBannerUIItemFactoryProvider) {
        itineraryAdapter.recommenderLLBundleBannerUIItemFactory = recommenderLLBundleBannerUIItemFactoryProvider;
    }

    public static void injectRecommenderLLPremierBannerUIItemFactory(ItineraryAdapter itineraryAdapter, RecommenderPremierBannerUIItemFactoryProvider recommenderPremierBannerUIItemFactoryProvider) {
        itineraryAdapter.recommenderLLPremierBannerUIItemFactory = recommenderPremierBannerUIItemFactoryProvider;
    }

    public static void injectRecommenderPreArrivalReminderCardAnalyticsHelper(ItineraryAdapter itineraryAdapter, RecommenderPreArrivalReminderCardAnalyticsHelper recommenderPreArrivalReminderCardAnalyticsHelper) {
        itineraryAdapter.recommenderPreArrivalReminderCardAnalyticsHelper = recommenderPreArrivalReminderCardAnalyticsHelper;
    }

    public static void injectRecommenderPremierPassBannerAnalyticsHelper(ItineraryAdapter itineraryAdapter, RecommenderPremierPassBannerAnalyticsHelper recommenderPremierPassBannerAnalyticsHelper) {
        itineraryAdapter.recommenderPremierPassBannerAnalyticsHelper = recommenderPremierPassBannerAnalyticsHelper;
    }

    public static void injectRecommenderRACardAnalyticsHelper(ItineraryAdapter itineraryAdapter, RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper) {
        itineraryAdapter.recommenderRACardAnalyticsHelper = recommenderRACardAnalyticsHelper;
    }

    public static void injectRecommenderRAUIRecommenderItemFactory(ItineraryAdapter itineraryAdapter, RecommenderRAUIItemFactory recommenderRAUIItemFactory) {
        itineraryAdapter.recommenderRAUIRecommenderItemFactory = recommenderRAUIItemFactory;
    }

    public static void injectRecommenderThemer(ItineraryAdapter itineraryAdapter, RecommenderThemer recommenderThemer) {
        itineraryAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectRendererFactory(ItineraryAdapter itineraryAdapter, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        itineraryAdapter.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectSharedPreferences(ItineraryAdapter itineraryAdapter, SharedPreferences sharedPreferences) {
        itineraryAdapter.sharedPreferences = sharedPreferences;
    }

    public static void injectTime(ItineraryAdapter itineraryAdapter, x xVar) {
        itineraryAdapter.time = xVar;
    }

    public static void injectWalkupListDataStorageManager(ItineraryAdapter itineraryAdapter, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager) {
        itineraryAdapter.walkupListDataStorageManager = dineWalkUpListDataStorageManager;
    }

    public void injectMembers(ItineraryAdapter itineraryAdapter) {
        injectFacilityRepository(itineraryAdapter, (oo.m) this.facilityRepositoryProvider.get());
        injectSharedPreferences(itineraryAdapter, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectLinkedGuestUtils(itineraryAdapter, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectRecommenderThemer(itineraryAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectRecommenderRAUIRecommenderItemFactory(itineraryAdapter, (RecommenderRAUIItemFactory) this.recommenderRAUIRecommenderItemFactoryProvider.get());
        injectRecommenderLLBundleBannerUIItemFactory(itineraryAdapter, (RecommenderLLBundleBannerUIItemFactoryProvider) this.recommenderLLBundleBannerUIItemFactoryProvider.get());
        injectRecommenderLLPremierBannerUIItemFactory(itineraryAdapter, (RecommenderPremierBannerUIItemFactoryProvider) this.recommenderLLPremierBannerUIItemFactoryProvider.get());
        injectOppDataStorageManager(itineraryAdapter, (OppDataStorageManager) this.oppDataStorageManagerProvider.get());
        injectWalkupListDataStorageManager(itineraryAdapter, (DineWalkUpListDataStorageManager) this.walkupListDataStorageManagerProvider.get());
        injectAuthenticationManager(itineraryAdapter, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectTime(itineraryAdapter, (x) this.timeProvider.get());
        injectAnalyticsUtils(itineraryAdapter, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectItineraryAnalytics(itineraryAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectAppVersionUtils(itineraryAdapter, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectGenieMapDetailsProvider(itineraryAdapter, (RecommenderMapDetailsProvider) this.genieMapDetailsProvider.get());
        injectDestinationCode(itineraryAdapter, (DestinationCode) this.destinationCodeProvider.get());
        injectFacilityManager(itineraryAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectRecommenderDayOfArrivalReminderCardAnalyticsHelper(itineraryAdapter, (RecommenderDayOfArrivalReminderCardAnalyticsHelper) this.recommenderDayOfArrivalReminderCardAnalyticsHelperProvider.get());
        injectRecommenderPreArrivalReminderCardAnalyticsHelper(itineraryAdapter, (RecommenderPreArrivalReminderCardAnalyticsHelper) this.recommenderPreArrivalReminderCardAnalyticsHelperProvider.get());
        injectRecommenderRACardAnalyticsHelper(itineraryAdapter, (RecommenderRACardAnalyticsHelper) this.recommenderRACardAnalyticsHelperProvider.get());
        injectRecommenderPremierPassBannerAnalyticsHelper(itineraryAdapter, (RecommenderPremierPassBannerAnalyticsHelper) this.recommenderPremierPassBannerAnalyticsHelperProvider.get());
        injectRecommenderLLBundleBannerAnalyticsHelper(itineraryAdapter, (RecommenderLLBundleBannerAnalyticsHelper) this.recommenderLLBundleBannerAnalyticsHelperProvider.get());
        injectAppliesForHeaderUseCase(itineraryAdapter, (RecommenderItineraryAppliesForHeaderUseCase) this.appliesForHeaderUseCaseProvider.get());
        injectRendererFactory(itineraryAdapter, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
