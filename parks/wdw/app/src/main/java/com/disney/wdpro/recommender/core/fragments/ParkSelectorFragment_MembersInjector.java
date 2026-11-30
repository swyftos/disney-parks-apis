package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.DateAndParkAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class ParkSelectorFragment_MembersInjector implements im0.b<ParkSelectorFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DateAndParkAnalytics> dateAndParkAnalyticsProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<FacilityManager> facilityManagerProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PicassoUtils> picassoUtilsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private ParkSelectorFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<DateAndParkAnalytics> jVar12, jm0.j<androidx.lifecycle.u1.c> jVar13, jm0.j<FacilityManager> jVar14, jm0.j<PicassoUtils> jVar15, jm0.j<com.disney.wdpro.commons.x> jVar16, jm0.j<LiveConfigurations> jVar17) {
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
        this.dateAndParkAnalyticsProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
        this.facilityManagerProvider = jVar14;
        this.picassoUtilsProvider = jVar15;
        this.timeProvider = jVar16;
        this.liveConfigurationsProvider = jVar17;
    }

    public static im0.b<ParkSelectorFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<DateAndParkAnalytics> jVar12, jm0.j<androidx.lifecycle.u1.c> jVar13, jm0.j<FacilityManager> jVar14, jm0.j<PicassoUtils> jVar15, jm0.j<com.disney.wdpro.commons.x> jVar16, jm0.j<LiveConfigurations> jVar17) {
        return new ParkSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectDateAndParkAnalytics(ParkSelectorFragment parkSelectorFragment, DateAndParkAnalytics dateAndParkAnalytics) {
        parkSelectorFragment.dateAndParkAnalytics = dateAndParkAnalytics;
    }

    public static void injectFacilityManager(ParkSelectorFragment parkSelectorFragment, FacilityManager facilityManager) {
        parkSelectorFragment.facilityManager = facilityManager;
    }

    public static void injectLiveConfigurations(ParkSelectorFragment parkSelectorFragment, LiveConfigurations liveConfigurations) {
        parkSelectorFragment.liveConfigurations = liveConfigurations;
    }

    public static void injectPicassoUtils(ParkSelectorFragment parkSelectorFragment, PicassoUtils picassoUtils) {
        parkSelectorFragment.picassoUtils = picassoUtils;
    }

    public static void injectTime(ParkSelectorFragment parkSelectorFragment, com.disney.wdpro.commons.x xVar) {
        parkSelectorFragment.time = xVar;
    }

    public static void injectViewModelFactory(ParkSelectorFragment parkSelectorFragment, androidx.lifecycle.u1.c cVar) {
        parkSelectorFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ParkSelectorFragment parkSelectorFragment) {
        com.disney.wdpro.commons.g.d(parkSelectorFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(parkSelectorFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(parkSelectorFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(parkSelectorFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(parkSelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(parkSelectorFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(parkSelectorFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(parkSelectorFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(parkSelectorFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(parkSelectorFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(parkSelectorFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectDateAndParkAnalytics(parkSelectorFragment, (DateAndParkAnalytics) this.dateAndParkAnalyticsProvider.get());
        injectViewModelFactory(parkSelectorFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectFacilityManager(parkSelectorFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectPicassoUtils(parkSelectorFragment, (PicassoUtils) this.picassoUtilsProvider.get());
        injectTime(parkSelectorFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectLiveConfigurations(parkSelectorFragment, (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
