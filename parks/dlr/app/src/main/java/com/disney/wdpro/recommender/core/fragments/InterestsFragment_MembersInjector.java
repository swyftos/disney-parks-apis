package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.InterestsAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class InterestsFragment_MembersInjector implements sk0.b<InterestsFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<InterestsAnalytics> interestsAnalyticsProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private InterestsFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<InterestsAnalytics> jVar12, tk0.j<com.disney.wdpro.commons.x> jVar13, tk0.j<LinkedGuestUtils> jVar14, tk0.j<androidx.lifecycle.u1.c> jVar15) {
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
        this.interestsAnalyticsProvider = jVar12;
        this.timeProvider = jVar13;
        this.linkedGuestUtilsProvider = jVar14;
        this.viewModelFactoryProvider = jVar15;
    }

    public static sk0.b<InterestsFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<InterestsAnalytics> jVar12, tk0.j<com.disney.wdpro.commons.x> jVar13, tk0.j<LinkedGuestUtils> jVar14, tk0.j<androidx.lifecycle.u1.c> jVar15) {
        return new InterestsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectInterestsAnalytics(InterestsFragment interestsFragment, InterestsAnalytics interestsAnalytics) {
        interestsFragment.interestsAnalytics = interestsAnalytics;
    }

    public static void injectLinkedGuestUtils(InterestsFragment interestsFragment, LinkedGuestUtils linkedGuestUtils) {
        interestsFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectTime(InterestsFragment interestsFragment, com.disney.wdpro.commons.x xVar) {
        interestsFragment.time = xVar;
    }

    public static void injectViewModelFactory(InterestsFragment interestsFragment, androidx.lifecycle.u1.c cVar) {
        interestsFragment.viewModelFactory = cVar;
    }

    public void injectMembers(InterestsFragment interestsFragment) {
        com.disney.wdpro.commons.g.d(interestsFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(interestsFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(interestsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(interestsFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(interestsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(interestsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(interestsFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(interestsFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(interestsFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(interestsFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(interestsFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectInterestsAnalytics(interestsFragment, (InterestsAnalytics) this.interestsAnalyticsProvider.get());
        injectTime(interestsFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectLinkedGuestUtils(interestsFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectViewModelFactory(interestsFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
