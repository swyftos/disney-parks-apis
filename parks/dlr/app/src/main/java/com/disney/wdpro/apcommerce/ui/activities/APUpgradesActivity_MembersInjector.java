package com.disney.wdpro.apcommerce.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity_MembersInjector;
import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity_MembersInjector;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APUpgradesActivity_MembersInjector implements sk0.b<APUpgradesActivity> {
    private final j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider2;
    private final j<APUpgradesDataManager> apUpgradesDataManagerProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider2;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<CommerceGlobalRepository> commerceGlobalRepositoryProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager> globalResourceManagerProvider2;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PassesResourceManager> passesResourceManagerProvider;
    private final j<PaymentsEnvironment> paymentsEnvironmentProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider2;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<h> ticketSalesAvailabilityProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private APUpgradesActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22, j<APCommerceConfiguration> jVar23, j<CommerceHybridEnvironment> jVar24, j<CheckoutResourceManager> jVar25, j<RemoteConfiguration> jVar26, j<com.disney.wdpro.commons.utils.a> jVar27, j<h> jVar28, j<CommerceGlobalRepository> jVar29, j<com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager> jVar30, j<PassesResourceManager> jVar31, j<APCommerceConfiguration> jVar32, j<PaymentsEnvironment> jVar33, j<APUpgradesDataManager> jVar34) {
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
        this.parkAppConfigurationProvider = jVar13;
        this.remoteConfigurationProvider = jVar14;
        this.appVersionUtilsProvider = jVar15;
        this.commerceHybridConfigurationProvider = jVar16;
        this.globalResourceManagerProvider = jVar17;
        this.unifiedCheckoutSecretConfigProvider = jVar18;
        this.universalCheckoutDataManagerProvider = jVar19;
        this.profileConfigurationProvider = jVar20;
        this.abTestingHelperProvider = jVar21;
        this.profileManagerProvider = jVar22;
        this.apCommerceConfigurationProvider = jVar23;
        this.environmentProvider = jVar24;
        this.checkoutResourceManagerProvider = jVar25;
        this.remoteConfigurationProvider2 = jVar26;
        this.appVersionUtilsProvider2 = jVar27;
        this.ticketSalesAvailabilityProvider = jVar28;
        this.commerceGlobalRepositoryProvider = jVar29;
        this.globalResourceManagerProvider2 = jVar30;
        this.passesResourceManagerProvider = jVar31;
        this.apCommerceConfigurationProvider2 = jVar32;
        this.paymentsEnvironmentProvider = jVar33;
        this.apUpgradesDataManagerProvider = jVar34;
    }

    public static sk0.b<APUpgradesActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22, j<APCommerceConfiguration> jVar23, j<CommerceHybridEnvironment> jVar24, j<CheckoutResourceManager> jVar25, j<RemoteConfiguration> jVar26, j<com.disney.wdpro.commons.utils.a> jVar27, j<h> jVar28, j<CommerceGlobalRepository> jVar29, j<com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager> jVar30, j<PassesResourceManager> jVar31, j<APCommerceConfiguration> jVar32, j<PaymentsEnvironment> jVar33, j<APUpgradesDataManager> jVar34) {
        return new APUpgradesActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29, jVar30, jVar31, jVar32, jVar33, jVar34);
    }

    public static void injectApCommerceConfiguration(APUpgradesActivity aPUpgradesActivity, APCommerceConfiguration aPCommerceConfiguration) {
        aPUpgradesActivity.apCommerceConfiguration = aPCommerceConfiguration;
    }

    public static void injectApUpgradesDataManager(APUpgradesActivity aPUpgradesActivity, APUpgradesDataManager aPUpgradesDataManager) {
        aPUpgradesActivity.apUpgradesDataManager = aPUpgradesDataManager;
    }

    public static void injectPaymentsEnvironment(APUpgradesActivity aPUpgradesActivity, PaymentsEnvironment paymentsEnvironment) {
        aPUpgradesActivity.paymentsEnvironment = paymentsEnvironment;
    }

    public void injectMembers(APUpgradesActivity aPUpgradesActivity) {
        e.e(aPUpgradesActivity, (StickyEventBus) this.busProvider.get());
        e.d(aPUpgradesActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(aPUpgradesActivity, (c.b) this.navigationListenerProvider.get());
        e.b(aPUpgradesActivity, (k) this.analyticsHelperProvider.get());
        e.f(aPUpgradesActivity, (o) this.crashHelperProvider.get());
        e.a(aPUpgradesActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(aPUpgradesActivity, (f) this.androidInjectorProvider.get());
        e.h(aPUpgradesActivity, (Optional) this.screenReporterProvider.get());
        e.i(aPUpgradesActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(aPUpgradesActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(aPUpgradesActivity, (x) this.timeProvider.get());
        g.a(aPUpgradesActivity, (i0) this.navigationBarStrategyProvider.get());
        SalesActivity_MembersInjector.injectParkAppConfiguration(aPUpgradesActivity, (n) this.parkAppConfigurationProvider.get());
        SalesActivity_MembersInjector.injectRemoteConfiguration(aPUpgradesActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAppVersionUtils(aPUpgradesActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SalesActivity_MembersInjector.injectCommerceHybridConfiguration(aPUpgradesActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        SalesActivity_MembersInjector.injectGlobalResourceManager(aPUpgradesActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        SalesActivity_MembersInjector.injectUnifiedCheckoutSecretConfig(aPUpgradesActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        SalesActivity_MembersInjector.injectUniversalCheckoutDataManager(aPUpgradesActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        SalesActivity_MembersInjector.injectProfileConfiguration(aPUpgradesActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAbTestingHelper(aPUpgradesActivity, (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get());
        SalesActivity_MembersInjector.injectProfileManager(aPUpgradesActivity, (ProfileManager) this.profileManagerProvider.get());
        APCommerceBaseActivity_MembersInjector.injectApCommerceConfiguration(aPUpgradesActivity, (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
        APCommerceBaseActivity_MembersInjector.injectEnvironment(aPUpgradesActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        APCommerceBaseActivity_MembersInjector.injectCheckoutResourceManager(aPUpgradesActivity, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        APCommerceBaseActivity_MembersInjector.injectRemoteConfiguration(aPUpgradesActivity, (RemoteConfiguration) this.remoteConfigurationProvider2.get());
        APCommerceBaseActivity_MembersInjector.injectAppVersionUtils(aPUpgradesActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider2.get());
        APCommerceBaseActivity_MembersInjector.injectTicketSalesAvailability(aPUpgradesActivity, (h) this.ticketSalesAvailabilityProvider.get());
        APCommerceBaseActivity_MembersInjector.injectCommerceGlobalRepository(aPUpgradesActivity, (CommerceGlobalRepository) this.commerceGlobalRepositoryProvider.get());
        APCommerceBaseActivity_MembersInjector.injectGlobalResourceManager(aPUpgradesActivity, (com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager) this.globalResourceManagerProvider2.get());
        APCommerceBaseActivity_MembersInjector.injectPassesResourceManager(aPUpgradesActivity, (PassesResourceManager) this.passesResourceManagerProvider.get());
        injectApCommerceConfiguration(aPUpgradesActivity, (APCommerceConfiguration) this.apCommerceConfigurationProvider2.get());
        injectPaymentsEnvironment(aPUpgradesActivity, (PaymentsEnvironment) this.paymentsEnvironmentProvider.get());
        injectApUpgradesDataManager(aPUpgradesActivity, (APUpgradesDataManager) this.apUpgradesDataManagerProvider.get());
    }
}
