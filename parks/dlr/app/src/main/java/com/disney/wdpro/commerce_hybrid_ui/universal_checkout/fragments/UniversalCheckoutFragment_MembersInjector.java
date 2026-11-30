package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class UniversalCheckoutFragment_MembersInjector implements sk0.b<UniversalCheckoutFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private UniversalCheckoutFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<CommerceHybridEnvironment> jVar9, j<ProfileManager> jVar10, j<UniversalCheckoutDataManager> jVar11, j<ProfileConfiguration> jVar12, j<CommerceHybridConfiguration> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridSecretConfig> jVar16, j<v> jVar17, j<GlobalResourceManager> jVar18) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.environmentProvider = jVar9;
        this.profileManagerProvider = jVar10;
        this.universalCheckoutDataManagerProvider = jVar11;
        this.profileConfigurationProvider = jVar12;
        this.commerceHybridConfigurationProvider = jVar13;
        this.remoteConfigurationProvider = jVar14;
        this.appVersionUtilsProvider = jVar15;
        this.commerceHybridSecretConfigProvider = jVar16;
        this.reachabilityMonitorProvider = jVar17;
        this.globalResourceManagerProvider = jVar18;
    }

    public static sk0.b<UniversalCheckoutFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<CommerceHybridEnvironment> jVar9, j<ProfileManager> jVar10, j<UniversalCheckoutDataManager> jVar11, j<ProfileConfiguration> jVar12, j<CommerceHybridConfiguration> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridSecretConfig> jVar16, j<v> jVar17, j<GlobalResourceManager> jVar18) {
        return new UniversalCheckoutFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static void injectAppVersionUtils(UniversalCheckoutFragment universalCheckoutFragment, com.disney.wdpro.commons.utils.a aVar) {
        universalCheckoutFragment.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(UniversalCheckoutFragment universalCheckoutFragment, CommerceHybridConfiguration commerceHybridConfiguration) {
        universalCheckoutFragment.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommerceHybridSecretConfig(UniversalCheckoutFragment universalCheckoutFragment, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        universalCheckoutFragment.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(UniversalCheckoutFragment universalCheckoutFragment, CommerceHybridEnvironment commerceHybridEnvironment) {
        universalCheckoutFragment.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(UniversalCheckoutFragment universalCheckoutFragment, GlobalResourceManager globalResourceManager) {
        universalCheckoutFragment.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileConfiguration(UniversalCheckoutFragment universalCheckoutFragment, ProfileConfiguration profileConfiguration) {
        universalCheckoutFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(UniversalCheckoutFragment universalCheckoutFragment, ProfileManager profileManager) {
        universalCheckoutFragment.profileManager = profileManager;
    }

    public static void injectReachabilityMonitor(UniversalCheckoutFragment universalCheckoutFragment, v vVar) {
        universalCheckoutFragment.reachabilityMonitor = vVar;
    }

    public static void injectRemoteConfiguration(UniversalCheckoutFragment universalCheckoutFragment, RemoteConfiguration remoteConfiguration) {
        universalCheckoutFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(UniversalCheckoutFragment universalCheckoutFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        universalCheckoutFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(UniversalCheckoutFragment universalCheckoutFragment) {
        g.d(universalCheckoutFragment, (StickyEventBus) this.busProvider.get());
        g.a(universalCheckoutFragment, (k) this.analyticsHelperProvider.get());
        g.c(universalCheckoutFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(universalCheckoutFragment, (o) this.crashHelperProvider.get());
        g.f(universalCheckoutFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(universalCheckoutFragment, (Optional) this.screenReporterProvider.get());
        g.h(universalCheckoutFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(universalCheckoutFragment, (f) this.androidInjectorProvider.get());
        injectEnvironment(universalCheckoutFragment, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectProfileManager(universalCheckoutFragment, (ProfileManager) this.profileManagerProvider.get());
        injectUniversalCheckoutDataManager(universalCheckoutFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectProfileConfiguration(universalCheckoutFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectCommerceHybridConfiguration(universalCheckoutFragment, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectRemoteConfiguration(universalCheckoutFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(universalCheckoutFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommerceHybridSecretConfig(universalCheckoutFragment, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectReachabilityMonitor(universalCheckoutFragment, (v) this.reachabilityMonitorProvider.get());
        injectGlobalResourceManager(universalCheckoutFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
