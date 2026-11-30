package com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities;

import com.disney.wdpro.analytics.k;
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
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class APHybridActivity_MembersInjector implements im0.b<APHybridActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private APHybridActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CommerceHybridEnvironment> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<ProfileManager> jVar16, j<ProfileConfiguration> jVar17, j<UniversalCheckoutDataManager> jVar18, j<CommerceHybridConfiguration> jVar19, j<CommerceHybridSecretConfig> jVar20, j<GlobalResourceManager> jVar21) {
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
        this.remoteConfigurationProvider = jVar14;
        this.appVersionUtilsProvider = jVar15;
        this.profileManagerProvider = jVar16;
        this.profileConfigurationProvider = jVar17;
        this.universalCheckoutDataManagerProvider = jVar18;
        this.commerceHybridConfigurationProvider = jVar19;
        this.commerceHybridSecretConfigProvider = jVar20;
        this.globalResourceManagerProvider = jVar21;
    }

    public static im0.b<APHybridActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CommerceHybridEnvironment> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<ProfileManager> jVar16, j<ProfileConfiguration> jVar17, j<UniversalCheckoutDataManager> jVar18, j<CommerceHybridConfiguration> jVar19, j<CommerceHybridSecretConfig> jVar20, j<GlobalResourceManager> jVar21) {
        return new APHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static void injectAppVersionUtils(APHybridActivity aPHybridActivity, com.disney.wdpro.commons.utils.a aVar) {
        aPHybridActivity.appVersionUtils = aVar;
    }

    public static void injectCommerceHybridConfiguration(APHybridActivity aPHybridActivity, CommerceHybridConfiguration commerceHybridConfiguration) {
        aPHybridActivity.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public static void injectCommerceHybridSecretConfig(APHybridActivity aPHybridActivity, CommerceHybridSecretConfig commerceHybridSecretConfig) {
        aPHybridActivity.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public static void injectEnvironment(APHybridActivity aPHybridActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        aPHybridActivity.environment = commerceHybridEnvironment;
    }

    public static void injectGlobalResourceManager(APHybridActivity aPHybridActivity, GlobalResourceManager globalResourceManager) {
        aPHybridActivity.globalResourceManager = globalResourceManager;
    }

    public static void injectProfileConfiguration(APHybridActivity aPHybridActivity, ProfileConfiguration profileConfiguration) {
        aPHybridActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(APHybridActivity aPHybridActivity, ProfileManager profileManager) {
        aPHybridActivity.profileManager = profileManager;
    }

    public static void injectRemoteConfiguration(APHybridActivity aPHybridActivity, RemoteConfiguration remoteConfiguration) {
        aPHybridActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectUniversalCheckoutDataManager(APHybridActivity aPHybridActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        aPHybridActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(APHybridActivity aPHybridActivity) {
        com.disney.wdpro.commons.e.e(aPHybridActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(aPHybridActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(aPHybridActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(aPHybridActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(aPHybridActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(aPHybridActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(aPHybridActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(aPHybridActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(aPHybridActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(aPHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(aPHybridActivity, (x) this.timeProvider.get());
        g.a(aPHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectEnvironment(aPHybridActivity, (CommerceHybridEnvironment) this.environmentProvider.get());
        injectRemoteConfiguration(aPHybridActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(aPHybridActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectProfileManager(aPHybridActivity, (ProfileManager) this.profileManagerProvider.get());
        injectProfileConfiguration(aPHybridActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(aPHybridActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectCommerceHybridConfiguration(aPHybridActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        injectCommerceHybridSecretConfig(aPHybridActivity, (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get());
        injectGlobalResourceManager(aPHybridActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
