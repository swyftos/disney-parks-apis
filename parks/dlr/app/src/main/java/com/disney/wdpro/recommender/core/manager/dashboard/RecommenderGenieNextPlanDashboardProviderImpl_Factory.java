package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentRepository;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCase;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderTempRecommendedActivitiesStateFactory;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIItemFactory;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieNextPlanDashboardProviderImpl_Factory implements tk0.e<RecommenderGenieNextPlanDashboardProviderImpl> {
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<IDateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<RecommenderGetHomeTileRepository> getHomeTileRepositoryProvider;
    private final tk0.j<GlobalAnalytics> globalAnalyticsProvider;
    private final tk0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final tk0.j<RecommenderLocationRegionRepository> locationRegionRepositoryProvider;
    private final tk0.j<MyPlansDashboardRepository> myPlansDashboardRepositoryProvider;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<GenieDayOrderInfoRepository> orderInfoRepositoryProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RecommenderCanAddTSRToDashboardUseCase> recommenderCanAddTSRToDashboardUseCaseProvider;
    private final tk0.j<RecommenderIsRAVisibleUseCase> recommenderIsRAVisibleUseCaseProvider;
    private final tk0.j<RecommenderRACardAnalyticsHelper> recommenderRACardAnalyticsHelperProvider;
    private final tk0.j<RecommenderRAContentRepository> recommenderRAContentRepositoryProvider;
    private final tk0.j<RecommenderRAUIItemFactory> recommenderRAUIRecommenderItemFactoryProvider;
    private final tk0.j<RecommenderTempRecommendedActivitiesStateFactory> recommenderTempRecommendedActivitiesStateFactoryProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<ResortCardManager> resortCardManagerProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesV2Provider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<OldOnboardingViewModel> viewModelProvider;

    private RecommenderGenieNextPlanDashboardProviderImpl_Factory(tk0.j<Context> jVar, tk0.j<RecommenderThemer> jVar2, tk0.j<SharedPreferences> jVar3, tk0.j<ItineraryCacheApiClient> jVar4, tk0.j<x> jVar5, tk0.j<IDateTimeUtils> jVar6, tk0.j<com.disney.wdpro.commons.utils.a> jVar7, tk0.j<FacilityManager> jVar8, tk0.j<OldOnboardingViewModel> jVar9, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar10, tk0.j<DestinationCode> jVar11, tk0.j<PicassoUtils> jVar12, tk0.j<ResortCardManager> jVar13, tk0.j<MyPlansDashboardRepository> jVar14, tk0.j<ProfileManager> jVar15, tk0.j<MyPlansRepository> jVar16, tk0.j<GlobalAnalytics> jVar17, tk0.j<RecommenderIsRAVisibleUseCase> jVar18, tk0.j<RecommenderRAUIItemFactory> jVar19, tk0.j<RecommenderRACardAnalyticsHelper> jVar20, tk0.j<AnalyticsUtils> jVar21, tk0.j<RecommenderLocationRegionRepository> jVar22, tk0.j<o> jVar23, tk0.j<RecommenderTempRecommendedActivitiesStateFactory> jVar24, tk0.j<RecommenderRAContentRepository> jVar25, tk0.j<RecommenderCanAddTSRToDashboardUseCase> jVar26, tk0.j<RecommenderGetHomeTileRepository> jVar27, tk0.j<GenieDayOrderInfoRepository> jVar28, tk0.j<SharedPreferences> jVar29) {
        this.contextProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.sharedPreferencesProvider = jVar3;
        this.itineraryCacheApiClientProvider = jVar4;
        this.timeProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.appVersionUtilsProvider = jVar7;
        this.facilityManagerProvider = jVar8;
        this.viewModelProvider = jVar9;
        this.authenticationManagerProvider = jVar10;
        this.destinationCodeProvider = jVar11;
        this.picassoUtilsProvider = jVar12;
        this.resortCardManagerProvider = jVar13;
        this.myPlansDashboardRepositoryProvider = jVar14;
        this.profileManagerProvider = jVar15;
        this.myPlansRepositoryProvider = jVar16;
        this.globalAnalyticsProvider = jVar17;
        this.recommenderIsRAVisibleUseCaseProvider = jVar18;
        this.recommenderRAUIRecommenderItemFactoryProvider = jVar19;
        this.recommenderRACardAnalyticsHelperProvider = jVar20;
        this.analyticsUtilsProvider = jVar21;
        this.locationRegionRepositoryProvider = jVar22;
        this.crashHelperProvider = jVar23;
        this.recommenderTempRecommendedActivitiesStateFactoryProvider = jVar24;
        this.recommenderRAContentRepositoryProvider = jVar25;
        this.recommenderCanAddTSRToDashboardUseCaseProvider = jVar26;
        this.getHomeTileRepositoryProvider = jVar27;
        this.orderInfoRepositoryProvider = jVar28;
        this.sharedPreferencesV2Provider = jVar29;
    }

    public static RecommenderGenieNextPlanDashboardProviderImpl_Factory create(tk0.j<Context> jVar, tk0.j<RecommenderThemer> jVar2, tk0.j<SharedPreferences> jVar3, tk0.j<ItineraryCacheApiClient> jVar4, tk0.j<x> jVar5, tk0.j<IDateTimeUtils> jVar6, tk0.j<com.disney.wdpro.commons.utils.a> jVar7, tk0.j<FacilityManager> jVar8, tk0.j<OldOnboardingViewModel> jVar9, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar10, tk0.j<DestinationCode> jVar11, tk0.j<PicassoUtils> jVar12, tk0.j<ResortCardManager> jVar13, tk0.j<MyPlansDashboardRepository> jVar14, tk0.j<ProfileManager> jVar15, tk0.j<MyPlansRepository> jVar16, tk0.j<GlobalAnalytics> jVar17, tk0.j<RecommenderIsRAVisibleUseCase> jVar18, tk0.j<RecommenderRAUIItemFactory> jVar19, tk0.j<RecommenderRACardAnalyticsHelper> jVar20, tk0.j<AnalyticsUtils> jVar21, tk0.j<RecommenderLocationRegionRepository> jVar22, tk0.j<o> jVar23, tk0.j<RecommenderTempRecommendedActivitiesStateFactory> jVar24, tk0.j<RecommenderRAContentRepository> jVar25, tk0.j<RecommenderCanAddTSRToDashboardUseCase> jVar26, tk0.j<RecommenderGetHomeTileRepository> jVar27, tk0.j<GenieDayOrderInfoRepository> jVar28, tk0.j<SharedPreferences> jVar29) {
        return new RecommenderGenieNextPlanDashboardProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29);
    }

    public static RecommenderGenieNextPlanDashboardProviderImpl newInstance(Context context, RecommenderThemer recommenderThemer, SharedPreferences sharedPreferences, ItineraryCacheApiClient itineraryCacheApiClient, x xVar, IDateTimeUtils iDateTimeUtils, com.disney.wdpro.commons.utils.a aVar, FacilityManager facilityManager, OldOnboardingViewModel oldOnboardingViewModel, com.disney.wdpro.httpclient.authentication.f fVar, DestinationCode destinationCode, PicassoUtils picassoUtils, ResortCardManager resortCardManager, MyPlansDashboardRepository myPlansDashboardRepository, ProfileManager profileManager, MyPlansRepository myPlansRepository, GlobalAnalytics globalAnalytics, RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase, RecommenderRAUIItemFactory recommenderRAUIItemFactory, RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper, AnalyticsUtils analyticsUtils, RecommenderLocationRegionRepository recommenderLocationRegionRepository, o oVar, RecommenderTempRecommendedActivitiesStateFactory recommenderTempRecommendedActivitiesStateFactory, RecommenderRAContentRepository recommenderRAContentRepository, RecommenderCanAddTSRToDashboardUseCase recommenderCanAddTSRToDashboardUseCase, RecommenderGetHomeTileRepository recommenderGetHomeTileRepository, GenieDayOrderInfoRepository genieDayOrderInfoRepository) {
        return new RecommenderGenieNextPlanDashboardProviderImpl(context, recommenderThemer, sharedPreferences, itineraryCacheApiClient, xVar, iDateTimeUtils, aVar, facilityManager, oldOnboardingViewModel, fVar, destinationCode, picassoUtils, resortCardManager, myPlansDashboardRepository, profileManager, myPlansRepository, globalAnalytics, recommenderIsRAVisibleUseCase, recommenderRAUIItemFactory, recommenderRACardAnalyticsHelper, analyticsUtils, recommenderLocationRegionRepository, oVar, recommenderTempRecommendedActivitiesStateFactory, recommenderRAContentRepository, recommenderCanAddTSRToDashboardUseCase, recommenderGetHomeTileRepository, genieDayOrderInfoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieNextPlanDashboardProviderImpl m139get() {
        RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImplNewInstance = newInstance((Context) this.contextProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (x) this.timeProvider.get(), (IDateTimeUtils) this.dateTimeUtilsProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (FacilityManager) this.facilityManagerProvider.get(), (OldOnboardingViewModel) this.viewModelProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (PicassoUtils) this.picassoUtilsProvider.get(), (ResortCardManager) this.resortCardManagerProvider.get(), (MyPlansDashboardRepository) this.myPlansDashboardRepositoryProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get(), (GlobalAnalytics) this.globalAnalyticsProvider.get(), (RecommenderIsRAVisibleUseCase) this.recommenderIsRAVisibleUseCaseProvider.get(), (RecommenderRAUIItemFactory) this.recommenderRAUIRecommenderItemFactoryProvider.get(), (RecommenderRACardAnalyticsHelper) this.recommenderRACardAnalyticsHelperProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (RecommenderLocationRegionRepository) this.locationRegionRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderTempRecommendedActivitiesStateFactory) this.recommenderTempRecommendedActivitiesStateFactoryProvider.get(), (RecommenderRAContentRepository) this.recommenderRAContentRepositoryProvider.get(), (RecommenderCanAddTSRToDashboardUseCase) this.recommenderCanAddTSRToDashboardUseCaseProvider.get(), (RecommenderGetHomeTileRepository) this.getHomeTileRepositoryProvider.get(), (GenieDayOrderInfoRepository) this.orderInfoRepositoryProvider.get());
        RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector.injectSharedPreferencesV2(recommenderGenieNextPlanDashboardProviderImplNewInstance, (SharedPreferences) this.sharedPreferencesV2Provider.get());
        return recommenderGenieNextPlanDashboardProviderImplNewInstance;
    }
}
