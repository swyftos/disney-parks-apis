package com.disney.wdpro.my_plans_ui.ui.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.presentation.presenter.EECDetailsPresenter;
import com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansEECDetailScreenFragment_MembersInjector implements sk0.b<MyPlansEECDetailScreenFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<n> facilityUIManagerProvider;
    private final j<MyPlansConfiguration> myPlansConfigurationProvider;
    private final j<MyPlansManager> myPlansManagerProvider;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<EECDetailsPresenter<EECDetailsView>> presenterProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;

    private MyPlansEECDetailScreenFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<EECDetailsPresenter<EECDetailsView>> jVar9, j<x> jVar10, j<MyPlansManager> jVar11, j<MyPlansConfiguration> jVar12, j<n> jVar13, j<MyPlansRepository> jVar14) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.presenterProvider = jVar9;
        this.timeProvider = jVar10;
        this.myPlansManagerProvider = jVar11;
        this.myPlansConfigurationProvider = jVar12;
        this.facilityUIManagerProvider = jVar13;
        this.myPlansRepositoryProvider = jVar14;
    }

    public static sk0.b<MyPlansEECDetailScreenFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<EECDetailsPresenter<EECDetailsView>> jVar9, j<x> jVar10, j<MyPlansManager> jVar11, j<MyPlansConfiguration> jVar12, j<n> jVar13, j<MyPlansRepository> jVar14) {
        return new MyPlansEECDetailScreenFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectFacilityUIManager(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, n nVar) {
        myPlansEECDetailScreenFragment.facilityUIManager = nVar;
    }

    public static void injectMyPlansConfiguration(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, MyPlansConfiguration myPlansConfiguration) {
        myPlansEECDetailScreenFragment.myPlansConfiguration = myPlansConfiguration;
    }

    public static void injectMyPlansManager(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, MyPlansManager myPlansManager) {
        myPlansEECDetailScreenFragment.myPlansManager = myPlansManager;
    }

    public static void injectMyPlansRepository(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, MyPlansRepository myPlansRepository) {
        myPlansEECDetailScreenFragment.myPlansRepository = myPlansRepository;
    }

    public static void injectPresenter(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, EECDetailsPresenter<EECDetailsView> eECDetailsPresenter) {
        myPlansEECDetailScreenFragment.presenter = eECDetailsPresenter;
    }

    public static void injectTime(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment, x xVar) {
        myPlansEECDetailScreenFragment.time = xVar;
    }

    public void injectMembers(MyPlansEECDetailScreenFragment myPlansEECDetailScreenFragment) {
        g.d(myPlansEECDetailScreenFragment, (StickyEventBus) this.busProvider.get());
        g.a(myPlansEECDetailScreenFragment, (k) this.analyticsHelperProvider.get());
        g.c(myPlansEECDetailScreenFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(myPlansEECDetailScreenFragment, (o) this.crashHelperProvider.get());
        g.f(myPlansEECDetailScreenFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(myPlansEECDetailScreenFragment, (Optional) this.screenReporterProvider.get());
        g.h(myPlansEECDetailScreenFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(myPlansEECDetailScreenFragment, (f) this.androidInjectorProvider.get());
        injectPresenter(myPlansEECDetailScreenFragment, (EECDetailsPresenter) this.presenterProvider.get());
        injectTime(myPlansEECDetailScreenFragment, (x) this.timeProvider.get());
        injectMyPlansManager(myPlansEECDetailScreenFragment, (MyPlansManager) this.myPlansManagerProvider.get());
        injectMyPlansConfiguration(myPlansEECDetailScreenFragment, (MyPlansConfiguration) this.myPlansConfigurationProvider.get());
        injectFacilityUIManager(myPlansEECDetailScreenFragment, (n) this.facilityUIManagerProvider.get());
        injectMyPlansRepository(myPlansEECDetailScreenFragment, (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
