package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class MustDoFragment_MembersInjector implements sk0.b<MustDoFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<ExperiencesAnalytics> experiencesAnalyticsProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private MustDoFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<ExperiencesAnalytics> jVar12, tk0.j<SharedPreferences> jVar13, tk0.j<com.disney.wdpro.commons.x> jVar14, tk0.j<LinkedGuestUtils> jVar15, tk0.j<DateTimeUtils> jVar16, tk0.j<androidx.lifecycle.u1.c> jVar17) {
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
        this.experiencesAnalyticsProvider = jVar12;
        this.sharedPreferencesProvider = jVar13;
        this.timeProvider = jVar14;
        this.linkedGuestUtilsProvider = jVar15;
        this.dateTimeUtilsProvider = jVar16;
        this.viewModelFactoryProvider = jVar17;
    }

    public static sk0.b<MustDoFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<ExperiencesAnalytics> jVar12, tk0.j<SharedPreferences> jVar13, tk0.j<com.disney.wdpro.commons.x> jVar14, tk0.j<LinkedGuestUtils> jVar15, tk0.j<DateTimeUtils> jVar16, tk0.j<androidx.lifecycle.u1.c> jVar17) {
        return new MustDoFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectDateTimeUtils(MustDoFragment mustDoFragment, DateTimeUtils dateTimeUtils) {
        mustDoFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectExperiencesAnalytics(MustDoFragment mustDoFragment, ExperiencesAnalytics experiencesAnalytics) {
        mustDoFragment.experiencesAnalytics = experiencesAnalytics;
    }

    public static void injectLinkedGuestUtils(MustDoFragment mustDoFragment, LinkedGuestUtils linkedGuestUtils) {
        mustDoFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectSharedPreferences(MustDoFragment mustDoFragment, SharedPreferences sharedPreferences) {
        mustDoFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectTime(MustDoFragment mustDoFragment, com.disney.wdpro.commons.x xVar) {
        mustDoFragment.time = xVar;
    }

    public static void injectViewModelFactory(MustDoFragment mustDoFragment, androidx.lifecycle.u1.c cVar) {
        mustDoFragment.viewModelFactory = cVar;
    }

    public void injectMembers(MustDoFragment mustDoFragment) {
        com.disney.wdpro.commons.g.d(mustDoFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(mustDoFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(mustDoFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(mustDoFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(mustDoFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(mustDoFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(mustDoFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(mustDoFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(mustDoFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(mustDoFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(mustDoFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectExperiencesAnalytics(mustDoFragment, (ExperiencesAnalytics) this.experiencesAnalyticsProvider.get());
        injectSharedPreferences(mustDoFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectTime(mustDoFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectLinkedGuestUtils(mustDoFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectDateTimeUtils(mustDoFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectViewModelFactory(mustDoFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
