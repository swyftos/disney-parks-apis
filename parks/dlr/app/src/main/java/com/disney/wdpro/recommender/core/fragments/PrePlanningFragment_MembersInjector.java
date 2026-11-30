package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class PrePlanningFragment_MembersInjector implements sk0.b<PrePlanningFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<GlobalAnalytics> globalAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private PrePlanningFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SharedPreferences> jVar12, tk0.j<DateTimeUtils> jVar13, tk0.j<com.disney.wdpro.commons.j> jVar14, tk0.j<FacilityManager> jVar15, tk0.j<com.disney.wdpro.commons.x> jVar16, tk0.j<androidx.lifecycle.u1.c> jVar17, tk0.j<GlobalAnalytics> jVar18) {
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
        this.sharedPreferencesProvider = jVar12;
        this.dateTimeUtilsProvider = jVar13;
        this.commonsEnvironmentProvider = jVar14;
        this.facilityManagerProvider = jVar15;
        this.timeProvider = jVar16;
        this.viewModelFactoryProvider = jVar17;
        this.globalAnalyticsProvider = jVar18;
    }

    public static sk0.b<PrePlanningFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SharedPreferences> jVar12, tk0.j<DateTimeUtils> jVar13, tk0.j<com.disney.wdpro.commons.j> jVar14, tk0.j<FacilityManager> jVar15, tk0.j<com.disney.wdpro.commons.x> jVar16, tk0.j<androidx.lifecycle.u1.c> jVar17, tk0.j<GlobalAnalytics> jVar18) {
        return new PrePlanningFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectCommonsEnvironment(PrePlanningFragment prePlanningFragment, com.disney.wdpro.commons.j jVar) {
        prePlanningFragment.commonsEnvironment = jVar;
    }

    public static void injectDateTimeUtils(PrePlanningFragment prePlanningFragment, DateTimeUtils dateTimeUtils) {
        prePlanningFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectFacilityManager(PrePlanningFragment prePlanningFragment, FacilityManager facilityManager) {
        prePlanningFragment.facilityManager = facilityManager;
    }

    public static void injectGlobalAnalytics(PrePlanningFragment prePlanningFragment, GlobalAnalytics globalAnalytics) {
        prePlanningFragment.globalAnalytics = globalAnalytics;
    }

    @Named("disney_shared_prefs")
    public static void injectSharedPreferences(PrePlanningFragment prePlanningFragment, SharedPreferences sharedPreferences) {
        prePlanningFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectTime(PrePlanningFragment prePlanningFragment, com.disney.wdpro.commons.x xVar) {
        prePlanningFragment.time = xVar;
    }

    public static void injectViewModelFactory(PrePlanningFragment prePlanningFragment, androidx.lifecycle.u1.c cVar) {
        prePlanningFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PrePlanningFragment prePlanningFragment) {
        com.disney.wdpro.commons.g.d(prePlanningFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(prePlanningFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(prePlanningFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(prePlanningFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(prePlanningFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(prePlanningFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(prePlanningFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(prePlanningFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(prePlanningFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(prePlanningFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(prePlanningFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectSharedPreferences(prePlanningFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectDateTimeUtils(prePlanningFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectCommonsEnvironment(prePlanningFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectFacilityManager(prePlanningFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectTime(prePlanningFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectViewModelFactory(prePlanningFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectGlobalAnalytics(prePlanningFragment, (GlobalAnalytics) this.globalAnalyticsProvider.get());
    }
}
