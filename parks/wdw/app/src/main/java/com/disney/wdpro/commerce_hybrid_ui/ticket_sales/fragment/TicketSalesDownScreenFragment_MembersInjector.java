package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class TicketSalesDownScreenFragment_MembersInjector implements im0.b<TicketSalesDownScreenFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<CommerceHybridConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private TicketSalesDownScreenFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<CommerceHybridConfiguration> jVar9, j<GlobalResourceManager> jVar10, j<com.disney.wdpro.commons.j> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.configurationProvider = jVar9;
        this.globalResourceManagerProvider = jVar10;
        this.commonsEnvironmentProvider = jVar11;
    }

    public static im0.b<TicketSalesDownScreenFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<CommerceHybridConfiguration> jVar9, j<GlobalResourceManager> jVar10, j<com.disney.wdpro.commons.j> jVar11) {
        return new TicketSalesDownScreenFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectCommonsEnvironment(TicketSalesDownScreenFragment ticketSalesDownScreenFragment, com.disney.wdpro.commons.j jVar) {
        ticketSalesDownScreenFragment.commonsEnvironment = jVar;
    }

    public static void injectConfiguration(TicketSalesDownScreenFragment ticketSalesDownScreenFragment, CommerceHybridConfiguration commerceHybridConfiguration) {
        ticketSalesDownScreenFragment.configuration = commerceHybridConfiguration;
    }

    public static void injectGlobalResourceManager(TicketSalesDownScreenFragment ticketSalesDownScreenFragment, GlobalResourceManager globalResourceManager) {
        ticketSalesDownScreenFragment.globalResourceManager = globalResourceManager;
    }

    public void injectMembers(TicketSalesDownScreenFragment ticketSalesDownScreenFragment) {
        com.disney.wdpro.commons.g.d(ticketSalesDownScreenFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(ticketSalesDownScreenFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(ticketSalesDownScreenFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(ticketSalesDownScreenFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(ticketSalesDownScreenFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(ticketSalesDownScreenFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(ticketSalesDownScreenFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(ticketSalesDownScreenFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectConfiguration(ticketSalesDownScreenFragment, (CommerceHybridConfiguration) this.configurationProvider.get());
        injectGlobalResourceManager(ticketSalesDownScreenFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        injectCommonsEnvironment(ticketSalesDownScreenFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
