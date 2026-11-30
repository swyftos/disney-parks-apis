package com.disney.wdpro.ticketsandpasses.flutter.ui;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.activities.BaseFlutterFragmentActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketsAndPassesFlutterActivity_MembersInjector implements im0.b<TicketsAndPassesFlutterActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider;
    private final j<FlutterParkEngineManager> flutterEngineManagerProvider2;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private TicketsAndPassesFlutterActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13, j<FlutterParkEngineManager> jVar14) {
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
        this.flutterEngineManagerProvider = jVar13;
        this.flutterEngineManagerProvider2 = jVar14;
    }

    public static im0.b<TicketsAndPassesFlutterActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FlutterParkEngineManager> jVar13, j<FlutterParkEngineManager> jVar14) {
        return new TicketsAndPassesFlutterActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectFlutterEngineManager(TicketsAndPassesFlutterActivity ticketsAndPassesFlutterActivity, FlutterParkEngineManager flutterParkEngineManager) {
        ticketsAndPassesFlutterActivity.flutterEngineManager = flutterParkEngineManager;
    }

    public void injectMembers(TicketsAndPassesFlutterActivity ticketsAndPassesFlutterActivity) {
        e.e(ticketsAndPassesFlutterActivity, (StickyEventBus) this.busProvider.get());
        e.d(ticketsAndPassesFlutterActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(ticketsAndPassesFlutterActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(ticketsAndPassesFlutterActivity, (k) this.analyticsHelperProvider.get());
        e.f(ticketsAndPassesFlutterActivity, (o) this.crashHelperProvider.get());
        e.a(ticketsAndPassesFlutterActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(ticketsAndPassesFlutterActivity, (f) this.androidInjectorProvider.get());
        e.h(ticketsAndPassesFlutterActivity, (Optional) this.screenReporterProvider.get());
        e.i(ticketsAndPassesFlutterActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(ticketsAndPassesFlutterActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(ticketsAndPassesFlutterActivity, (x) this.timeProvider.get());
        g.a(ticketsAndPassesFlutterActivity, (i0) this.navigationBarStrategyProvider.get());
        BaseFlutterFragmentActivity_MembersInjector.injectFlutterEngineManager(ticketsAndPassesFlutterActivity, (FlutterParkEngineManager) this.flutterEngineManagerProvider.get());
        injectFlutterEngineManager(ticketsAndPassesFlutterActivity, (FlutterParkEngineManager) this.flutterEngineManagerProvider2.get());
    }
}
