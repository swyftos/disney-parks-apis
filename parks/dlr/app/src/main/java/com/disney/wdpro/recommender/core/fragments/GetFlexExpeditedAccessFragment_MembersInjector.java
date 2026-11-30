package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.EAExperiencesAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class GetFlexExpeditedAccessFragment_MembersInjector implements sk0.b<GetFlexExpeditedAccessFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<EAExperiencesAnalytics> eaExperiencesAnalyticsProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<yn.m> facilityStatusRepositoryProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private GetFlexExpeditedAccessFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<EAExperiencesAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<LinkedGuestUtils> jVar14, tk0.j<FacilityManager> jVar15, tk0.j<yn.m> jVar16, tk0.j<com.disney.wdpro.commons.x> jVar17, tk0.j<DateTimeUtils> jVar18) {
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
        this.eaExperiencesAnalyticsProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
        this.linkedGuestUtilsProvider = jVar14;
        this.facilityManagerProvider = jVar15;
        this.facilityStatusRepositoryProvider = jVar16;
        this.timeProvider = jVar17;
        this.dateTimeUtilsProvider = jVar18;
    }

    public static sk0.b<GetFlexExpeditedAccessFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<EAExperiencesAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<LinkedGuestUtils> jVar14, tk0.j<FacilityManager> jVar15, tk0.j<yn.m> jVar16, tk0.j<com.disney.wdpro.commons.x> jVar17, tk0.j<DateTimeUtils> jVar18) {
        return new GetFlexExpeditedAccessFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectDateTimeUtils(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, DateTimeUtils dateTimeUtils) {
        getFlexExpeditedAccessFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectEaExperiencesAnalytics(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, EAExperiencesAnalytics eAExperiencesAnalytics) {
        getFlexExpeditedAccessFragment.eaExperiencesAnalytics = eAExperiencesAnalytics;
    }

    public static void injectFacilityManager(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, FacilityManager facilityManager) {
        getFlexExpeditedAccessFragment.facilityManager = facilityManager;
    }

    public static void injectFacilityStatusRepository(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, yn.m mVar) {
        getFlexExpeditedAccessFragment.facilityStatusRepository = mVar;
    }

    public static void injectLinkedGuestUtils(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, LinkedGuestUtils linkedGuestUtils) {
        getFlexExpeditedAccessFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectTime(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, com.disney.wdpro.commons.x xVar) {
        getFlexExpeditedAccessFragment.time = xVar;
    }

    public static void injectViewModelFactory(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, androidx.lifecycle.u1.c cVar) {
        getFlexExpeditedAccessFragment.viewModelFactory = cVar;
    }

    public void injectMembers(GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment) {
        com.disney.wdpro.commons.g.d(getFlexExpeditedAccessFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(getFlexExpeditedAccessFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(getFlexExpeditedAccessFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(getFlexExpeditedAccessFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(getFlexExpeditedAccessFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(getFlexExpeditedAccessFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(getFlexExpeditedAccessFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(getFlexExpeditedAccessFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(getFlexExpeditedAccessFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(getFlexExpeditedAccessFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(getFlexExpeditedAccessFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectEaExperiencesAnalytics(getFlexExpeditedAccessFragment, (EAExperiencesAnalytics) this.eaExperiencesAnalyticsProvider.get());
        injectViewModelFactory(getFlexExpeditedAccessFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectLinkedGuestUtils(getFlexExpeditedAccessFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectFacilityManager(getFlexExpeditedAccessFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectFacilityStatusRepository(getFlexExpeditedAccessFragment, (yn.m) this.facilityStatusRepositoryProvider.get());
        injectTime(getFlexExpeditedAccessFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectDateTimeUtils(getFlexExpeditedAccessFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
