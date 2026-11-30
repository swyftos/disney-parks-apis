package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.OnboardingCompleteAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class GenerateItineraryFragment_MembersInjector implements im0.b<GenerateItineraryFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<FacilityManager> facilityManagerProvider;
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<OnboardingCompleteAnalytics> onboardingCompleteAnalyticsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<SharedPreferences> sharedPreferencesProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private GenerateItineraryFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<FacilityManager> jVar12, jm0.j<OnboardingCompleteAnalytics> jVar13, jm0.j<SharedPreferences> jVar14, jm0.j<LinkedGuestUtils> jVar15, jm0.j<DateTimeUtils> jVar16, jm0.j<com.disney.wdpro.commons.x> jVar17, jm0.j<androidx.lifecycle.u1.c> jVar18) {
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
        this.facilityManagerProvider = jVar12;
        this.onboardingCompleteAnalyticsProvider = jVar13;
        this.sharedPreferencesProvider = jVar14;
        this.linkedGuestUtilsProvider = jVar15;
        this.dateTimeUtilsProvider = jVar16;
        this.timeProvider = jVar17;
        this.viewModelFactoryProvider = jVar18;
    }

    public static im0.b<GenerateItineraryFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<FacilityManager> jVar12, jm0.j<OnboardingCompleteAnalytics> jVar13, jm0.j<SharedPreferences> jVar14, jm0.j<LinkedGuestUtils> jVar15, jm0.j<DateTimeUtils> jVar16, jm0.j<com.disney.wdpro.commons.x> jVar17, jm0.j<androidx.lifecycle.u1.c> jVar18) {
        return new GenerateItineraryFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectDateTimeUtils(GenerateItineraryFragment generateItineraryFragment, DateTimeUtils dateTimeUtils) {
        generateItineraryFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectFacilityManager(GenerateItineraryFragment generateItineraryFragment, FacilityManager facilityManager) {
        generateItineraryFragment.facilityManager = facilityManager;
    }

    public static void injectLinkedGuestUtils(GenerateItineraryFragment generateItineraryFragment, LinkedGuestUtils linkedGuestUtils) {
        generateItineraryFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectOnboardingCompleteAnalytics(GenerateItineraryFragment generateItineraryFragment, OnboardingCompleteAnalytics onboardingCompleteAnalytics) {
        generateItineraryFragment.onboardingCompleteAnalytics = onboardingCompleteAnalytics;
    }

    public static void injectSharedPreferences(GenerateItineraryFragment generateItineraryFragment, SharedPreferences sharedPreferences) {
        generateItineraryFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectTime(GenerateItineraryFragment generateItineraryFragment, com.disney.wdpro.commons.x xVar) {
        generateItineraryFragment.time = xVar;
    }

    public static void injectViewModelFactory(GenerateItineraryFragment generateItineraryFragment, androidx.lifecycle.u1.c cVar) {
        generateItineraryFragment.viewModelFactory = cVar;
    }

    public void injectMembers(GenerateItineraryFragment generateItineraryFragment) {
        com.disney.wdpro.commons.g.d(generateItineraryFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(generateItineraryFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(generateItineraryFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(generateItineraryFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(generateItineraryFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(generateItineraryFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(generateItineraryFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(generateItineraryFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(generateItineraryFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(generateItineraryFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(generateItineraryFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectFacilityManager(generateItineraryFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectOnboardingCompleteAnalytics(generateItineraryFragment, (OnboardingCompleteAnalytics) this.onboardingCompleteAnalyticsProvider.get());
        injectSharedPreferences(generateItineraryFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectLinkedGuestUtils(generateItineraryFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectDateTimeUtils(generateItineraryFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectTime(generateItineraryFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectViewModelFactory(generateItineraryFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
