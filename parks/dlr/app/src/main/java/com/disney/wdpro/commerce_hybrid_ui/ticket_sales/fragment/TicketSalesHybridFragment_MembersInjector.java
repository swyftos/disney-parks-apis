package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class TicketSalesHybridFragment_MembersInjector implements sk0.b<TicketSalesHybridFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<CommerceHybridConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private TicketSalesHybridFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridEnvironment> jVar11, j<CommerceHybridConfiguration> jVar12, j<ProfileManager> jVar13, j<UniversalCheckoutDataManager> jVar14, j<CommerceHybridSecretConfig> jVar15, j<GlobalResourceManager> jVar16) {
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
        this.environmentProvider = jVar11;
        this.configurationProvider = jVar12;
        this.profileManagerProvider = jVar13;
        this.universalCheckoutDataManagerProvider = jVar14;
        this.commerceHybridSecretConfigProvider = jVar15;
        this.globalResourceManagerProvider = jVar16;
    }

    public static sk0.b<TicketSalesHybridFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridEnvironment> jVar11, j<CommerceHybridConfiguration> jVar12, j<ProfileManager> jVar13, j<UniversalCheckoutDataManager> jVar14, j<CommerceHybridSecretConfig> jVar15, j<GlobalResourceManager> jVar16) {
        return new TicketSalesHybridFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAppVersionUtils(TicketSalesHybridFragment ticketSalesHybridFragment, com.disney.wdpro.commons.utils.a aVar) {
        ticketSalesHybridFragment.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridSecretConfig(TicketSalesHybridFragment ticketSalesHybridFragment, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        ticketSalesHybridFragment.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectConfiguration(TicketSalesHybridFragment ticketSalesHybridFragment, CommerceHybridConfiguration commerceHybridConfiguration) {
        ticketSalesHybridFragment.configuration = commerceHybridConfiguration;
    }

    public static void injectEnvironment(TicketSalesHybridFragment ticketSalesHybridFragment, CommerceHybridEnvironment commerceHybridEnvironment) {
        ticketSalesHybridFragment.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(TicketSalesHybridFragment ticketSalesHybridFragment, GlobalResourceManager globalResourceManager) {
        ticketSalesHybridFragment.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileManager(TicketSalesHybridFragment ticketSalesHybridFragment, ProfileManager profileManager) {
        ticketSalesHybridFragment.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(TicketSalesHybridFragment ticketSalesHybridFragment, RemoteConfiguration remoteConfiguration) {
        ticketSalesHybridFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(TicketSalesHybridFragment ticketSalesHybridFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        ticketSalesHybridFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(TicketSalesHybridFragment ticketSalesHybridFragment) {
        com.disney.wdpro.commons.g.d(ticketSalesHybridFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(ticketSalesHybridFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(ticketSalesHybridFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(ticketSalesHybridFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(ticketSalesHybridFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(ticketSalesHybridFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(ticketSalesHybridFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(ticketSalesHybridFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectRemoteConfiguration(ticketSalesHybridFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(ticketSalesHybridFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectEnvironment(ticketSalesHybridFragment, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectConfiguration(ticketSalesHybridFragment, (CommerceHybridConfiguration) this.configurationProvider.get());
        injectProfileManager(ticketSalesHybridFragment, (ProfileManager) this.profileManagerProvider.get());
        injectUniversalCheckoutDataManager(ticketSalesHybridFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridSecretConfig(ticketSalesHybridFragment, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(ticketSalesHybridFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
