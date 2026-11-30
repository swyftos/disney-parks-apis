package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class ChaseActivity_MembersInjector implements sk0.b<ChaseActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final tk0.j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<CommerceHybridEnvironment> environmentProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private ChaseActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<x> jVar11, tk0.j<i0> jVar12, tk0.j<CommerceHybridEnvironment> jVar13, tk0.j<ProfileManager> jVar14, tk0.j<ProfileConfiguration> jVar15, tk0.j<UniversalCheckoutDataManager> jVar16, tk0.j<CommerceHybridConfiguration> jVar17, tk0.j<RemoteConfiguration> jVar18, tk0.j<com.disney.wdpro.commons.utils.a> jVar19, tk0.j<CommerceHybridSecretConfig> jVar20, tk0.j<GlobalResourceManager> jVar21) {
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

    public static sk0.b<ChaseActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<x> jVar11, tk0.j<i0> jVar12, tk0.j<CommerceHybridEnvironment> jVar13, tk0.j<ProfileManager> jVar14, tk0.j<ProfileConfiguration> jVar15, tk0.j<UniversalCheckoutDataManager> jVar16, tk0.j<CommerceHybridConfiguration> jVar17, tk0.j<RemoteConfiguration> jVar18, tk0.j<com.disney.wdpro.commons.utils.a> jVar19, tk0.j<CommerceHybridSecretConfig> jVar20, tk0.j<GlobalResourceManager> jVar21) {
        return new ChaseActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static void injectAppVersionUtils(ChaseActivity chaseActivity, com.disney.wdpro.commons.utils.a aVar) {
        chaseActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(ChaseActivity chaseActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        chaseActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommerceHybridSecretConfig(ChaseActivity chaseActivity, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        chaseActivity.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(ChaseActivity chaseActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        chaseActivity.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(ChaseActivity chaseActivity, GlobalResourceManager globalResourceManager) {
        chaseActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileConfiguration(ChaseActivity chaseActivity, ProfileConfiguration profileConfiguration) {
        chaseActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(ChaseActivity chaseActivity, ProfileManager profileManager) {
        chaseActivity.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(ChaseActivity chaseActivity, RemoteConfiguration remoteConfiguration) {
        chaseActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(ChaseActivity chaseActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        chaseActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(ChaseActivity chaseActivity) {
        com.disney.wdpro.commons.e.e(chaseActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(chaseActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(chaseActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(chaseActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(chaseActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(chaseActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(chaseActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(chaseActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(chaseActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(chaseActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(chaseActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(chaseActivity, (i0) this.navigationBarStrategyProvider.get());
        injectEnvironment(chaseActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectProfileManager(chaseActivity, (ProfileManager) this.profileManagerProvider.get());
        injectProfileConfiguration(chaseActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(chaseActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridConfiguration(chaseActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectRemoteConfiguration(chaseActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(chaseActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommerceHybridSecretConfig(chaseActivity, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(chaseActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
