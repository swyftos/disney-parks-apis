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
public final class GetExpeditedAccessFragment_MembersInjector implements sk0.b<GetExpeditedAccessFragment> {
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

    private GetExpeditedAccessFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<EAExperiencesAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<FacilityManager> jVar14, tk0.j<yn.m> jVar15, tk0.j<LinkedGuestUtils> jVar16, tk0.j<DateTimeUtils> jVar17, tk0.j<com.disney.wdpro.commons.x> jVar18) {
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
        this.facilityManagerProvider = jVar14;
        this.facilityStatusRepositoryProvider = jVar15;
        this.linkedGuestUtilsProvider = jVar16;
        this.dateTimeUtilsProvider = jVar17;
        this.timeProvider = jVar18;
    }

    public static sk0.b<GetExpeditedAccessFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<EAExperiencesAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<FacilityManager> jVar14, tk0.j<yn.m> jVar15, tk0.j<LinkedGuestUtils> jVar16, tk0.j<DateTimeUtils> jVar17, tk0.j<com.disney.wdpro.commons.x> jVar18) {
        return new GetExpeditedAccessFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectDateTimeUtils(GetExpeditedAccessFragment getExpeditedAccessFragment, DateTimeUtils dateTimeUtils) {
        getExpeditedAccessFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectEaExperiencesAnalytics(GetExpeditedAccessFragment getExpeditedAccessFragment, EAExperiencesAnalytics eAExperiencesAnalytics) {
        getExpeditedAccessFragment.eaExperiencesAnalytics = eAExperiencesAnalytics;
    }

    public static void injectFacilityManager(GetExpeditedAccessFragment getExpeditedAccessFragment, FacilityManager facilityManager) {
        getExpeditedAccessFragment.facilityManager = facilityManager;
    }

    public static void injectFacilityStatusRepository(GetExpeditedAccessFragment getExpeditedAccessFragment, yn.m mVar) {
        getExpeditedAccessFragment.facilityStatusRepository = mVar;
    }

    public static void injectLinkedGuestUtils(GetExpeditedAccessFragment getExpeditedAccessFragment, LinkedGuestUtils linkedGuestUtils) {
        getExpeditedAccessFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectTime(GetExpeditedAccessFragment getExpeditedAccessFragment, com.disney.wdpro.commons.x xVar) {
        getExpeditedAccessFragment.time = xVar;
    }

    public static void injectViewModelFactory(GetExpeditedAccessFragment getExpeditedAccessFragment, androidx.lifecycle.u1.c cVar) {
        getExpeditedAccessFragment.viewModelFactory = cVar;
    }

    public void injectMembers(GetExpeditedAccessFragment getExpeditedAccessFragment) {
        com.disney.wdpro.commons.g.d(getExpeditedAccessFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(getExpeditedAccessFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(getExpeditedAccessFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(getExpeditedAccessFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(getExpeditedAccessFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(getExpeditedAccessFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(getExpeditedAccessFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(getExpeditedAccessFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(getExpeditedAccessFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(getExpeditedAccessFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(getExpeditedAccessFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectEaExperiencesAnalytics(getExpeditedAccessFragment, (EAExperiencesAnalytics) this.eaExperiencesAnalyticsProvider.get());
        injectViewModelFactory(getExpeditedAccessFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectFacilityManager(getExpeditedAccessFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectFacilityStatusRepository(getExpeditedAccessFragment, (yn.m) this.facilityStatusRepositoryProvider.get());
        injectLinkedGuestUtils(getExpeditedAccessFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectDateTimeUtils(getExpeditedAccessFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectTime(getExpeditedAccessFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
