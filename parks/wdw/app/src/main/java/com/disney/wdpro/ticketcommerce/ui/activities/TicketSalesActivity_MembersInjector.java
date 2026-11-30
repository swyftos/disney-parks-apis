package com.disney.wdpro.ticketcommerce.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketSalesActivity_MembersInjector implements b<TicketSalesActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceCheckoutEnvironment> commerceCheckoutEnvironmentProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<PaymentsEnvironment> paymentsEnvironmentProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private TicketSalesActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<TicketCommerceConfiguration> jVar13, j<TicketCommerceResourceProvider> jVar14, j<PaymentsEnvironment> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<CommerceHybridConfiguration> jVar19, j<GlobalResourceManager> jVar20, j<UniversalCheckoutDataManager> jVar21, j<CommerceCheckoutEnvironment> jVar22) {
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
        this.ticketCommerceConfigurationProvider = jVar13;
        this.ticketCommerceResourceProvider = jVar14;
        this.paymentsEnvironmentProvider = jVar15;
        this.remoteConfigurationProvider = jVar16;
        this.appVersionUtilsProvider = jVar17;
        this.unifiedCheckoutSecretConfigProvider = jVar18;
        this.commerceHybridConfigurationProvider = jVar19;
        this.globalResourceManagerProvider = jVar20;
        this.universalCheckoutDataManagerProvider = jVar21;
        this.commerceCheckoutEnvironmentProvider = jVar22;
    }

    public static b<TicketSalesActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<TicketCommerceConfiguration> jVar13, j<TicketCommerceResourceProvider> jVar14, j<PaymentsEnvironment> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<CommerceHybridConfiguration> jVar19, j<GlobalResourceManager> jVar20, j<UniversalCheckoutDataManager> jVar21, j<CommerceCheckoutEnvironment> jVar22) {
        return new TicketSalesActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static void injectAppVersionUtils(TicketSalesActivity ticketSalesActivity, com.disney.wdpro.commons.utils.a aVar) {
        ticketSalesActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceCheckoutEnvironment(TicketSalesActivity ticketSalesActivity, CommerceCheckoutEnvironment commerceCheckoutEnvironment) {
        ticketSalesActivity.commerceCheckoutEnvironment = commerceCheckoutEnvironment;
    }

    public static void injectCommerceHybridConfiguration(TicketSalesActivity ticketSalesActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        ticketSalesActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectGlobalResourceManager(TicketSalesActivity ticketSalesActivity, GlobalResourceManager globalResourceManager) {
        ticketSalesActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectPaymentsEnvironment(TicketSalesActivity ticketSalesActivity, PaymentsEnvironment paymentsEnvironment) {
        ticketSalesActivity.paymentsEnvironment = paymentsEnvironment;
    }

    public static void injectRemoteConfiguration(TicketSalesActivity ticketSalesActivity, RemoteConfiguration remoteConfiguration) {
        ticketSalesActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTicketCommerceConfiguration(TicketSalesActivity ticketSalesActivity, TicketCommerceConfiguration ticketCommerceConfiguration) {
        ticketSalesActivity.ticketCommerceConfiguration = ticketCommerceConfiguration;
    }

    public static void injectTicketCommerceResourceProvider(TicketSalesActivity ticketSalesActivity, TicketCommerceResourceProvider ticketCommerceResourceProvider) {
        ticketSalesActivity.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
    }

    public static void injectUnifiedCheckoutSecretConfig(TicketSalesActivity ticketSalesActivity, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig) {
        ticketSalesActivity.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
    }

    public static void injectUniversalCheckoutDataManager(TicketSalesActivity ticketSalesActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        ticketSalesActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(TicketSalesActivity ticketSalesActivity) {
        e.e(ticketSalesActivity, (StickyEventBus) this.busProvider.get());
        e.d(ticketSalesActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(ticketSalesActivity, (c.b) this.navigationListenerProvider.get());
        e.b(ticketSalesActivity, (k) this.analyticsHelperProvider.get());
        e.f(ticketSalesActivity, (o) this.crashHelperProvider.get());
        e.a(ticketSalesActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(ticketSalesActivity, (f) this.androidInjectorProvider.get());
        e.h(ticketSalesActivity, (Optional) this.screenReporterProvider.get());
        e.i(ticketSalesActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(ticketSalesActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(ticketSalesActivity, (x) this.timeProvider.get());
        g.a(ticketSalesActivity, (i0) this.navigationBarStrategyProvider.get());
        injectTicketCommerceConfiguration(ticketSalesActivity, (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
        injectTicketCommerceResourceProvider(ticketSalesActivity, (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get());
        injectPaymentsEnvironment(ticketSalesActivity, (PaymentsEnvironment) this.paymentsEnvironmentProvider.get());
        injectRemoteConfiguration(ticketSalesActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(ticketSalesActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectUnifiedCheckoutSecretConfig(ticketSalesActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        injectCommerceHybridConfiguration(ticketSalesActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectGlobalResourceManager(ticketSalesActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        injectUniversalCheckoutDataManager(ticketSalesActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceCheckoutEnvironment(ticketSalesActivity, (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get());
    }
}
