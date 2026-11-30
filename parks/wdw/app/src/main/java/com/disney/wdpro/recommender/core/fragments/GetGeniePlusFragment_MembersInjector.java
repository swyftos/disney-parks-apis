package com.disney.wdpro.recommender.core.fragments;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.GeniePlusAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes25.dex */
public final class GetGeniePlusFragment_MembersInjector implements im0.b<GetGeniePlusFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DateTimeUtils> dateTimeUtilsProvider;
    private final jm0.j<DestinationCode> destinationCodeProvider;
    private final jm0.j<GeniePlusAnalytics> geniePlusAnalyticsProvider;
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PicassoUtils> picassoUtilsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private GetGeniePlusFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<GeniePlusAnalytics> jVar12, jm0.j<PicassoUtils> jVar13, jm0.j<androidx.lifecycle.u1.c> jVar14, jm0.j<LinkedGuestUtils> jVar15, jm0.j<DateTimeUtils> jVar16, jm0.j<Vendomatic> jVar17, jm0.j<com.disney.wdpro.commons.j> jVar18, jm0.j<com.disney.wdpro.commons.x> jVar19, jm0.j<com.disney.wdpro.commons.utils.a> jVar20) {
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
        this.geniePlusAnalyticsProvider = jVar12;
        this.picassoUtilsProvider = jVar13;
        this.viewModelFactoryProvider = jVar14;
        this.linkedGuestUtilsProvider = jVar15;
        this.dateTimeUtilsProvider = jVar16;
        this.vendomaticProvider = jVar17;
        this.commonsEnvironmentProvider = jVar18;
        this.timeProvider = jVar19;
        this.appVersionUtilsProvider = jVar20;
    }

    public static im0.b<GetGeniePlusFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RecommenderThemer> jVar9, jm0.j<DestinationCode> jVar10, jm0.j<AnalyticsUtils> jVar11, jm0.j<GeniePlusAnalytics> jVar12, jm0.j<PicassoUtils> jVar13, jm0.j<androidx.lifecycle.u1.c> jVar14, jm0.j<LinkedGuestUtils> jVar15, jm0.j<DateTimeUtils> jVar16, jm0.j<Vendomatic> jVar17, jm0.j<com.disney.wdpro.commons.j> jVar18, jm0.j<com.disney.wdpro.commons.x> jVar19, jm0.j<com.disney.wdpro.commons.utils.a> jVar20) {
        return new GetGeniePlusFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectAppVersionUtils(GetGeniePlusFragment getGeniePlusFragment, com.disney.wdpro.commons.utils.a aVar) {
        getGeniePlusFragment.appVersionUtils = aVar;
    }

    public static void injectCommonsEnvironment(GetGeniePlusFragment getGeniePlusFragment, com.disney.wdpro.commons.j jVar) {
        getGeniePlusFragment.commonsEnvironment = jVar;
    }

    public static void injectDateTimeUtils(GetGeniePlusFragment getGeniePlusFragment, DateTimeUtils dateTimeUtils) {
        getGeniePlusFragment.dateTimeUtils = dateTimeUtils;
    }

    public static void injectGeniePlusAnalytics(GetGeniePlusFragment getGeniePlusFragment, GeniePlusAnalytics geniePlusAnalytics) {
        getGeniePlusFragment.geniePlusAnalytics = geniePlusAnalytics;
    }

    public static void injectLinkedGuestUtils(GetGeniePlusFragment getGeniePlusFragment, LinkedGuestUtils linkedGuestUtils) {
        getGeniePlusFragment.linkedGuestUtils = linkedGuestUtils;
    }

    public static void injectPicassoUtils(GetGeniePlusFragment getGeniePlusFragment, PicassoUtils picassoUtils) {
        getGeniePlusFragment.picassoUtils = picassoUtils;
    }

    public static void injectTime(GetGeniePlusFragment getGeniePlusFragment, com.disney.wdpro.commons.x xVar) {
        getGeniePlusFragment.time = xVar;
    }

    public static void injectVendomatic(GetGeniePlusFragment getGeniePlusFragment, Vendomatic vendomatic) {
        getGeniePlusFragment.vendomatic = vendomatic;
    }

    public static void injectViewModelFactory(GetGeniePlusFragment getGeniePlusFragment, androidx.lifecycle.u1.c cVar) {
        getGeniePlusFragment.viewModelFactory = cVar;
    }

    public void injectMembers(GetGeniePlusFragment getGeniePlusFragment) {
        com.disney.wdpro.commons.g.d(getGeniePlusFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(getGeniePlusFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(getGeniePlusFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(getGeniePlusFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(getGeniePlusFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(getGeniePlusFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(getGeniePlusFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(getGeniePlusFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(getGeniePlusFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(getGeniePlusFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(getGeniePlusFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectGeniePlusAnalytics(getGeniePlusFragment, (GeniePlusAnalytics) this.geniePlusAnalyticsProvider.get());
        injectPicassoUtils(getGeniePlusFragment, (PicassoUtils) this.picassoUtilsProvider.get());
        injectViewModelFactory(getGeniePlusFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectLinkedGuestUtils(getGeniePlusFragment, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
        injectDateTimeUtils(getGeniePlusFragment, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectVendomatic(getGeniePlusFragment, (Vendomatic) this.vendomaticProvider.get());
        injectCommonsEnvironment(getGeniePlusFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectTime(getGeniePlusFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectAppVersionUtils(getGeniePlusFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
