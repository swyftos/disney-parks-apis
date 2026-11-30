package com.disney.wdpro.recommender.ui.model.transformer;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.domain.usecases.RecommenderVQStatusUseCase;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import jm0.j;
import oo.a0;
import oo.m;
import oo.n;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryItemAdapterTransformer_MembersInjector implements im0.b<ItineraryItemAdapterTransformer> {
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<FacilityManager> facilityManagerProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<n> facilityStatusRepositoryProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<a0> mealPeriodRepositoryProvider;
    private final j<MyPlansDashboardRepository> myPlansDashboardRepositoryProvider;
    private final j<RecommenderVQStatusUseCase> recommenderVQStatusUseCaseProvider;
    private final j<RecommenderEnvironment> resortHybridEnvironmentProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;

    private ItineraryItemAdapterTransformer_MembersInjector(j<m> jVar, j<n> jVar2, j<LinkedGuestUtils> jVar3, j<x> jVar4, j<SharedPreferences> jVar5, j<DateTimeUtils> jVar6, j<AnalyticsUtils> jVar7, j<FacilityManager> jVar8, j<DestinationCode> jVar9, j<a0> jVar10, j<com.disney.wdpro.commons.j> jVar11, j<AuthenticationManager> jVar12, j<com.disney.wdpro.commons.utils.a> jVar13, j<MyPlansDashboardRepository> jVar14, j<RecommenderEnvironment> jVar15, j<RecommenderVQStatusUseCase> jVar16) {
        this.facilityRepositoryProvider = jVar;
        this.facilityStatusRepositoryProvider = jVar2;
        this.linkedGuestUtilsProvider = jVar3;
        this.timeProvider = jVar4;
        this.sharedPreferencesProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.analyticsUtilsProvider = jVar7;
        this.facilityManagerProvider = jVar8;
        this.destinationCodeProvider = jVar9;
        this.mealPeriodRepositoryProvider = jVar10;
        this.commonsEnvironmentProvider = jVar11;
        this.authenticationManagerProvider = jVar12;
        this.appVersionUtilsProvider = jVar13;
        this.myPlansDashboardRepositoryProvider = jVar14;
        this.resortHybridEnvironmentProvider = jVar15;
        this.recommenderVQStatusUseCaseProvider = jVar16;
    }

    public static im0.b<ItineraryItemAdapterTransformer> create(j<m> jVar, j<n> jVar2, j<LinkedGuestUtils> jVar3, j<x> jVar4, j<SharedPreferences> jVar5, j<DateTimeUtils> jVar6, j<AnalyticsUtils> jVar7, j<FacilityManager> jVar8, j<DestinationCode> jVar9, j<a0> jVar10, j<com.disney.wdpro.commons.j> jVar11, j<AuthenticationManager> jVar12, j<com.disney.wdpro.commons.utils.a> jVar13, j<MyPlansDashboardRepository> jVar14, j<RecommenderEnvironment> jVar15, j<RecommenderVQStatusUseCase> jVar16) {
        return new ItineraryItemAdapterTransformer_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAnalyticsUtils(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, AnalyticsUtils analyticsUtils) {
        itineraryItemAdapterTransformer.analyticsUtils = analyticsUtils;
    }

    public static void injectAppVersionUtils(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, com.disney.wdpro.commons.utils.a aVar) {
        itineraryItemAdapterTransformer.appVersionUtils = aVar;
    }

    public static void injectAuthenticationManager(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, AuthenticationManager authenticationManager) {
        itineraryItemAdapterTransformer.authenticationManager = authenticationManager;
    }

    public static void injectCommonsEnvironment(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, com.disney.wdpro.commons.j jVar) {
        itineraryItemAdapterTransformer.commonsEnvironment = jVar;
    }

    public static void injectDateTimeUtils(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, DateTimeUtils dateTimeUtils) {
        itineraryItemAdapterTransformer.dateTimeUtils = dateTimeUtils;
    }

    public static void injectDestinationCode(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, DestinationCode destinationCode) {
        itineraryItemAdapterTransformer.destinationCode = destinationCode;
    }

    public static void injectFacilityManager(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, FacilityManager facilityManager) {
        itineraryItemAdapterTransformer.facilityManager = facilityManager;
    }

    public static void injectMealPeriodRepository(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, a0 a0Var) {
        itineraryItemAdapterTransformer.mealPeriodRepository = a0Var;
    }

    public static void injectMyPlansDashboardRepository(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, MyPlansDashboardRepository myPlansDashboardRepository) {
        itineraryItemAdapterTransformer.myPlansDashboardRepository = myPlansDashboardRepository;
    }

    public static void injectRecommenderVQStatusUseCase(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, RecommenderVQStatusUseCase recommenderVQStatusUseCase) {
        itineraryItemAdapterTransformer.recommenderVQStatusUseCase = recommenderVQStatusUseCase;
    }

    public static void injectResortHybridEnvironment(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, RecommenderEnvironment recommenderEnvironment) {
        itineraryItemAdapterTransformer.resortHybridEnvironment = recommenderEnvironment;
    }

    public static void injectSharedPreferences(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, SharedPreferences sharedPreferences) {
        itineraryItemAdapterTransformer.sharedPreferences = sharedPreferences;
    }

    public void injectMembers(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer) {
        ItineraryItemTransformer_MembersInjector.injectFacilityRepository(itineraryItemAdapterTransformer, (m) this.facilityRepositoryProvider.get());
        ItineraryItemTransformer_MembersInjector.injectFacilityStatusRepository(itineraryItemAdapterTransformer, (n) this.facilityStatusRepositoryProvider.get());
        ItineraryItemTransformer_MembersInjector.injectLinkedGuestUtils(itineraryItemAdapterTransformer, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        ItineraryItemTransformer_MembersInjector.injectTime(itineraryItemAdapterTransformer, (x) this.timeProvider.get());
        injectSharedPreferences(itineraryItemAdapterTransformer, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectDateTimeUtils(itineraryItemAdapterTransformer, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectAnalyticsUtils(itineraryItemAdapterTransformer, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectFacilityManager(itineraryItemAdapterTransformer, (FacilityManager) this.facilityManagerProvider.get());
        injectDestinationCode(itineraryItemAdapterTransformer, (DestinationCode) this.destinationCodeProvider.get());
        injectMealPeriodRepository(itineraryItemAdapterTransformer, (a0) this.mealPeriodRepositoryProvider.get());
        injectCommonsEnvironment(itineraryItemAdapterTransformer, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectAuthenticationManager(itineraryItemAdapterTransformer, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectAppVersionUtils(itineraryItemAdapterTransformer, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectMyPlansDashboardRepository(itineraryItemAdapterTransformer, (MyPlansDashboardRepository) this.myPlansDashboardRepositoryProvider.get());
        injectResortHybridEnvironment(itineraryItemAdapterTransformer, (RecommenderEnvironment) this.resortHybridEnvironmentProvider.get());
        injectRecommenderVQStatusUseCase(itineraryItemAdapterTransformer, (RecommenderVQStatusUseCase) this.recommenderVQStatusUseCaseProvider.get());
    }
}
