package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.CreatePartyAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CreatePartyFragment_MembersInjector implements sk0.b<CreatePartyFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<CreatePartyAnalytics> createPartyAnalyticsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<ExperiencesAnalytics> experiencesAnalyticsProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<RecommenderManager> recommenderManagerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private CreatePartyFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<RecommenderManager> jVar12, tk0.j<FacilityManager> jVar13, tk0.j<com.disney.wdpro.commons.x> jVar14, tk0.j<LinkedGuestUtils> jVar15, tk0.j<androidx.lifecycle.u1.c> jVar16, tk0.j<com.disney.wdpro.commons.n> jVar17, tk0.j<CreatePartyAnalytics> jVar18, tk0.j<ExperiencesAnalytics> jVar19) {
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
        this.facilityManagerProvider = jVar13;
        this.timeProvider = jVar14;
        this.linkedGuestUtilsProvider = jVar15;
        this.viewModelFactoryProvider = jVar16;
        this.parkAppConfigurationProvider = jVar17;
        this.createPartyAnalyticsProvider = jVar18;
        this.experiencesAnalyticsProvider = jVar19;
    }

    public static sk0.b<CreatePartyFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<RecommenderManager> jVar12, tk0.j<FacilityManager> jVar13, tk0.j<com.disney.wdpro.commons.x> jVar14, tk0.j<LinkedGuestUtils> jVar15, tk0.j<androidx.lifecycle.u1.c> jVar16, tk0.j<com.disney.wdpro.commons.n> jVar17, tk0.j<CreatePartyAnalytics> jVar18, tk0.j<ExperiencesAnalytics> jVar19) {
        return new CreatePartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static void injectCreatePartyAnalytics(CreatePartyFragment createPartyFragment, CreatePartyAnalytics createPartyAnalytics) {
        createPartyFragment.createPartyAnalytics = createPartyAnalytics;
    }

    public static void injectExperiencesAnalytics(CreatePartyFragment createPartyFragment, ExperiencesAnalytics experiencesAnalytics) {
        createPartyFragment.experiencesAnalytics = experiencesAnalytics;
    }

    public static void injectFacilityManager(CreatePartyFragment createPartyFragment, FacilityManager facilityManager) {
        createPartyFragment.facilityManager = facilityManager;
    }

    public static void injectLinkedGuestUtils(CreatePartyFragment createPartyFragment, LinkedGuestUtils linkedGuestUtils) {
        createPartyFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectParkAppConfiguration(CreatePartyFragment createPartyFragment, com.disney.wdpro.commons.n nVar) {
        createPartyFragment.parkAppConfiguration = nVar;
    }

    public static void injectRecommenderManager(CreatePartyFragment createPartyFragment, RecommenderManager recommenderManager) {
        createPartyFragment.recommenderManager = recommenderManager;
    }

    public static void injectTime(CreatePartyFragment createPartyFragment, com.disney.wdpro.commons.x xVar) {
        createPartyFragment.time = xVar;
    }

    public static void injectViewModelFactory(CreatePartyFragment createPartyFragment, androidx.lifecycle.u1.c cVar) {
        createPartyFragment.viewModelFactory = cVar;
    }

    public void injectMembers(CreatePartyFragment createPartyFragment) {
        com.disney.wdpro.commons.g.d(createPartyFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(createPartyFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(createPartyFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(createPartyFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(createPartyFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(createPartyFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(createPartyFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(createPartyFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(createPartyFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(createPartyFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(createPartyFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectRecommenderManager(createPartyFragment, (RecommenderManager) this.recommenderManagerProvider.get());
        injectFacilityManager(createPartyFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectTime(createPartyFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectLinkedGuestUtils(createPartyFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectViewModelFactory(createPartyFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectParkAppConfiguration(createPartyFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectCreatePartyAnalytics(createPartyFragment, (CreatePartyAnalytics) this.createPartyAnalyticsProvider.get());
        injectExperiencesAnalytics(createPartyFragment, (ExperiencesAnalytics) this.experiencesAnalyticsProvider.get());
    }
}
