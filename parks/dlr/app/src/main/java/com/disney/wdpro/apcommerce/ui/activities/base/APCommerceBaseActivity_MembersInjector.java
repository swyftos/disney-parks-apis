package com.disney.wdpro.apcommerce.ui.activities.base;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.a;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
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
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APCommerceBaseActivity_MembersInjector implements b<APCommerceBaseActivity> {
    private final j<a> abTestingHelperProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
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

    private APCommerceBaseActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<a> jVar21, j<ProfileManager> jVar22, j<APCommerceConfiguration> jVar23, j<CommerceHybridEnvironment> jVar24, j<CheckoutResourceManager> jVar25, j<RemoteConfiguration> jVar26, j<com.disney.wdpro.commons.utils.a> jVar27, j<h> jVar28, j<CommerceGlobalRepository> jVar29, j<com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager> jVar30, j<PassesResourceManager> jVar31) {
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
    }

    public static b<APCommerceBaseActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<a> jVar21, j<ProfileManager> jVar22, j<APCommerceConfiguration> jVar23, j<CommerceHybridEnvironment> jVar24, j<CheckoutResourceManager> jVar25, j<RemoteConfiguration> jVar26, j<com.disney.wdpro.commons.utils.a> jVar27, j<h> jVar28, j<CommerceGlobalRepository> jVar29, j<com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager> jVar30, j<PassesResourceManager> jVar31) {
        return new APCommerceBaseActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29, jVar30, jVar31);
    }

    public static void injectApCommerceConfiguration(APCommerceBaseActivity aPCommerceBaseActivity, APCommerceConfiguration aPCommerceConfiguration) {
        aPCommerceBaseActivity.apCommerceConfiguration = aPCommerceConfiguration;
    }

    public static void injectAppVersionUtils(APCommerceBaseActivity aPCommerceBaseActivity, com.disney.wdpro.commons.utils.a aVar) {
        aPCommerceBaseActivity.appVersionUtils = aVar;
    }

    public static void injectCheckoutResourceManager(APCommerceBaseActivity aPCommerceBaseActivity, CheckoutResourceManager checkoutResourceManager) {
        aPCommerceBaseActivity.checkoutResourceManager = checkoutResourceManager;
    }

    public static void injectCommerceGlobalRepository(APCommerceBaseActivity aPCommerceBaseActivity, CommerceGlobalRepository commerceGlobalRepository) {
        aPCommerceBaseActivity.commerceGlobalRepository = commerceGlobalRepository;
    }

    public static void injectEnvironment(APCommerceBaseActivity aPCommerceBaseActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        aPCommerceBaseActivity.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(APCommerceBaseActivity aPCommerceBaseActivity, com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager globalResourceManager) {
        aPCommerceBaseActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectPassesResourceManager(APCommerceBaseActivity aPCommerceBaseActivity, PassesResourceManager passesResourceManager) {
        aPCommerceBaseActivity.passesResourceManager = passesResourceManager;
    }

    public static void injectRemoteConfiguration(APCommerceBaseActivity aPCommerceBaseActivity, RemoteConfiguration remoteConfiguration) {
        aPCommerceBaseActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTicketSalesAvailability(APCommerceBaseActivity aPCommerceBaseActivity, h hVar) {
        aPCommerceBaseActivity.ticketSalesAvailability = hVar;
    }

    public void injectMembers(APCommerceBaseActivity aPCommerceBaseActivity) {
        e.e(aPCommerceBaseActivity, (StickyEventBus) this.busProvider.get());
        e.d(aPCommerceBaseActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(aPCommerceBaseActivity, (c.b) this.navigationListenerProvider.get());
        e.b(aPCommerceBaseActivity, (k) this.analyticsHelperProvider.get());
        e.f(aPCommerceBaseActivity, (o) this.crashHelperProvider.get());
        e.a(aPCommerceBaseActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(aPCommerceBaseActivity, (f) this.androidInjectorProvider.get());
        e.h(aPCommerceBaseActivity, (Optional) this.screenReporterProvider.get());
        e.i(aPCommerceBaseActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(aPCommerceBaseActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(aPCommerceBaseActivity, (x) this.timeProvider.get());
        g.a(aPCommerceBaseActivity, (i0) this.navigationBarStrategyProvider.get());
        SalesActivity_MembersInjector.injectParkAppConfiguration(aPCommerceBaseActivity, (n) this.parkAppConfigurationProvider.get());
        SalesActivity_MembersInjector.injectRemoteConfiguration(aPCommerceBaseActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAppVersionUtils(aPCommerceBaseActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SalesActivity_MembersInjector.injectCommerceHybridConfiguration(aPCommerceBaseActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        SalesActivity_MembersInjector.injectGlobalResourceManager(aPCommerceBaseActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        SalesActivity_MembersInjector.injectUnifiedCheckoutSecretConfig(aPCommerceBaseActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        SalesActivity_MembersInjector.injectUniversalCheckoutDataManager(aPCommerceBaseActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        SalesActivity_MembersInjector.injectProfileConfiguration(aPCommerceBaseActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAbTestingHelper(aPCommerceBaseActivity, (a) this.abTestingHelperProvider.get());
        SalesActivity_MembersInjector.injectProfileManager(aPCommerceBaseActivity, (ProfileManager) this.profileManagerProvider.get());
        injectApCommerceConfiguration(aPCommerceBaseActivity, (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
        injectEnvironment(aPCommerceBaseActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectCheckoutResourceManager(aPCommerceBaseActivity, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectRemoteConfiguration(aPCommerceBaseActivity, (RemoteConfiguration) this.remoteConfigurationProvider2.get());
        injectAppVersionUtils(aPCommerceBaseActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider2.get());
        injectTicketSalesAvailability(aPCommerceBaseActivity, (h) this.ticketSalesAvailabilityProvider.get());
        injectCommerceGlobalRepository(aPCommerceBaseActivity, (CommerceGlobalRepository) this.commerceGlobalRepositoryProvider.get());
        injectGlobalResourceManager(aPCommerceBaseActivity, (com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager) this.globalResourceManagerProvider2.get());
        injectPassesResourceManager(aPCommerceBaseActivity, (PassesResourceManager) this.passesResourceManagerProvider.get());
    }
}
