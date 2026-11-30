package com.disney.wdpro.ticketsandpasses.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TicketsAndPassesReassignActivity_MembersInjector implements sk0.b<TicketsAndPassesReassignActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<KLinkManager> linkManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private TicketsAndPassesReassignActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<KLinkManager> jVar13, j<CouchbaseResourceManager> jVar14) {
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
        this.linkManagerProvider = jVar13;
        this.couchbaseResourceManagerProvider = jVar14;
    }

    public static sk0.b<TicketsAndPassesReassignActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<KLinkManager> jVar13, j<CouchbaseResourceManager> jVar14) {
        return new TicketsAndPassesReassignActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectCouchbaseResourceManager(TicketsAndPassesReassignActivity ticketsAndPassesReassignActivity, CouchbaseResourceManager couchbaseResourceManager) {
        ticketsAndPassesReassignActivity.couchbaseResourceManager = couchbaseResourceManager;
    }

    public static void injectLinkManager(TicketsAndPassesReassignActivity ticketsAndPassesReassignActivity, KLinkManager kLinkManager) {
        ticketsAndPassesReassignActivity.linkManager = kLinkManager;
    }

    public void injectMembers(TicketsAndPassesReassignActivity ticketsAndPassesReassignActivity) {
        e.e(ticketsAndPassesReassignActivity, (StickyEventBus) this.busProvider.get());
        e.d(ticketsAndPassesReassignActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(ticketsAndPassesReassignActivity, (c.b) this.navigationListenerProvider.get());
        e.b(ticketsAndPassesReassignActivity, (k) this.analyticsHelperProvider.get());
        e.f(ticketsAndPassesReassignActivity, (o) this.crashHelperProvider.get());
        e.a(ticketsAndPassesReassignActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(ticketsAndPassesReassignActivity, (f) this.androidInjectorProvider.get());
        e.h(ticketsAndPassesReassignActivity, (Optional) this.screenReporterProvider.get());
        e.i(ticketsAndPassesReassignActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(ticketsAndPassesReassignActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(ticketsAndPassesReassignActivity, (x) this.timeProvider.get());
        g.a(ticketsAndPassesReassignActivity, (i0) this.navigationBarStrategyProvider.get());
        injectLinkManager(ticketsAndPassesReassignActivity, (KLinkManager) this.linkManagerProvider.get());
        injectCouchbaseResourceManager(ticketsAndPassesReassignActivity, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
