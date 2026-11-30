package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.DFMAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class DownForMaintenanceFragment_MembersInjector implements im0.b<DownForMaintenanceFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<DFMAnalytics> analyticsProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private DownForMaintenanceFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<DFMAnalytics> jVar12, jm0.j<androidx.lifecycle.u1.c> jVar13) {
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
        this.analyticsProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
    }

    public static im0.b<DownForMaintenanceFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<DFMAnalytics> jVar12, jm0.j<androidx.lifecycle.u1.c> jVar13) {
        return new DownForMaintenanceFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectAnalytics(DownForMaintenanceFragment downForMaintenanceFragment, DFMAnalytics dFMAnalytics) {
        downForMaintenanceFragment.analytics = dFMAnalytics;
    }

    public static void injectViewModelFactory(DownForMaintenanceFragment downForMaintenanceFragment, androidx.lifecycle.u1.c cVar) {
        downForMaintenanceFragment.viewModelFactory = cVar;
    }

    public void injectMembers(DownForMaintenanceFragment downForMaintenanceFragment) {
        com.disney.wdpro.commons.g.d(downForMaintenanceFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(downForMaintenanceFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(downForMaintenanceFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(downForMaintenanceFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(downForMaintenanceFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(downForMaintenanceFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(downForMaintenanceFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(downForMaintenanceFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(downForMaintenanceFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(downForMaintenanceFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(downForMaintenanceFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectAnalytics(downForMaintenanceFragment, (DFMAnalytics) this.analyticsProvider.get());
        injectViewModelFactory(downForMaintenanceFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
