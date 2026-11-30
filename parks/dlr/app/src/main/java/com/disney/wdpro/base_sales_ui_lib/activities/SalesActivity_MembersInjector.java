package com.disney.wdpro.base_sales_ui_lib.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class SalesActivity_MembersInjector implements sk0.b<SalesActivity> {
    private final j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private SalesActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22) {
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
    }

    public static sk0.b<SalesActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22) {
        return new SalesActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static void injectAbTestingHelper(SalesActivity salesActivity, com.disney.wdpro.analytics.a aVar) {
        salesActivity.abTestingHelper = aVar;
    }

    public static void injectAppVersionUtils(SalesActivity salesActivity, com.disney.wdpro.commons.utils.a aVar) {
        salesActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(SalesActivity salesActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        salesActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectGlobalResourceManager(SalesActivity salesActivity, GlobalResourceManager globalResourceManager) {
        salesActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectParkAppConfiguration(SalesActivity salesActivity, n nVar) {
        salesActivity.parkAppConfiguration = nVar;
    }

    public static void injectProfileConfiguration(SalesActivity salesActivity, ProfileConfiguration profileConfiguration) {
        salesActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(SalesActivity salesActivity, ProfileManager profileManager) {
        salesActivity.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(SalesActivity salesActivity, RemoteConfiguration remoteConfiguration) {
        salesActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUnifiedCheckoutSecretConfig(SalesActivity salesActivity, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig) {
        salesActivity.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
    }

    public static void injectUniversalCheckoutDataManager(SalesActivity salesActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        salesActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(SalesActivity salesActivity) {
        e.e(salesActivity, (StickyEventBus) this.busProvider.get());
        e.d(salesActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(salesActivity, (c.b) this.navigationListenerProvider.get());
        e.b(salesActivity, (k) this.analyticsHelperProvider.get());
        e.f(salesActivity, (o) this.crashHelperProvider.get());
        e.a(salesActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(salesActivity, (f) this.androidInjectorProvider.get());
        e.h(salesActivity, (Optional) this.screenReporterProvider.get());
        e.i(salesActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(salesActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(salesActivity, (x) this.timeProvider.get());
        g.a(salesActivity, (i0) this.navigationBarStrategyProvider.get());
        injectParkAppConfiguration(salesActivity, (n) this.parkAppConfigurationProvider.get());
        injectRemoteConfiguration(salesActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(salesActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommerceHybridConfiguration(salesActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectGlobalResourceManager(salesActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        injectUnifiedCheckoutSecretConfig(salesActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        injectUniversalCheckoutDataManager(salesActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectProfileConfiguration(salesActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectAbTestingHelper(salesActivity, (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get());
        injectProfileManager(salesActivity, (ProfileManager) this.profileManagerProvider.get());
    }
}
