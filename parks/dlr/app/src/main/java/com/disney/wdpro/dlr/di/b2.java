package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b2 implements tk0.e<x70.a> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final a1 module;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<UniversalCheckoutEnvironment> ucEnvironmentProvider;
    private final tk0.j<UniversalCheckoutConfiguration> universalCheckoutConfigurationProvider;
    private final tk0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private b2(a1 a1Var, tk0.j<RemoteConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<ProfileManager> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5, tk0.j<UniversalCheckoutEnvironment> jVar6, tk0.j<UniversalCheckoutDataManager> jVar7, tk0.j<UniversalCheckoutConfiguration> jVar8, tk0.j<CommerceHybridSecretConfig> jVar9, tk0.j<GlobalResourceManager> jVar10) {
        this.module = a1Var;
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

    public static b2 a(a1 a1Var, tk0.j<RemoteConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<ProfileManager> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5, tk0.j<UniversalCheckoutEnvironment> jVar6, tk0.j<UniversalCheckoutDataManager> jVar7, tk0.j<UniversalCheckoutConfiguration> jVar8, tk0.j<CommerceHybridSecretConfig> jVar9, tk0.j<GlobalResourceManager> jVar10) {
        return new b2(a1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static x70.a c(a1 a1Var, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, UniversalCheckoutEnvironment universalCheckoutEnvironment, UniversalCheckoutDataManager universalCheckoutDataManager, UniversalCheckoutConfiguration universalCheckoutConfiguration, CommerceHybridSecretConfig commerceHybridSecretConfig, GlobalResourceManager globalResourceManager) {
        return (x70.a) tk0.i.e(a1Var.C(remoteConfiguration, aVar, fVar, profileManager, kVar, universalCheckoutEnvironment, universalCheckoutDataManager, universalCheckoutConfiguration, commerceHybridSecretConfig, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x70.a get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (UniversalCheckoutEnvironment) this.ucEnvironmentProvider.get(), (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get(), (UniversalCheckoutConfiguration) this.universalCheckoutConfigurationProvider.get(), (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
