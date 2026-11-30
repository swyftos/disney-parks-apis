package com.disney.wdpro.ticketcommerce.ui.fragments;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceBaseFragment_MembersInjector implements im0.b<TicketCommerceBaseFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;

    private TicketCommerceBaseFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<TicketCommerceConfiguration> jVar11, jm0.j<CouchbaseResourceManager> jVar12, jm0.j<GlobalResourceManager> jVar13, jm0.j<com.disney.wdpro.commons.j> jVar14) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.ticketCommerceConfigurationProvider = jVar11;
        this.couchbaseResourceManagerProvider = jVar12;
        this.globalResourceManagerProvider = jVar13;
        this.commonsEnvironmentProvider = jVar14;
    }

    public static im0.b<TicketCommerceBaseFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<TicketCommerceConfiguration> jVar11, jm0.j<CouchbaseResourceManager> jVar12, jm0.j<GlobalResourceManager> jVar13, jm0.j<com.disney.wdpro.commons.j> jVar14) {
        return new TicketCommerceBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectAppVersionUtils(TicketCommerceBaseFragment ticketCommerceBaseFragment, com.disney.wdpro.commons.utils.a aVar) {
        ticketCommerceBaseFragment.appVersionUtils = aVar;
    }

    public static void injectCommonsEnvironment(TicketCommerceBaseFragment ticketCommerceBaseFragment, com.disney.wdpro.commons.j jVar) {
        ticketCommerceBaseFragment.commonsEnvironment = jVar;
    }

    public static void injectCouchbaseResourceManager(TicketCommerceBaseFragment ticketCommerceBaseFragment, CouchbaseResourceManager couchbaseResourceManager) {
        ticketCommerceBaseFragment.couchbaseResourceManager = couchbaseResourceManager;
    }

    public static void injectGlobalResourceManager(TicketCommerceBaseFragment ticketCommerceBaseFragment, GlobalResourceManager globalResourceManager) {
        ticketCommerceBaseFragment.globalResourceManager = globalResourceManager;
    }

    public static void injectRemoteConfiguration(TicketCommerceBaseFragment ticketCommerceBaseFragment, RemoteConfiguration remoteConfiguration) {
        ticketCommerceBaseFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTicketCommerceConfiguration(TicketCommerceBaseFragment ticketCommerceBaseFragment, TicketCommerceConfiguration ticketCommerceConfiguration) {
        ticketCommerceBaseFragment.ticketCommerceConfiguration = ticketCommerceConfiguration;
    }

    public void injectMembers(TicketCommerceBaseFragment ticketCommerceBaseFragment) {
        com.disney.wdpro.commons.g.d(ticketCommerceBaseFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(ticketCommerceBaseFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(ticketCommerceBaseFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(ticketCommerceBaseFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(ticketCommerceBaseFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(ticketCommerceBaseFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(ticketCommerceBaseFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(ticketCommerceBaseFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectRemoteConfiguration(ticketCommerceBaseFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(ticketCommerceBaseFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectTicketCommerceConfiguration(ticketCommerceBaseFragment, (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
        injectCouchbaseResourceManager(ticketCommerceBaseFragment, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
        injectGlobalResourceManager(ticketCommerceBaseFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        injectCommonsEnvironment(ticketCommerceBaseFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
