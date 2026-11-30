package com.disney.wdpro.recommender.core.fragments;

import android.content.SharedPreferences;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment_MembersInjector;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.onboarding.CreatePartyAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.WelcomeAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class WelcomeFragment_MembersInjector implements sk0.b<WelcomeFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<CreatePartyAnalytics> createPartyAnalyticsProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPreferencesProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;
    private final tk0.j<WelcomeAnalytics> welcomeAnalyticsProvider;

    private WelcomeFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SharedPreferences> jVar12, tk0.j<PicassoUtils> jVar13, tk0.j<androidx.lifecycle.u1.c> jVar14, tk0.j<WelcomeAnalytics> jVar15, tk0.j<CreatePartyAnalytics> jVar16) {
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
        this.sharedPreferencesProvider = jVar12;
        this.picassoUtilsProvider = jVar13;
        this.viewModelFactoryProvider = jVar14;
        this.welcomeAnalyticsProvider = jVar15;
        this.createPartyAnalyticsProvider = jVar16;
    }

    public static sk0.b<WelcomeFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<RecommenderThemer> jVar9, tk0.j<DestinationCode> jVar10, tk0.j<AnalyticsUtils> jVar11, tk0.j<SharedPreferences> jVar12, tk0.j<PicassoUtils> jVar13, tk0.j<androidx.lifecycle.u1.c> jVar14, tk0.j<WelcomeAnalytics> jVar15, tk0.j<CreatePartyAnalytics> jVar16) {
        return new WelcomeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectCreatePartyAnalytics(WelcomeFragment welcomeFragment, CreatePartyAnalytics createPartyAnalytics) {
        welcomeFragment.createPartyAnalytics = createPartyAnalytics;
    }

    public static void injectPicassoUtils(WelcomeFragment welcomeFragment, PicassoUtils picassoUtils) {
        welcomeFragment.picassoUtils = picassoUtils;
    }

    public static void injectSharedPreferences(WelcomeFragment welcomeFragment, SharedPreferences sharedPreferences) {
        welcomeFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectViewModelFactory(WelcomeFragment welcomeFragment, androidx.lifecycle.u1.c cVar) {
        welcomeFragment.viewModelFactory = cVar;
    }

    public static void injectWelcomeAnalytics(WelcomeFragment welcomeFragment, WelcomeAnalytics welcomeAnalytics) {
        welcomeFragment.welcomeAnalytics = welcomeAnalytics;
    }

    public void injectMembers(WelcomeFragment welcomeFragment) {
        com.disney.wdpro.commons.g.d(welcomeFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(welcomeFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(welcomeFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(welcomeFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(welcomeFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(welcomeFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(welcomeFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(welcomeFragment, (dagger.android.f) this.androidInjectorProvider.get());
        RecommenderBaseFragment_MembersInjector.injectRecommenderThemer(welcomeFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
        RecommenderBaseFragment_MembersInjector.injectDestinationCode(welcomeFragment, (DestinationCode) this.destinationCodeProvider.get());
        RecommenderBaseFragment_MembersInjector.injectAnalyticsUtils(welcomeFragment, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectSharedPreferences(welcomeFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectPicassoUtils(welcomeFragment, (PicassoUtils) this.picassoUtilsProvider.get());
        injectViewModelFactory(welcomeFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
        injectWelcomeAnalytics(welcomeFragment, (WelcomeAnalytics) this.welcomeAnalyticsProvider.get());
        injectCreatePartyAnalytics(welcomeFragment, (CreatePartyAnalytics) this.createPartyAnalyticsProvider.get());
    }
}
