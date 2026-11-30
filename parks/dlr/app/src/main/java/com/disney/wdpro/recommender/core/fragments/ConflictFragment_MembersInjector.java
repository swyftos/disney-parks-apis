package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.NotSoFastAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ConflictFragment_MembersInjector implements sk0.b<ConflictFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<NotSoFastAnalytics> notSoFastAnalyticsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private ConflictFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<NotSoFastAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13) {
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
        this.notSoFastAnalyticsProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
    }

    public static sk0.b<ConflictFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<NotSoFastAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13) {
        return new ConflictFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectNotSoFastAnalytics(ConflictFragment conflictFragment, NotSoFastAnalytics notSoFastAnalytics) {
        conflictFragment.notSoFastAnalytics = notSoFastAnalytics;
    }

    public static void injectViewModelFactory(ConflictFragment conflictFragment, androidx.lifecycle.u1.c cVar) {
        conflictFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ConflictFragment conflictFragment) {
        com.disney.wdpro.commons.g.d(conflictFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(conflictFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(conflictFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(conflictFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(conflictFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(conflictFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(conflictFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(conflictFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(conflictFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(conflictFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(conflictFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectNotSoFastAnalytics(conflictFragment, (NotSoFastAnalytics) this.notSoFastAnalyticsProvider.get());
        injectViewModelFactory(conflictFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
