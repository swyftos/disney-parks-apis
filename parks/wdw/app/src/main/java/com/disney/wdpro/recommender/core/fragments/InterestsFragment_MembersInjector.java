package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.InterestsAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class InterestsFragment_MembersInjector implements im0.b<InterestsFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<InterestsAnalytics> interestsAnalyticsProvider;
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private InterestsFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<InterestsAnalytics> jVar12, jm0.j<com.disney.wdpro.commons.x> jVar13, jm0.j<LinkedGuestUtils> jVar14, jm0.j<androidx.lifecycle.u1.c> jVar15) {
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

    public static im0.b<InterestsFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<InterestsAnalytics> jVar12, jm0.j<com.disney.wdpro.commons.x> jVar13, jm0.j<LinkedGuestUtils> jVar14, jm0.j<androidx.lifecycle.u1.c> jVar15) {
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
        com.disney.wdpro.commons.g.c(interestsFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(interestsFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(interestsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(interestsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(interestsFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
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
