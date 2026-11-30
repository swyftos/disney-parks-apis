package com.disney.wdpro.recommender.core.viewmodels;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCacheImpl;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.guest.RecommenderGuestAffiliationRepository;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderClearRAInteractionsUseCase;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.reporting.RecommenderItineraryNewRelicReporter;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class OldOnboardingViewModel_Factory implements e<OldOnboardingViewModel> {
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<RecommenderClearRAInteractionsUseCase> clearRAInteractionsUseCaseProvider;
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<FacilityManager> facilityManagerProvider;
    private final j<GlobalAnalytics> globalAnalyticsProvider;
    private final j<RecommenderGuestAffiliationRepository> guestAffiliationRepositoryProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<MyPlansDashboardRepository> myPlansDashboardRepositoryProvider;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<RecommenderItineraryNewRelicReporter> newRelicReporterProvider;
    private final j<OnBoardingServiceCallUseCase> onBoardingServiceCallUseCaseProvider;
    private final j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RecommenderManager> recommenderManagerProvider;
    private final j<RecommenderRACardAnalyticsHelper> recommenderRACardAnalyticsHelperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<ResortCardManager> resortCardManagerProvider;
    private final j<RecommenderOnboardingPassthroughParamsCacheImpl> sharedPassthroughParamsProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;
    private final j<DineWalkUpListDataStorageManager> walkUpListDataStorageManagerProvider;

    private OldOnboardingViewModel_Factory(j<StickyEventBus> jVar, j<RecommenderManager> jVar2, j<FacilityManager> jVar3, j<SharedPreferences> jVar4, j<RecommenderOnboardingPassthroughParamsCacheImpl> jVar5, j<x> jVar6, j<RecommenderThemer> jVar7, j<OppDataStorageManager> jVar8, j<DineWalkUpListDataStorageManager> jVar9, j<AuthenticationManager> jVar10, j<ProfileManager> jVar11, j<DateTimeUtils> jVar12, j<LinkedGuestUtils> jVar13, j<DestinationCode> jVar14, j<ResortCardManager> jVar15, j<MyPlansDashboardRepository> jVar16, j<MyPlansRepository> jVar17, j<GlobalAnalytics> jVar18, j<AnalyticsUtils> jVar19, j<RecommenderClearRAInteractionsUseCase> jVar20, j<RecommenderItineraryNewRelicReporter> jVar21, j<RecommenderRACardAnalyticsHelper> jVar22, j<RecommenderGuestAffiliationRepository> jVar23, j<OnBoardingServiceCallUseCase> jVar24, j<o> jVar25) {
        this.busProvider = jVar;
        this.recommenderManagerProvider = jVar2;
        this.facilityManagerProvider = jVar3;
        this.sharedPreferencesProvider = jVar4;
        this.sharedPassthroughParamsProvider = jVar5;
        this.timeProvider = jVar6;
        this.recommenderThemerProvider = jVar7;
        this.oppDataStorageManagerProvider = jVar8;
        this.walkUpListDataStorageManagerProvider = jVar9;
        this.authenticationManagerProvider = jVar10;
        this.profileManagerProvider = jVar11;
        this.dateTimeUtilsProvider = jVar12;
        this.linkedGuestUtilsProvider = jVar13;
        this.destinationCodeProvider = jVar14;
        this.resortCardManagerProvider = jVar15;
        this.myPlansDashboardRepositoryProvider = jVar16;
        this.myPlansRepositoryProvider = jVar17;
        this.globalAnalyticsProvider = jVar18;
        this.analyticsUtilsProvider = jVar19;
        this.clearRAInteractionsUseCaseProvider = jVar20;
        this.newRelicReporterProvider = jVar21;
        this.recommenderRACardAnalyticsHelperProvider = jVar22;
        this.guestAffiliationRepositoryProvider = jVar23;
        this.onBoardingServiceCallUseCaseProvider = jVar24;
        this.crashHelperProvider = jVar25;
    }

    public static OldOnboardingViewModel_Factory create(j<StickyEventBus> jVar, j<RecommenderManager> jVar2, j<FacilityManager> jVar3, j<SharedPreferences> jVar4, j<RecommenderOnboardingPassthroughParamsCacheImpl> jVar5, j<x> jVar6, j<RecommenderThemer> jVar7, j<OppDataStorageManager> jVar8, j<DineWalkUpListDataStorageManager> jVar9, j<AuthenticationManager> jVar10, j<ProfileManager> jVar11, j<DateTimeUtils> jVar12, j<LinkedGuestUtils> jVar13, j<DestinationCode> jVar14, j<ResortCardManager> jVar15, j<MyPlansDashboardRepository> jVar16, j<MyPlansRepository> jVar17, j<GlobalAnalytics> jVar18, j<AnalyticsUtils> jVar19, j<RecommenderClearRAInteractionsUseCase> jVar20, j<RecommenderItineraryNewRelicReporter> jVar21, j<RecommenderRACardAnalyticsHelper> jVar22, j<RecommenderGuestAffiliationRepository> jVar23, j<OnBoardingServiceCallUseCase> jVar24, j<o> jVar25) {
        return new OldOnboardingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25);
    }

    public static OldOnboardingViewModel newInstance(StickyEventBus stickyEventBus, RecommenderManager recommenderManager, FacilityManager facilityManager, SharedPreferences sharedPreferences, RecommenderOnboardingPassthroughParamsCacheImpl recommenderOnboardingPassthroughParamsCacheImpl, x xVar, RecommenderThemer recommenderThemer, OppDataStorageManager oppDataStorageManager, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, AuthenticationManager authenticationManager, ProfileManager profileManager, DateTimeUtils dateTimeUtils, LinkedGuestUtils linkedGuestUtils, DestinationCode destinationCode, ResortCardManager resortCardManager, MyPlansDashboardRepository myPlansDashboardRepository, MyPlansRepository myPlansRepository, GlobalAnalytics globalAnalytics, AnalyticsUtils analyticsUtils, RecommenderClearRAInteractionsUseCase recommenderClearRAInteractionsUseCase, RecommenderItineraryNewRelicReporter recommenderItineraryNewRelicReporter, RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper, RecommenderGuestAffiliationRepository recommenderGuestAffiliationRepository, OnBoardingServiceCallUseCase onBoardingServiceCallUseCase, o oVar) {
        return new OldOnboardingViewModel(stickyEventBus, recommenderManager, facilityManager, sharedPreferences, recommenderOnboardingPassthroughParamsCacheImpl, xVar, recommenderThemer, oppDataStorageManager, dineWalkUpListDataStorageManager, authenticationManager, profileManager, dateTimeUtils, linkedGuestUtils, destinationCode, resortCardManager, myPlansDashboardRepository, myPlansRepository, globalAnalytics, analyticsUtils, recommenderClearRAInteractionsUseCase, recommenderItineraryNewRelicReporter, recommenderRACardAnalyticsHelper, recommenderGuestAffiliationRepository, onBoardingServiceCallUseCase, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OldOnboardingViewModel m158get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (RecommenderManager) this.recommenderManagerProvider.get(), (FacilityManager) this.facilityManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (RecommenderOnboardingPassthroughParamsCacheImpl) this.sharedPassthroughParamsProvider.get(), (x) this.timeProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (OppDataStorageManager) this.oppDataStorageManagerProvider.get(), (DineWalkUpListDataStorageManager) this.walkUpListDataStorageManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (ResortCardManager) this.resortCardManagerProvider.get(), (MyPlansDashboardRepository) this.myPlansDashboardRepositoryProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get(), (GlobalAnalytics) this.globalAnalyticsProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (RecommenderClearRAInteractionsUseCase) this.clearRAInteractionsUseCaseProvider.get(), (RecommenderItineraryNewRelicReporter) this.newRelicReporterProvider.get(), (RecommenderRACardAnalyticsHelper) this.recommenderRACardAnalyticsHelperProvider.get(), (RecommenderGuestAffiliationRepository) this.guestAffiliationRepositoryProvider.get(), (OnBoardingServiceCallUseCase) this.onBoardingServiceCallUseCaseProvider.get(), (o) this.crashHelperProvider.get());
    }
}
