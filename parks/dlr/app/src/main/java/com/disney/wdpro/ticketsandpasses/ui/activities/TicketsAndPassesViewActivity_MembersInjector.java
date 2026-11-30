package com.disney.wdpro.ticketsandpasses.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TicketsAndPassesViewActivity_MembersInjector implements sk0.b<TicketsAndPassesViewActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridEnvironment> commerceHybridEnvironmentProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<KLinkManager> linkManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<OfflineContentManager> offlineContentManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final j<x> timeProvider;

    private TicketsAndPassesViewActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<TicketsAndPassesConfiguration> jVar13, j<TicketsAndPassesEnvironment> jVar14, j<CommerceHybridEnvironment> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<KLinkManager> jVar18, j<CouchbaseResourceManager> jVar19, j<OfflineContentManager> jVar20) {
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
        this.ticketsAndPassesConfigurationProvider = jVar13;
        this.environmentProvider = jVar14;
        this.commerceHybridEnvironmentProvider = jVar15;
        this.remoteConfigurationProvider = jVar16;
        this.appVersionUtilsProvider = jVar17;
        this.linkManagerProvider = jVar18;
        this.couchbaseResourceManagerProvider = jVar19;
        this.offlineContentManagerProvider = jVar20;
    }

    public static sk0.b<TicketsAndPassesViewActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<TicketsAndPassesConfiguration> jVar13, j<TicketsAndPassesEnvironment> jVar14, j<CommerceHybridEnvironment> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<KLinkManager> jVar18, j<CouchbaseResourceManager> jVar19, j<OfflineContentManager> jVar20) {
        return new TicketsAndPassesViewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectAppVersionUtils(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, com.disney.wdpro.commons.utils.a aVar) {
        ticketsAndPassesViewActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridEnvironment(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        ticketsAndPassesViewActivity.commerceHybridEnvironment = commerceHybridEnvironment;
    }

    public static void injectCouchbaseResourceManager(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, CouchbaseResourceManager couchbaseResourceManager) {
        ticketsAndPassesViewActivity.couchbaseResourceManager = couchbaseResourceManager;
    }

    public static void injectEnvironment(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, TicketsAndPassesEnvironment ticketsAndPassesEnvironment) {
        ticketsAndPassesViewActivity.environment = ticketsAndPassesEnvironment;
    }

    public static void injectLinkManager(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, KLinkManager kLinkManager) {
        ticketsAndPassesViewActivity.linkManager = kLinkManager;
    }

    public static void injectOfflineContentManager(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, OfflineContentManager offlineContentManager) {
        ticketsAndPassesViewActivity.offlineContentManager = offlineContentManager;
    }

    public static void injectRemoteConfiguration(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, RemoteConfiguration remoteConfiguration) {
        ticketsAndPassesViewActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTicketsAndPassesConfiguration(TicketsAndPassesViewActivity ticketsAndPassesViewActivity, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        ticketsAndPassesViewActivity.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
    }

    public void injectMembers(TicketsAndPassesViewActivity ticketsAndPassesViewActivity) {
        e.e(ticketsAndPassesViewActivity, (StickyEventBus) this.busProvider.get());
        e.d(ticketsAndPassesViewActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(ticketsAndPassesViewActivity, (c.b) this.navigationListenerProvider.get());
        e.b(ticketsAndPassesViewActivity, (k) this.analyticsHelperProvider.get());
        e.f(ticketsAndPassesViewActivity, (o) this.crashHelperProvider.get());
        e.a(ticketsAndPassesViewActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(ticketsAndPassesViewActivity, (f) this.androidInjectorProvider.get());
        e.h(ticketsAndPassesViewActivity, (Optional) this.screenReporterProvider.get());
        e.i(ticketsAndPassesViewActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(ticketsAndPassesViewActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(ticketsAndPassesViewActivity, (x) this.timeProvider.get());
        g.a(ticketsAndPassesViewActivity, (i0) this.navigationBarStrategyProvider.get());
        injectTicketsAndPassesConfiguration(ticketsAndPassesViewActivity, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
        injectEnvironment(ticketsAndPassesViewActivity, (TicketsAndPassesEnvironment) this.environmentProvider.get());
        injectCommerceHybridEnvironment(ticketsAndPassesViewActivity, (CommerceHybridEnvironment) this.commerceHybridEnvironmentProvider.get());
        injectRemoteConfiguration(ticketsAndPassesViewActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(ticketsAndPassesViewActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectLinkManager(ticketsAndPassesViewActivity, (KLinkManager) this.linkManagerProvider.get());
        injectCouchbaseResourceManager(ticketsAndPassesViewActivity, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
        injectOfflineContentManager(ticketsAndPassesViewActivity, (OfflineContentManager) this.offlineContentManagerProvider.get());
    }
}
