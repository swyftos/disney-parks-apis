package com.disney.wdpro.my_plans_ui.ui.activity;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.presentation.presenter.FilterTogglePresenter;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansLandingActivity_MembersInjector implements sk0.b<MyPlansLandingActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<MyPlansConfiguration> myPlansConfigurationProvider;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<FilterTogglePresenter> presenterProvider;
    private final tk0.j<ResortHybridEnvironment> resortHybridEnvironmentProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<x> timeProvider;

    private MyPlansLandingActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<x> jVar11, tk0.j<i0> jVar12, tk0.j<MyPlansConfiguration> jVar13, tk0.j<FilterTogglePresenter> jVar14, tk0.j<MyPlansRepository> jVar15, tk0.j<ResortHybridEnvironment> jVar16) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.myPlansConfigurationProvider = jVar13;
        this.presenterProvider = jVar14;
        this.myPlansRepositoryProvider = jVar15;
        this.resortHybridEnvironmentProvider = jVar16;
    }

    public static sk0.b<MyPlansLandingActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<x> jVar11, tk0.j<i0> jVar12, tk0.j<MyPlansConfiguration> jVar13, tk0.j<FilterTogglePresenter> jVar14, tk0.j<MyPlansRepository> jVar15, tk0.j<ResortHybridEnvironment> jVar16) {
        return new MyPlansLandingActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectMyPlansConfiguration(MyPlansLandingActivity myPlansLandingActivity, MyPlansConfiguration myPlansConfiguration) {
        myPlansLandingActivity.myPlansConfiguration = myPlansConfiguration;
    }

    public static void injectMyPlansRepository(MyPlansLandingActivity myPlansLandingActivity, MyPlansRepository myPlansRepository) {
        myPlansLandingActivity.myPlansRepository = myPlansRepository;
    }

    public static void injectPresenter(MyPlansLandingActivity myPlansLandingActivity, FilterTogglePresenter filterTogglePresenter) {
        myPlansLandingActivity.presenter = filterTogglePresenter;
    }

    public static void injectResortHybridEnvironment(MyPlansLandingActivity myPlansLandingActivity, ResortHybridEnvironment resortHybridEnvironment) {
        myPlansLandingActivity.resortHybridEnvironment = resortHybridEnvironment;
    }

    public void injectMembers(MyPlansLandingActivity myPlansLandingActivity) {
        com.disney.wdpro.commons.e.e(myPlansLandingActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(myPlansLandingActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(myPlansLandingActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(myPlansLandingActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(myPlansLandingActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(myPlansLandingActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(myPlansLandingActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(myPlansLandingActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(myPlansLandingActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(myPlansLandingActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b(myPlansLandingActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a(myPlansLandingActivity, (i0) this.navigationBarStrategyProvider.get());
        injectMyPlansConfiguration(myPlansLandingActivity, (MyPlansConfiguration) this.myPlansConfigurationProvider.get());
        injectPresenter(myPlansLandingActivity, (FilterTogglePresenter) this.presenterProvider.get());
        injectMyPlansRepository(myPlansLandingActivity, (MyPlansRepository) this.myPlansRepositoryProvider.get());
        injectResortHybridEnvironment(myPlansLandingActivity, (ResortHybridEnvironment) this.resortHybridEnvironmentProvider.get());
    }
}
