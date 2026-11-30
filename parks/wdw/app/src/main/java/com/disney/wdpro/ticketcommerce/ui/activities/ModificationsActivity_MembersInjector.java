package com.disney.wdpro.ticketcommerce.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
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
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class ModificationsActivity_MembersInjector implements b<ModificationsActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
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
    private final j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private ModificationsActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<TicketCommerceResourceProvider> jVar13, j<TicketCommerceConfiguration> jVar14, j<PaymentsEnvironment> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<CouchbaseResourceManager> jVar18, j<TicketModsUpgradesDataManager> jVar19, j<TicketModsUpgradesStringFormatterHelper> jVar20, j<UnifiedCheckoutSecretConfig> jVar21, j<UniversalCheckoutDataManager> jVar22, j<CommerceHybridConfiguration> jVar23, j<GlobalResourceManager> jVar24) {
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
        this.ticketCommerceResourceProvider = jVar13;
        this.ticketCommerceConfigurationProvider = jVar14;
        this.paymentsEnvironmentProvider = jVar15;
        this.remoteConfigurationProvider = jVar16;
        this.appVersionUtilsProvider = jVar17;
        this.couchbaseResourceManagerProvider = jVar18;
        this.ticketModsUpgradesDataManagerProvider = jVar19;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar20;
        this.unifiedCheckoutSecretConfigProvider = jVar21;
        this.universalCheckoutDataManagerProvider = jVar22;
        this.commerceHybridConfigurationProvider = jVar23;
        this.globalResourceManagerProvider = jVar24;
    }

    public static b<ModificationsActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<TicketCommerceResourceProvider> jVar13, j<TicketCommerceConfiguration> jVar14, j<PaymentsEnvironment> jVar15, j<RemoteConfiguration> jVar16, j<com.disney.wdpro.commons.utils.a> jVar17, j<CouchbaseResourceManager> jVar18, j<TicketModsUpgradesDataManager> jVar19, j<TicketModsUpgradesStringFormatterHelper> jVar20, j<UnifiedCheckoutSecretConfig> jVar21, j<UniversalCheckoutDataManager> jVar22, j<CommerceHybridConfiguration> jVar23, j<GlobalResourceManager> jVar24) {
        return new ModificationsActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static void injectAppVersionUtils(ModificationsActivity modificationsActivity, com.disney.wdpro.commons.utils.a aVar) {
        modificationsActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(ModificationsActivity modificationsActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        modificationsActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCouchbaseResourceManager(ModificationsActivity modificationsActivity, CouchbaseResourceManager couchbaseResourceManager) {
        modificationsActivity.couchbaseResourceManager = couchbaseResourceManager;
    }

    public static void injectGlobalResourceManager(ModificationsActivity modificationsActivity, GlobalResourceManager globalResourceManager) {
        modificationsActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectPaymentsEnvironment(ModificationsActivity modificationsActivity, PaymentsEnvironment paymentsEnvironment) {
        modificationsActivity.paymentsEnvironment = paymentsEnvironment;
    }

    public static void injectRemoteConfiguration(ModificationsActivity modificationsActivity, RemoteConfiguration remoteConfiguration) {
        modificationsActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTicketCommerceConfiguration(ModificationsActivity modificationsActivity, TicketCommerceConfiguration ticketCommerceConfiguration) {
        modificationsActivity.ticketCommerceConfiguration = ticketCommerceConfiguration;
    }

    public static void injectTicketCommerceResourceProvider(ModificationsActivity modificationsActivity, TicketCommerceResourceProvider ticketCommerceResourceProvider) {
        modificationsActivity.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
    }

    public static void injectTicketModsUpgradesDataManager(ModificationsActivity modificationsActivity, TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        modificationsActivity.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
    }

    public static void injectTicketModsUpgradesStringFormatterHelper(ModificationsActivity modificationsActivity, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper) {
        modificationsActivity.ticketModsUpgradesStringFormatterHelper = ticketModsUpgradesStringFormatterHelper;
    }

    public static void injectUnifiedCheckoutSecretConfig(ModificationsActivity modificationsActivity, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig) {
        modificationsActivity.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
    }

    public static void injectUniversalCheckoutDataManager(ModificationsActivity modificationsActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        modificationsActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(ModificationsActivity modificationsActivity) {
        e.e(modificationsActivity, (StickyEventBus) this.busProvider.get());
        e.d(modificationsActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(modificationsActivity, (c.b) this.navigationListenerProvider.get());
        e.b(modificationsActivity, (k) this.analyticsHelperProvider.get());
        e.f(modificationsActivity, (o) this.crashHelperProvider.get());
        e.a(modificationsActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(modificationsActivity, (f) this.androidInjectorProvider.get());
        e.h(modificationsActivity, (Optional) this.screenReporterProvider.get());
        e.i(modificationsActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(modificationsActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(modificationsActivity, (x) this.timeProvider.get());
        g.a(modificationsActivity, (i0) this.navigationBarStrategyProvider.get());
        injectTicketCommerceResourceProvider(modificationsActivity, (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get());
        injectTicketCommerceConfiguration(modificationsActivity, (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
        injectPaymentsEnvironment(modificationsActivity, (PaymentsEnvironment) this.paymentsEnvironmentProvider.get());
        injectRemoteConfiguration(modificationsActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(modificationsActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCouchbaseResourceManager(modificationsActivity, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
        injectTicketModsUpgradesDataManager(modificationsActivity, (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get());
        injectTicketModsUpgradesStringFormatterHelper(modificationsActivity, (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get());
        injectUnifiedCheckoutSecretConfig(modificationsActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        injectUniversalCheckoutDataManager(modificationsActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridConfiguration(modificationsActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectGlobalResourceManager(modificationsActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
