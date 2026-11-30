package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.RecommenderConfiguration;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryCardAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.SwapExperienceAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpReminderUiItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryFragment_MembersInjector implements sk0.b<ItineraryFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<yn.m> facilityStatusRepositoryProvider;
    private final tk0.j<RecommenderGpReminderUiItemFactoryProvider> geniePlusReminderUiItemFactoryProvider;
    private final tk0.j<RecommenderIsRAVisibleUseCase> isRAVisibleUseCaseProvider;
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<ItineraryCardAnalytics> itineraryCardAnalyticsProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<MAViewModelFactory<RecommenderMyDayViewModel>> myDayViewModelFactoryProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderRAUIRecommenderItemFactory> rAUIRecommenderItemFactoryProvider;
    private final tk0.j<RecommenderConfiguration> recommenderConfigurationProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<SubMenuAnalytics> subMenuAnalyticsProvider;
    private final tk0.j<SwapExperienceAnalytics> swapExperienceAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private ItineraryFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SubMenuAnalytics> jVar12, tk0.j<ItineraryCardAnalytics> jVar13, tk0.j<SwapExperienceAnalytics> jVar14, tk0.j<ItineraryAnalytics> jVar15, tk0.j<FacilityManager> jVar16, tk0.j<yn.m> jVar17, tk0.j<SharedPreferences> jVar18, tk0.j<androidx.lifecycle.u1.c> jVar19, tk0.j<RecommenderConfiguration> jVar20, tk0.j<com.disney.wdpro.commons.x> jVar21, tk0.j<DateTimeUtils> jVar22, tk0.j<LinkedGuestUtils> jVar23, tk0.j<RecommenderIsRAVisibleUseCase> jVar24, tk0.j<RecommenderGpReminderUiItemFactoryProvider> jVar25, tk0.j<RecommenderRAUIRecommenderItemFactory> jVar26, tk0.j<MAViewModelFactory<RecommenderMyDayViewModel>> jVar27, tk0.j<MAAssetTypeRendererFactory> jVar28) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.recommenderThemerProvider = jVar9;
        this.destinationCodeProvider = jVar10;
        this.analyticsUtilsProvider = jVar11;
        this.subMenuAnalyticsProvider = jVar12;
        this.itineraryCardAnalyticsProvider = jVar13;
        this.swapExperienceAnalyticsProvider = jVar14;
        this.itineraryAnalyticsProvider = jVar15;
        this.facilityManagerProvider = jVar16;
        this.facilityStatusRepositoryProvider = jVar17;
        this.sharedPreferencesProvider = jVar18;
        this.viewModelFactoryProvider = jVar19;
        this.recommenderConfigurationProvider = jVar20;
        this.timeProvider = jVar21;
        this.dateTimeUtilsProvider = jVar22;
        this.linkedGuestUtilsProvider = jVar23;
        this.isRAVisibleUseCaseProvider = jVar24;
        this.geniePlusReminderUiItemFactoryProvider = jVar25;
        this.rAUIRecommenderItemFactoryProvider = jVar26;
        this.myDayViewModelFactoryProvider = jVar27;
        this.rendererFactoryProvider = jVar28;
    }

    public static sk0.b<ItineraryFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SubMenuAnalytics> jVar12, tk0.j<ItineraryCardAnalytics> jVar13, tk0.j<SwapExperienceAnalytics> jVar14, tk0.j<ItineraryAnalytics> jVar15, tk0.j<FacilityManager> jVar16, tk0.j<yn.m> jVar17, tk0.j<SharedPreferences> jVar18, tk0.j<androidx.lifecycle.u1.c> jVar19, tk0.j<RecommenderConfiguration> jVar20, tk0.j<com.disney.wdpro.commons.x> jVar21, tk0.j<DateTimeUtils> jVar22, tk0.j<LinkedGuestUtils> jVar23, tk0.j<RecommenderIsRAVisibleUseCase> jVar24, tk0.j<RecommenderGpReminderUiItemFactoryProvider> jVar25, tk0.j<RecommenderRAUIRecommenderItemFactory> jVar26, tk0.j<MAViewModelFactory<RecommenderMyDayViewModel>> jVar27, tk0.j<MAAssetTypeRendererFactory> jVar28) {
        return new ItineraryFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28);
    }

    public static void injectDateTimeUtils(ItineraryFragment itineraryFragment, DateTimeUtils dateTimeUtils) {
        itineraryFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectFacilityManager(ItineraryFragment itineraryFragment, FacilityManager facilityManager) {
        itineraryFragment.facilityManager = facilityManager;
    }

    public static void injectFacilityStatusRepository(ItineraryFragment itineraryFragment, yn.m mVar) {
        itineraryFragment.facilityStatusRepository = mVar;
    }

    public static void injectGeniePlusReminderUiItemFactory(ItineraryFragment itineraryFragment, RecommenderGpReminderUiItemFactoryProvider recommenderGpReminderUiItemFactoryProvider) {
        itineraryFragment.geniePlusReminderUiItemFactory = recommenderGpReminderUiItemFactoryProvider;
    }

    public static void injectIsRAVisibleUseCase(ItineraryFragment itineraryFragment, RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase) {
        itineraryFragment.isRAVisibleUseCase = recommenderIsRAVisibleUseCase;
    }

    public static void injectItineraryAnalytics(ItineraryFragment itineraryFragment, ItineraryAnalytics itineraryAnalytics) {
        itineraryFragment.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectItineraryCardAnalytics(ItineraryFragment itineraryFragment, ItineraryCardAnalytics itineraryCardAnalytics) {
        itineraryFragment.itineraryCardAnalytics = itineraryCardAnalytics;
    }

    public static void injectLinkedGuestUtils(ItineraryFragment itineraryFragment, LinkedGuestUtils linkedGuestUtils) {
        itineraryFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectMyDayViewModelFactory(ItineraryFragment itineraryFragment, MAViewModelFactory<RecommenderMyDayViewModel> mAViewModelFactory) {
        itineraryFragment.myDayViewModelFactory = mAViewModelFactory;
    }

    public static void injectRAUIRecommenderItemFactory(ItineraryFragment itineraryFragment, RecommenderRAUIRecommenderItemFactory recommenderRAUIRecommenderItemFactory) {
        itineraryFragment.rAUIRecommenderItemFactory = recommenderRAUIRecommenderItemFactory;
    }

    public static void injectRecommenderConfiguration(ItineraryFragment itineraryFragment, RecommenderConfiguration recommenderConfiguration) {
        itineraryFragment.recommenderConfiguration = recommenderConfiguration;
    }

    public static void injectRendererFactory(ItineraryFragment itineraryFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        itineraryFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectSharedPreferences(ItineraryFragment itineraryFragment, SharedPreferences sharedPreferences) {
        itineraryFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectSubMenuAnalytics(ItineraryFragment itineraryFragment, SubMenuAnalytics subMenuAnalytics) {
        itineraryFragment.subMenuAnalytics = subMenuAnalytics;
    }

    public static void injectSwapExperienceAnalytics(ItineraryFragment itineraryFragment, SwapExperienceAnalytics swapExperienceAnalytics) {
        itineraryFragment.swapExperienceAnalytics = swapExperienceAnalytics;
    }

    public static void injectTime(ItineraryFragment itineraryFragment, com.disney.wdpro.commons.x xVar) {
        itineraryFragment.time = xVar;
    }

    public static void injectViewModelFactory(ItineraryFragment itineraryFragment, androidx.lifecycle.u1.c cVar) {
        itineraryFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ItineraryFragment itineraryFragment) {
        com.disney.wdpro.commons.g.d(itineraryFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(itineraryFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(itineraryFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(itineraryFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(itineraryFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(itineraryFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(itineraryFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(itineraryFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(itineraryFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(itineraryFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(itineraryFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectSubMenuAnalytics(itineraryFragment, (SubMenuAnalytics) this.subMenuAnalyticsProvider.get());
        injectItineraryCardAnalytics(itineraryFragment, (ItineraryCardAnalytics) this.itineraryCardAnalyticsProvider.get());
        injectSwapExperienceAnalytics(itineraryFragment, (SwapExperienceAnalytics) this.swapExperienceAnalyticsProvider.get());
        injectItineraryAnalytics(itineraryFragment, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectFacilityManager(itineraryFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectFacilityStatusRepository(itineraryFragment, (yn.m) this.facilityStatusRepositoryProvider.get());
        injectSharedPreferences(itineraryFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectViewModelFactory(itineraryFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectRecommenderConfiguration(itineraryFragment, (RecommenderConfiguration) this.recommenderConfigurationProvider.get());
        injectTime(itineraryFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectDateTimeUtils(itineraryFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectLinkedGuestUtils(itineraryFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectIsRAVisibleUseCase(itineraryFragment, (RecommenderIsRAVisibleUseCase) this.isRAVisibleUseCaseProvider.get());
        injectGeniePlusReminderUiItemFactory(itineraryFragment, (RecommenderGpReminderUiItemFactoryProvider) this.geniePlusReminderUiItemFactoryProvider.get());
        injectRAUIRecommenderItemFactory(itineraryFragment, (RecommenderRAUIRecommenderItemFactory) this.rAUIRecommenderItemFactoryProvider.get());
        injectMyDayViewModelFactory(itineraryFragment, (MAViewModelFactory) this.myDayViewModelFactoryProvider.get());
        injectRendererFactory(itineraryFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
