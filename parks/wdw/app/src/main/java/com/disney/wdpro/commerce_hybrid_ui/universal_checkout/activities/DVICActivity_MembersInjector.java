package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class DVICActivity_MembersInjector implements im0.b<DVICActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final jm0.j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<CommerceHybridEnvironment> environmentProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ProfileConfiguration> profileConfigurationProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private DVICActivity_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<x> jVar11, jm0.j<i0> jVar12, jm0.j<CommerceHybridEnvironment> jVar13, jm0.j<ProfileManager> jVar14, jm0.j<ProfileConfiguration> jVar15, jm0.j<UniversalCheckoutDataManager> jVar16, jm0.j<CommerceHybridConfiguration> jVar17, jm0.j<RemoteConfiguration> jVar18, jm0.j<com.disney.wdpro.commons.utils.a> jVar19, jm0.j<CommerceHybridSecretConfig> jVar20, jm0.j<GlobalResourceManager> jVar21) {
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
        this.environmentProvider = jVar13;
        this.profileManagerProvider = jVar14;
        this.profileConfigurationProvider = jVar15;
        this.universalCheckoutDataManagerProvider = jVar16;
        this.commerceHybridConfigurationProvider = jVar17;
        this.remoteConfigurationProvider = jVar18;
        this.appVersionUtilsProvider = jVar19;
        this.commerceHybridSecretConfigProvider = jVar20;
        this.globalResourceManagerProvider = jVar21;
    }

    public static im0.b<DVICActivity> create(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<x> jVar11, jm0.j<i0> jVar12, jm0.j<CommerceHybridEnvironment> jVar13, jm0.j<ProfileManager> jVar14, jm0.j<ProfileConfiguration> jVar15, jm0.j<UniversalCheckoutDataManager> jVar16, jm0.j<CommerceHybridConfiguration> jVar17, jm0.j<RemoteConfiguration> jVar18, jm0.j<com.disney.wdpro.commons.utils.a> jVar19, jm0.j<CommerceHybridSecretConfig> jVar20, jm0.j<GlobalResourceManager> jVar21) {
        return new DVICActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static void injectAppVersionUtils(DVICActivity dVICActivity, com.disney.wdpro.commons.utils.a aVar) {
        dVICActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(DVICActivity dVICActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        dVICActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommerceHybridSecretConfig(DVICActivity dVICActivity, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        dVICActivity.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(DVICActivity dVICActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        dVICActivity.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(DVICActivity dVICActivity, GlobalResourceManager globalResourceManager) {
        dVICActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileConfiguration(DVICActivity dVICActivity, ProfileConfiguration profileConfiguration) {
        dVICActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(DVICActivity dVICActivity, ProfileManager profileManager) {
        dVICActivity.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(DVICActivity dVICActivity, RemoteConfiguration remoteConfiguration) {
        dVICActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(DVICActivity dVICActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        dVICActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(DVICActivity dVICActivity) {
        com.disney.wdpro.commons.e.e(dVICActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(dVICActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(dVICActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(dVICActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(dVICActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(dVICActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(dVICActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(dVICActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(dVICActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(dVICActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(dVICActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(dVICActivity, (i0) this.navigationBarStrategyProvider.get());
        injectEnvironment(dVICActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectProfileManager(dVICActivity, (ProfileManager) this.profileManagerProvider.get());
        injectProfileConfiguration(dVICActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(dVICActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridConfiguration(dVICActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectRemoteConfiguration(dVICActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(dVICActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommerceHybridSecretConfig(dVICActivity, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(dVICActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
