package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes32.dex */
public final class k implements jm0.e<x80.a> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final d module;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<UniversalCheckoutEnvironment> ucEnvironmentProvider;
    private final jm0.j<UniversalCheckoutConfiguration> universalCheckoutConfigurationProvider;
    private final jm0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private k(d dVar, jm0.j<RemoteConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<ProfileManager> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<UniversalCheckoutEnvironment> jVar6, jm0.j<UniversalCheckoutDataManager> jVar7, jm0.j<UniversalCheckoutConfiguration> jVar8, jm0.j<CommerceHybridSecretConfig> jVar9, jm0.j<GlobalResourceManager> jVar10) {
        this.module = dVar;
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.ucEnvironmentProvider = jVar6;
        this.universalCheckoutDataManagerProvider = jVar7;
        this.universalCheckoutConfigurationProvider = jVar8;
        this.commerceHybridSecretConfigProvider = jVar9;
        this.globalResourceManagerProvider = jVar10;
    }

    public static k a(d dVar, jm0.j<RemoteConfiguration> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<ProfileManager> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<UniversalCheckoutEnvironment> jVar6, jm0.j<UniversalCheckoutDataManager> jVar7, jm0.j<UniversalCheckoutConfiguration> jVar8, jm0.j<CommerceHybridSecretConfig> jVar9, jm0.j<GlobalResourceManager> jVar10) {
        return new k(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static x80.a c(d dVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, AuthenticationManager authenticationManager, ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, UniversalCheckoutEnvironment universalCheckoutEnvironment, UniversalCheckoutDataManager universalCheckoutDataManager, UniversalCheckoutConfiguration universalCheckoutConfiguration, CommerceHybridSecretConfig commerceHybridSecretConfig, GlobalResourceManager globalResourceManager) {
        return (x80.a) jm0.i.e(dVar.g(remoteConfiguration, aVar, authenticationManager, profileManager, kVar, universalCheckoutEnvironment, universalCheckoutDataManager, universalCheckoutConfiguration, commerceHybridSecretConfig, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x80.a get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (UniversalCheckoutEnvironment) this.ucEnvironmentProvider.get(), (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get(), (UniversalCheckoutConfiguration) this.universalCheckoutConfigurationProvider.get(), (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
