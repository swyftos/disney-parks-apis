package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.JoinVQAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class JoinVirtualQueueFragment_MembersInjector implements sk0.b<JoinVirtualQueueFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<JoinVQAnalytics> joinVQAnalyticsProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private JoinVirtualQueueFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<JoinVQAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<FacilityManager> jVar14, tk0.j<SharedPreferences> jVar15, tk0.j<LinkedGuestUtils> jVar16, tk0.j<com.disney.wdpro.commons.x> jVar17) {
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
        this.joinVQAnalyticsProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
        this.facilityManagerProvider = jVar14;
        this.sharedPreferencesProvider = jVar15;
        this.linkedGuestUtilsProvider = jVar16;
        this.timeProvider = jVar17;
    }

    public static sk0.b<JoinVirtualQueueFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<JoinVQAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<FacilityManager> jVar14, tk0.j<SharedPreferences> jVar15, tk0.j<LinkedGuestUtils> jVar16, tk0.j<com.disney.wdpro.commons.x> jVar17) {
        return new JoinVirtualQueueFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectFacilityManager(JoinVirtualQueueFragment joinVirtualQueueFragment, FacilityManager facilityManager) {
        joinVirtualQueueFragment.facilityManager = facilityManager;
    }

    public static void injectJoinVQAnalytics(JoinVirtualQueueFragment joinVirtualQueueFragment, JoinVQAnalytics joinVQAnalytics) {
        joinVirtualQueueFragment.joinVQAnalytics = joinVQAnalytics;
    }

    public static void injectLinkedGuestUtils(JoinVirtualQueueFragment joinVirtualQueueFragment, LinkedGuestUtils linkedGuestUtils) {
        joinVirtualQueueFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectSharedPreferences(JoinVirtualQueueFragment joinVirtualQueueFragment, SharedPreferences sharedPreferences) {
        joinVirtualQueueFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectTime(JoinVirtualQueueFragment joinVirtualQueueFragment, com.disney.wdpro.commons.x xVar) {
        joinVirtualQueueFragment.time = xVar;
    }

    public static void injectViewModelFactory(JoinVirtualQueueFragment joinVirtualQueueFragment, androidx.lifecycle.u1.c cVar) {
        joinVirtualQueueFragment.viewModelFactory = cVar;
    }

    public void injectMembers(JoinVirtualQueueFragment joinVirtualQueueFragment) {
        com.disney.wdpro.commons.g.d(joinVirtualQueueFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(joinVirtualQueueFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(joinVirtualQueueFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(joinVirtualQueueFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(joinVirtualQueueFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(joinVirtualQueueFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(joinVirtualQueueFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(joinVirtualQueueFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(joinVirtualQueueFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(joinVirtualQueueFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(joinVirtualQueueFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectJoinVQAnalytics(joinVirtualQueueFragment, (JoinVQAnalytics) this.joinVQAnalyticsProvider.get());
        injectViewModelFactory(joinVirtualQueueFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectFacilityManager(joinVirtualQueueFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectSharedPreferences(joinVirtualQueueFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectLinkedGuestUtils(joinVirtualQueueFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectTime(joinVirtualQueueFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
