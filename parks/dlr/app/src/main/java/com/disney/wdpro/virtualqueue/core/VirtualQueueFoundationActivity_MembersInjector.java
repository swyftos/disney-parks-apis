package com.disney.wdpro.virtualqueue.core;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueFoundationActivity_MembersInjector implements b<VirtualQueueFoundationActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<DisneyLocationRegionsMonitor> locationRegionsMonitorProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueFoundationActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<VirtualQueueThemer> jVar13, j<DisneyLocationRegionsMonitor> jVar14) {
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
        this.vqThemerProvider = jVar13;
        this.locationRegionsMonitorProvider = jVar14;
    }

    public static b<VirtualQueueFoundationActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<VirtualQueueThemer> jVar13, j<DisneyLocationRegionsMonitor> jVar14) {
        return new VirtualQueueFoundationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectLocationRegionsMonitor(VirtualQueueFoundationActivity virtualQueueFoundationActivity, DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        virtualQueueFoundationActivity.locationRegionsMonitor = disneyLocationRegionsMonitor;
    }

    public static void injectVqThemer(VirtualQueueFoundationActivity virtualQueueFoundationActivity, VirtualQueueThemer virtualQueueThemer) {
        virtualQueueFoundationActivity.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(VirtualQueueFoundationActivity virtualQueueFoundationActivity) {
        e.e(virtualQueueFoundationActivity, (StickyEventBus) this.busProvider.get());
        e.d(virtualQueueFoundationActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(virtualQueueFoundationActivity, (c.b) this.navigationListenerProvider.get());
        e.b(virtualQueueFoundationActivity, (k) this.analyticsHelperProvider.get());
        e.f(virtualQueueFoundationActivity, (o) this.crashHelperProvider.get());
        e.a(virtualQueueFoundationActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(virtualQueueFoundationActivity, (f) this.androidInjectorProvider.get());
        e.h(virtualQueueFoundationActivity, (Optional) this.screenReporterProvider.get());
        e.i(virtualQueueFoundationActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(virtualQueueFoundationActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(virtualQueueFoundationActivity, (x) this.timeProvider.get());
        g.a(virtualQueueFoundationActivity, (i0) this.navigationBarStrategyProvider.get());
        injectVqThemer(virtualQueueFoundationActivity, (VirtualQueueThemer) this.vqThemerProvider.get());
        injectLocationRegionsMonitor(virtualQueueFoundationActivity, (DisneyLocationRegionsMonitor) this.locationRegionsMonitorProvider.get());
    }
}
