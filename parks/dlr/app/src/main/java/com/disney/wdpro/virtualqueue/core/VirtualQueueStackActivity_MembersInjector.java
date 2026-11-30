package com.disney.wdpro.virtualqueue.core;

import android.content.SharedPreferences;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueStackActivity_MembersInjector implements b<VirtualQueueStackActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<CreatePartyFragmentRouter> createPartyRouterProvider;
    private final j<DisneyLocationRegionsMonitor> locationRegionsMonitorProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;
    private final j<VirtualQueueRegions> vqRegionsProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueStackActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<SharedPreferences> jVar13, j<VirtualQueueThemer> jVar14, j<VirtualQueueRegions> jVar15, j<DisneyLocationRegionsMonitor> jVar16, j<CreatePartyFragmentRouter> jVar17) {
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
        this.sharedPreferencesProvider = jVar13;
        this.vqThemerProvider = jVar14;
        this.vqRegionsProvider = jVar15;
        this.locationRegionsMonitorProvider = jVar16;
        this.createPartyRouterProvider = jVar17;
    }

    public static b<VirtualQueueStackActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<SharedPreferences> jVar13, j<VirtualQueueThemer> jVar14, j<VirtualQueueRegions> jVar15, j<DisneyLocationRegionsMonitor> jVar16, j<CreatePartyFragmentRouter> jVar17) {
        return new VirtualQueueStackActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectCreatePartyRouter(VirtualQueueStackActivity virtualQueueStackActivity, CreatePartyFragmentRouter createPartyFragmentRouter) {
        virtualQueueStackActivity.createPartyRouter = createPartyFragmentRouter;
    }

    public static void injectLocationRegionsMonitor(VirtualQueueStackActivity virtualQueueStackActivity, DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        virtualQueueStackActivity.locationRegionsMonitor = disneyLocationRegionsMonitor;
    }

    public static void injectSharedPreferences(VirtualQueueStackActivity virtualQueueStackActivity, SharedPreferences sharedPreferences) {
        virtualQueueStackActivity.sharedPreferences = sharedPreferences;
    }

    public static void injectVqRegions(VirtualQueueStackActivity virtualQueueStackActivity, VirtualQueueRegions virtualQueueRegions) {
        virtualQueueStackActivity.vqRegions = virtualQueueRegions;
    }

    public static void injectVqThemer(VirtualQueueStackActivity virtualQueueStackActivity, VirtualQueueThemer virtualQueueThemer) {
        virtualQueueStackActivity.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(VirtualQueueStackActivity virtualQueueStackActivity) {
        e.e(virtualQueueStackActivity, (StickyEventBus) this.busProvider.get());
        e.d(virtualQueueStackActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(virtualQueueStackActivity, (c.b) this.navigationListenerProvider.get());
        e.b(virtualQueueStackActivity, (k) this.analyticsHelperProvider.get());
        e.f(virtualQueueStackActivity, (o) this.crashHelperProvider.get());
        e.a(virtualQueueStackActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(virtualQueueStackActivity, (f) this.androidInjectorProvider.get());
        e.h(virtualQueueStackActivity, (Optional) this.screenReporterProvider.get());
        e.i(virtualQueueStackActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(virtualQueueStackActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(virtualQueueStackActivity, (x) this.timeProvider.get());
        g.a(virtualQueueStackActivity, (i0) this.navigationBarStrategyProvider.get());
        injectSharedPreferences(virtualQueueStackActivity, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectVqThemer(virtualQueueStackActivity, (VirtualQueueThemer) this.vqThemerProvider.get());
        injectVqRegions(virtualQueueStackActivity, (VirtualQueueRegions) this.vqRegionsProvider.get());
        injectLocationRegionsMonitor(virtualQueueStackActivity, (DisneyLocationRegionsMonitor) this.locationRegionsMonitorProvider.get());
        injectCreatePartyRouter(virtualQueueStackActivity, (CreatePartyFragmentRouter) this.createPartyRouterProvider.get());
    }
}
