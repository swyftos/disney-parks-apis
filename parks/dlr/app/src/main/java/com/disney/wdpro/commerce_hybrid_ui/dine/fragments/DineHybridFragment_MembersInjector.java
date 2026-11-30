package com.disney.wdpro.commerce_hybrid_ui.dine.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class DineHybridFragment_MembersInjector implements sk0.b<DineHybridFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private DineHybridFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridEnvironment> jVar11, j<CommerceHybridConfiguration> jVar12, j<ProfileManager> jVar13, j<UniversalCheckoutDataManager> jVar14, j<v> jVar15, j<CommerceHybridSecretConfig> jVar16, j<GlobalResourceManager> jVar17) {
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
        this.commerceHybridConfigurationProvider = jVar12;
        this.profileManagerProvider = jVar13;
        this.universalCheckoutDataManagerProvider = jVar14;
        this.reachabilityMonitorProvider = jVar15;
        this.commerceHybridSecretConfigProvider = jVar16;
        this.globalResourceManagerProvider = jVar17;
    }

    public static sk0.b<DineHybridFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridEnvironment> jVar11, j<CommerceHybridConfiguration> jVar12, j<ProfileManager> jVar13, j<UniversalCheckoutDataManager> jVar14, j<v> jVar15, j<CommerceHybridSecretConfig> jVar16, j<GlobalResourceManager> jVar17) {
        return new DineHybridFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAppVersionUtils(DineHybridFragment dineHybridFragment, com.disney.wdpro.commons.utils.a aVar) {
        dineHybridFragment.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(DineHybridFragment dineHybridFragment, CommerceHybridConfiguration commerceHybridConfiguration) {
        dineHybridFragment.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommerceHybridSecretConfig(DineHybridFragment dineHybridFragment, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        dineHybridFragment.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(DineHybridFragment dineHybridFragment, CommerceHybridEnvironment commerceHybridEnvironment) {
        dineHybridFragment.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(DineHybridFragment dineHybridFragment, GlobalResourceManager globalResourceManager) {
        dineHybridFragment.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileManager(DineHybridFragment dineHybridFragment, ProfileManager profileManager) {
        dineHybridFragment.profileManager = profileManager;
    }

    public static void injectReachabilityMonitor(DineHybridFragment dineHybridFragment, v vVar) {
        dineHybridFragment.reachabilityMonitor = vVar;
    }

    public static void injectRemoteConfiguration(DineHybridFragment dineHybridFragment, RemoteConfiguration remoteConfiguration) {
        dineHybridFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(DineHybridFragment dineHybridFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        dineHybridFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(DineHybridFragment dineHybridFragment) {
        com.disney.wdpro.commons.g.d(dineHybridFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(dineHybridFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(dineHybridFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(dineHybridFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(dineHybridFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(dineHybridFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(dineHybridFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(dineHybridFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectRemoteConfiguration(dineHybridFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(dineHybridFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectEnvironment(dineHybridFragment, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectCommerceHybridConfiguration(dineHybridFragment, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectProfileManager(dineHybridFragment, (ProfileManager) this.profileManagerProvider.get());
        injectUniversalCheckoutDataManager(dineHybridFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectReachabilityMonitor(dineHybridFragment, (v) this.reachabilityMonitorProvider.get());
        injectCommerceHybridSecretConfig(dineHybridFragment, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(dineHybridFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
