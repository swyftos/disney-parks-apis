package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.DateAndParkAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DateParkSelectorFragment_MembersInjector implements sk0.b<DateParkSelectorFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DateAndParkAnalytics> dateAndParkAnalyticsProvider;
    private final tk0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private DateParkSelectorFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SelectParkAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<com.disney.wdpro.commons.x> jVar14, tk0.j<DateTimeUtils> jVar15, tk0.j<LiveConfigurations> jVar16, tk0.j<FacilityManager> jVar17, tk0.j<DateAndParkAnalytics> jVar18) {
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
        this.selectParkAnalyticsProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
        this.timeProvider = jVar14;
        this.dateTimeUtilsProvider = jVar15;
        this.liveConfigurationsProvider = jVar16;
        this.facilityManagerProvider = jVar17;
        this.dateAndParkAnalyticsProvider = jVar18;
    }

    public static sk0.b<DateParkSelectorFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SelectParkAnalytics> jVar12, tk0.j<androidx.lifecycle.u1.c> jVar13, tk0.j<com.disney.wdpro.commons.x> jVar14, tk0.j<DateTimeUtils> jVar15, tk0.j<LiveConfigurations> jVar16, tk0.j<FacilityManager> jVar17, tk0.j<DateAndParkAnalytics> jVar18) {
        return new DateParkSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectDateAndParkAnalytics(DateParkSelectorFragment dateParkSelectorFragment, DateAndParkAnalytics dateAndParkAnalytics) {
        dateParkSelectorFragment.dateAndParkAnalytics = dateAndParkAnalytics;
    }

    public static void injectDateTimeUtils(DateParkSelectorFragment dateParkSelectorFragment, DateTimeUtils dateTimeUtils) {
        dateParkSelectorFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectFacilityManager(DateParkSelectorFragment dateParkSelectorFragment, FacilityManager facilityManager) {
        dateParkSelectorFragment.facilityManager = facilityManager;
    }

    public static void injectLiveConfigurations(DateParkSelectorFragment dateParkSelectorFragment, LiveConfigurations liveConfigurations) {
        dateParkSelectorFragment.liveConfigurations = liveConfigurations;
    }

    public static void injectSelectParkAnalytics(DateParkSelectorFragment dateParkSelectorFragment, SelectParkAnalytics selectParkAnalytics) {
        dateParkSelectorFragment.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectTime(DateParkSelectorFragment dateParkSelectorFragment, com.disney.wdpro.commons.x xVar) {
        dateParkSelectorFragment.time = xVar;
    }

    public static void injectViewModelFactory(DateParkSelectorFragment dateParkSelectorFragment, androidx.lifecycle.u1.c cVar) {
        dateParkSelectorFragment.viewModelFactory = cVar;
    }

    public void injectMembers(DateParkSelectorFragment dateParkSelectorFragment) {
        com.disney.wdpro.commons.g.d(dateParkSelectorFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(dateParkSelectorFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(dateParkSelectorFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(dateParkSelectorFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(dateParkSelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(dateParkSelectorFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(dateParkSelectorFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(dateParkSelectorFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(dateParkSelectorFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(dateParkSelectorFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(dateParkSelectorFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectSelectParkAnalytics(dateParkSelectorFragment, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
        injectViewModelFactory(dateParkSelectorFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectTime(dateParkSelectorFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectDateTimeUtils(dateParkSelectorFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectLiveConfigurations(dateParkSelectorFragment, (LiveConfigurations) this.liveConfigurationsProvider.get());
        injectFacilityManager(dateParkSelectorFragment, (FacilityManager) this.facilityManagerProvider.get());
        injectDateAndParkAnalytics(dateParkSelectorFragment, (DateAndParkAnalytics) this.dateAndParkAnalyticsProvider.get());
    }
}
