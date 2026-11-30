package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.GuestPreferencesAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class PreferencesFragment_MembersInjector implements im0.b<PreferencesFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<GuestPreferencesAnalytics> guestPreferencesAnalyticsProvider;
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private PreferencesFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<androidx.lifecycle.u1.c> jVar12, jm0.j<LinkedGuestUtils> jVar13, jm0.j<com.disney.wdpro.commons.x> jVar14, jm0.j<DateTimeUtils> jVar15, jm0.j<GuestPreferencesAnalytics> jVar16) {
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
        this.viewModelFactoryProvider = jVar12;
        this.linkedGuestUtilsProvider = jVar13;
        this.timeProvider = jVar14;
        this.dateTimeUtilsProvider = jVar15;
        this.guestPreferencesAnalyticsProvider = jVar16;
    }

    public static im0.b<PreferencesFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<androidx.lifecycle.u1.c> jVar12, jm0.j<LinkedGuestUtils> jVar13, jm0.j<com.disney.wdpro.commons.x> jVar14, jm0.j<DateTimeUtils> jVar15, jm0.j<GuestPreferencesAnalytics> jVar16) {
        return new PreferencesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectDateTimeUtils(PreferencesFragment preferencesFragment, DateTimeUtils dateTimeUtils) {
        preferencesFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectGuestPreferencesAnalytics(PreferencesFragment preferencesFragment, GuestPreferencesAnalytics guestPreferencesAnalytics) {
        preferencesFragment.guestPreferencesAnalytics = guestPreferencesAnalytics;
    }

    public static void injectLinkedGuestUtils(PreferencesFragment preferencesFragment, LinkedGuestUtils linkedGuestUtils) {
        preferencesFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectTime(PreferencesFragment preferencesFragment, com.disney.wdpro.commons.x xVar) {
        preferencesFragment.time = xVar;
    }

    public static void injectViewModelFactory(PreferencesFragment preferencesFragment, androidx.lifecycle.u1.c cVar) {
        preferencesFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PreferencesFragment preferencesFragment) {
        com.disney.wdpro.commons.g.d(preferencesFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(preferencesFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(preferencesFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(preferencesFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(preferencesFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(preferencesFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(preferencesFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(preferencesFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(preferencesFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(preferencesFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(preferencesFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectViewModelFactory(preferencesFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectLinkedGuestUtils(preferencesFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectTime(preferencesFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectDateTimeUtils(preferencesFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectGuestPreferencesAnalytics(preferencesFragment, (GuestPreferencesAnalytics) this.guestPreferencesAnalyticsProvider.get());
    }
}
