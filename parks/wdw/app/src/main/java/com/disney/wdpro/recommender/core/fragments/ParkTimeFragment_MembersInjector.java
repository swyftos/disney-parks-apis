package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.CreatePartyAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.JAMAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.park_time.RecommenderParkTimeViewModel;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class ParkTimeFragment_MembersInjector implements im0.b<ParkTimeFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<CreatePartyAnalytics> createPartyAnalyticsProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<ExperiencesAnalytics> experiencesAnalyticsProvider;
    private final jm0.j<FacilityManager> facilityManagerProvider;
    private final jm0.j<JAMAnalytics> jamAnalyticsProvider;
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<MAViewModelFactory<RecommenderParkTimeViewModel>> parkTimeViewModelFactoryProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private ParkTimeFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<androidx.lifecycle.u1.c> jVar12, jm0.j<SelectParkAnalytics> jVar13, jm0.j<JAMAnalytics> jVar14, jm0.j<ExperiencesAnalytics> jVar15, jm0.j<FacilityManager> jVar16, jm0.j<LinkedGuestUtils> jVar17, jm0.j<com.disney.wdpro.commons.x> jVar18, jm0.j<CreatePartyAnalytics> jVar19, jm0.j<MAViewModelFactory<RecommenderParkTimeViewModel>> jVar20) {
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
        this.selectParkAnalyticsProvider = jVar13;
        this.jamAnalyticsProvider = jVar14;
        this.experiencesAnalyticsProvider = jVar15;
        this.facilityManagerProvider = jVar16;
        this.linkedGuestUtilsProvider = jVar17;
        this.timeProvider = jVar18;
        this.createPartyAnalyticsProvider = jVar19;
        this.parkTimeViewModelFactoryProvider = jVar20;
    }

    public static im0.b<ParkTimeFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<androidx.lifecycle.u1.c> jVar12, jm0.j<SelectParkAnalytics> jVar13, jm0.j<JAMAnalytics> jVar14, jm0.j<ExperiencesAnalytics> jVar15, jm0.j<FacilityManager> jVar16, jm0.j<LinkedGuestUtils> jVar17, jm0.j<com.disney.wdpro.commons.x> jVar18, jm0.j<CreatePartyAnalytics> jVar19, jm0.j<MAViewModelFactory<RecommenderParkTimeViewModel>> jVar20) {
        return new ParkTimeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectCreatePartyAnalytics(ParkTimeFragment parkTimeFragment, CreatePartyAnalytics createPartyAnalytics) {
        parkTimeFragment.createPartyAnalytics = createPartyAnalytics;
    }

    public static void injectExperiencesAnalytics(ParkTimeFragment parkTimeFragment, ExperiencesAnalytics experiencesAnalytics) {
        parkTimeFragment.experiencesAnalytics = experiencesAnalytics;
    }

    public static void injectFacilityManager(ParkTimeFragment parkTimeFragment, FacilityManager facilityManager) {
        parkTimeFragment.facilityManager = facilityManager;
    }

    public static void injectJamAnalytics(ParkTimeFragment parkTimeFragment, JAMAnalytics jAMAnalytics) {
        parkTimeFragment.jamAnalytics = jAMAnalytics;
    }

    public static void injectLinkedGuestUtils(ParkTimeFragment parkTimeFragment, LinkedGuestUtils linkedGuestUtils) {
        parkTimeFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectParkTimeViewModelFactory(ParkTimeFragment parkTimeFragment, MAViewModelFactory<RecommenderParkTimeViewModel> mAViewModelFactory) {
        parkTimeFragment.parkTimeViewModelFactory = mAViewModelFactory;
    }

    public static void injectSelectParkAnalytics(ParkTimeFragment parkTimeFragment, SelectParkAnalytics selectParkAnalytics) {
        parkTimeFragment.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectTime(ParkTimeFragment parkTimeFragment, com.disney.wdpro.commons.x xVar) {
        parkTimeFragment.time = xVar;
    }

    public static void injectViewModelFactory(ParkTimeFragment parkTimeFragment, androidx.lifecycle.u1.c cVar) {
        parkTimeFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ParkTimeFragment parkTimeFragment) {
        com.disney.wdpro.commons.g.d(parkTimeFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(parkTimeFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(parkTimeFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(parkTimeFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(parkTimeFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(parkTimeFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(parkTimeFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(parkTimeFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(parkTimeFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(parkTimeFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(parkTimeFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectViewModelFactory(parkTimeFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectSelectParkAnalytics(parkTimeFragment, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
        injectJamAnalytics(parkTimeFragment, (JAMAnalytics) this.jamAnalyticsProvider.get());
        injectExperiencesAnalytics(parkTimeFragment, (ExperiencesAnalytics) this.experiencesAnalyticsProvider.get());
        injectFacilityManager(parkTimeFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectLinkedGuestUtils(parkTimeFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectTime(parkTimeFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectCreatePartyAnalytics(parkTimeFragment, (CreatePartyAnalytics) this.createPartyAnalyticsProvider.get());
        injectParkTimeViewModelFactory(parkTimeFragment, (MAViewModelFactory) this.parkTimeViewModelFactoryProvider.get());
    }
}
