package com.disney.wdpro.my_plans_ui.ui.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansNewRelicManager;
import com.disney.wdpro.my_plans_ui.presentation.presenter.MyPlansFilterPresenter;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansLandingFragment_MembersInjector implements sk0.b<MyPlansLandingFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<MyPlansConfiguration> myPlansConfigurationProvider;
    private final j<MyPlansNewRelicManager> myPlansNewRelicManagerProvider;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<MyPlansFilterPresenter> presenterProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;

    private MyPlansLandingFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<x> jVar9, j<MyPlansConfiguration> jVar10, j<MyPlansFilterPresenter> jVar11, j<MyPlansRepository> jVar12, j<MyPlansNewRelicManager> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.timeProvider = jVar9;
        this.myPlansConfigurationProvider = jVar10;
        this.presenterProvider = jVar11;
        this.myPlansRepositoryProvider = jVar12;
        this.myPlansNewRelicManagerProvider = jVar13;
    }

    public static sk0.b<MyPlansLandingFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<x> jVar9, j<MyPlansConfiguration> jVar10, j<MyPlansFilterPresenter> jVar11, j<MyPlansRepository> jVar12, j<MyPlansNewRelicManager> jVar13) {
        return new MyPlansLandingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectMyPlansConfiguration(MyPlansLandingFragment myPlansLandingFragment, MyPlansConfiguration myPlansConfiguration) {
        myPlansLandingFragment.myPlansConfiguration = myPlansConfiguration;
    }

    public static void injectMyPlansNewRelicManager(MyPlansLandingFragment myPlansLandingFragment, MyPlansNewRelicManager myPlansNewRelicManager) {
        myPlansLandingFragment.myPlansNewRelicManager = myPlansNewRelicManager;
    }

    public static void injectMyPlansRepository(MyPlansLandingFragment myPlansLandingFragment, MyPlansRepository myPlansRepository) {
        myPlansLandingFragment.myPlansRepository = myPlansRepository;
    }

    public static void injectPresenter(MyPlansLandingFragment myPlansLandingFragment, MyPlansFilterPresenter myPlansFilterPresenter) {
        myPlansLandingFragment.presenter = myPlansFilterPresenter;
    }

    public static void injectTime(MyPlansLandingFragment myPlansLandingFragment, x xVar) {
        myPlansLandingFragment.time = xVar;
    }

    public void injectMembers(MyPlansLandingFragment myPlansLandingFragment) {
        g.d(myPlansLandingFragment, (StickyEventBus) this.busProvider.get());
        g.a(myPlansLandingFragment, (k) this.analyticsHelperProvider.get());
        g.c(myPlansLandingFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(myPlansLandingFragment, (o) this.crashHelperProvider.get());
        g.f(myPlansLandingFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(myPlansLandingFragment, (Optional) this.screenReporterProvider.get());
        g.h(myPlansLandingFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(myPlansLandingFragment, (f) this.androidInjectorProvider.get());
        injectTime(myPlansLandingFragment, (x) this.timeProvider.get());
        injectMyPlansConfiguration(myPlansLandingFragment, (MyPlansConfiguration) this.myPlansConfigurationProvider.get());
        injectPresenter(myPlansLandingFragment, (MyPlansFilterPresenter) this.presenterProvider.get());
        injectMyPlansRepository(myPlansLandingFragment, (MyPlansRepository) this.myPlansRepositoryProvider.get());
        injectMyPlansNewRelicManager(myPlansLandingFragment, (MyPlansNewRelicManager) this.myPlansNewRelicManagerProvider.get());
    }
}
