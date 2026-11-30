package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment;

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
public final class EnchantingExtrasFragment_MembersInjector implements sk0.b<EnchantingExtrasFragment> {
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

    private EnchantingExtrasFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridEnvironment> jVar11, j<CommerceHybridConfiguration> jVar12, j<ProfileManager> jVar13, j<UniversalCheckoutDataManager> jVar14, j<CommerceHybridSecretConfig> jVar15, j<GlobalResourceManager> jVar16) {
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

    public static sk0.b<EnchantingExtrasFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<CommerceHybridEnvironment> jVar11, j<CommerceHybridConfiguration> jVar12, j<ProfileManager> jVar13, j<UniversalCheckoutDataManager> jVar14, j<CommerceHybridSecretConfig> jVar15, j<GlobalResourceManager> jVar16) {
        return new EnchantingExtrasFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAppVersionUtils(EnchantingExtrasFragment enchantingExtrasFragment, com.disney.wdpro.commons.utils.a aVar) {
        enchantingExtrasFragment.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridSecretConfig(EnchantingExtrasFragment enchantingExtrasFragment, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        enchantingExtrasFragment.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectConfiguration(EnchantingExtrasFragment enchantingExtrasFragment, CommerceHybridConfiguration commerceHybridConfiguration) {
        enchantingExtrasFragment.configuration = commerceHybridConfiguration;
    }

    public static void injectEnvironment(EnchantingExtrasFragment enchantingExtrasFragment, CommerceHybridEnvironment commerceHybridEnvironment) {
        enchantingExtrasFragment.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(EnchantingExtrasFragment enchantingExtrasFragment, GlobalResourceManager globalResourceManager) {
        enchantingExtrasFragment.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileManager(EnchantingExtrasFragment enchantingExtrasFragment, ProfileManager profileManager) {
        enchantingExtrasFragment.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(EnchantingExtrasFragment enchantingExtrasFragment, RemoteConfiguration remoteConfiguration) {
        enchantingExtrasFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(EnchantingExtrasFragment enchantingExtrasFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        enchantingExtrasFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(EnchantingExtrasFragment enchantingExtrasFragment) {
        com.disney.wdpro.commons.g.d(enchantingExtrasFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(enchantingExtrasFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(enchantingExtrasFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(enchantingExtrasFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(enchantingExtrasFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(enchantingExtrasFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(enchantingExtrasFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(enchantingExtrasFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectRemoteConfiguration(enchantingExtrasFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(enchantingExtrasFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectEnvironment(enchantingExtrasFragment, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectConfiguration(enchantingExtrasFragment, (CommerceHybridConfiguration) this.configurationProvider.get());
        injectProfileManager(enchantingExtrasFragment, (ProfileManager) this.profileManagerProvider.get());
        injectUniversalCheckoutDataManager(enchantingExtrasFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridSecretConfig(enchantingExtrasFragment, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(enchantingExtrasFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
