package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.JAMAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class JAMFragment_MembersInjector implements sk0.b<JAMFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<JAMAnalytics> jamAnalyticsProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderManager> recommenderManagerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private JAMFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<RecommenderManager> jVar12, tk0.j<JAMAnalytics> jVar13, tk0.j<SelectParkAnalytics> jVar14, tk0.j<LinkedGuestUtils> jVar15, tk0.j<androidx.lifecycle.u1.c> jVar16) {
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
        this.recommenderManagerProvider = jVar12;
        this.jamAnalyticsProvider = jVar13;
        this.selectParkAnalyticsProvider = jVar14;
        this.linkedGuestUtilsProvider = jVar15;
        this.viewModelFactoryProvider = jVar16;
    }

    public static sk0.b<JAMFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<RecommenderManager> jVar12, tk0.j<JAMAnalytics> jVar13, tk0.j<SelectParkAnalytics> jVar14, tk0.j<LinkedGuestUtils> jVar15, tk0.j<androidx.lifecycle.u1.c> jVar16) {
        return new JAMFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectJamAnalytics(JAMFragment jAMFragment, JAMAnalytics jAMAnalytics) {
        jAMFragment.jamAnalytics = jAMAnalytics;
    }

    public static void injectLinkedGuestUtils(JAMFragment jAMFragment, LinkedGuestUtils linkedGuestUtils) {
        jAMFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectRecommenderManager(JAMFragment jAMFragment, RecommenderManager recommenderManager) {
        jAMFragment.recommenderManager = recommenderManager;
    }

    public static void injectSelectParkAnalytics(JAMFragment jAMFragment, SelectParkAnalytics selectParkAnalytics) {
        jAMFragment.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectViewModelFactory(JAMFragment jAMFragment, androidx.lifecycle.u1.c cVar) {
        jAMFragment.viewModelFactory = cVar;
    }

    public void injectMembers(JAMFragment jAMFragment) {
        com.disney.wdpro.commons.g.d(jAMFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(jAMFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(jAMFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(jAMFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(jAMFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(jAMFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(jAMFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(jAMFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(jAMFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(jAMFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(jAMFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectRecommenderManager(jAMFragment, (RecommenderManager) this.recommenderManagerProvider.get());
        injectJamAnalytics(jAMFragment, (JAMAnalytics) this.jamAnalyticsProvider.get());
        injectSelectParkAnalytics(jAMFragment, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
        injectLinkedGuestUtils(jAMFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectViewModelFactory(jAMFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
