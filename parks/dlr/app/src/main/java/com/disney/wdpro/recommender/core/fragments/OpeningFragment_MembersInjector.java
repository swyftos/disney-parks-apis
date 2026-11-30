package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class OpeningFragment_MembersInjector implements sk0.b<OpeningFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<ExperiencesAnalytics> experiencesAnalyticsProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private OpeningFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<FacilityManager> jVar12, tk0.j<ExperiencesAnalytics> jVar13, tk0.j<SharedPreferences> jVar14, tk0.j<androidx.lifecycle.u1.c> jVar15) {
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
        this.experiencesAnalyticsProvider = jVar13;
        this.sharedPreferencesProvider = jVar14;
        this.viewModelFactoryProvider = jVar15;
    }

    public static sk0.b<OpeningFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<FacilityManager> jVar12, tk0.j<ExperiencesAnalytics> jVar13, tk0.j<SharedPreferences> jVar14, tk0.j<androidx.lifecycle.u1.c> jVar15) {
        return new OpeningFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectExperiencesAnalytics(OpeningFragment openingFragment, ExperiencesAnalytics experiencesAnalytics) {
        openingFragment.experiencesAnalytics = experiencesAnalytics;
    }

    public static void injectFacilityManager(OpeningFragment openingFragment, FacilityManager facilityManager) {
        openingFragment.facilityManager = facilityManager;
    }

    public static void injectSharedPreferences(OpeningFragment openingFragment, SharedPreferences sharedPreferences) {
        openingFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectViewModelFactory(OpeningFragment openingFragment, androidx.lifecycle.u1.c cVar) {
        openingFragment.viewModelFactory = cVar;
    }

    public void injectMembers(OpeningFragment openingFragment) {
        com.disney.wdpro.commons.g.d(openingFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(openingFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(openingFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(openingFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(openingFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(openingFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(openingFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(openingFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(openingFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(openingFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(openingFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectFacilityManager(openingFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectExperiencesAnalytics(openingFragment, (ExperiencesAnalytics) this.experiencesAnalyticsProvider.get());
        injectSharedPreferences(openingFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectViewModelFactory(openingFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
