package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.handlers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class UCLifecycleHandlerImpl_Factory implements e<UCLifecycleHandlerImpl> {
    private final j<k> analyticsHelperProvider;
    private final j<a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CommerceHybridSecretConfig> commerceHybridSecretConfigProvider;
    private final j<UniversalCheckoutConfiguration> configurationProvider;
    private final j<UniversalCheckoutEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private UCLifecycleHandlerImpl_Factory(j<RemoteConfiguration> jVar, j<a> jVar2, j<AuthenticationManager> jVar3, j<ProfileManager> jVar4, j<k> jVar5, j<UniversalCheckoutEnvironment> jVar6, j<UniversalCheckoutDataManager> jVar7, j<UniversalCheckoutConfiguration> jVar8, j<CommerceHybridSecretConfig> jVar9, j<GlobalResourceManager> jVar10) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.environmentProvider = jVar6;
        this.universalCheckoutDataManagerProvider = jVar7;
        this.configurationProvider = jVar8;
        this.commerceHybridSecretConfigProvider = jVar9;
        this.globalResourceManagerProvider = jVar10;
    }

    public static UCLifecycleHandlerImpl_Factory create(j<RemoteConfiguration> jVar, j<a> jVar2, j<AuthenticationManager> jVar3, j<ProfileManager> jVar4, j<k> jVar5, j<UniversalCheckoutEnvironment> jVar6, j<UniversalCheckoutDataManager> jVar7, j<UniversalCheckoutConfiguration> jVar8, j<CommerceHybridSecretConfig> jVar9, j<GlobalResourceManager> jVar10) {
        return new UCLifecycleHandlerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static UCLifecycleHandlerImpl newInstance(RemoteConfiguration remoteConfiguration, a aVar, AuthenticationManager authenticationManager, ProfileManager profileManager, k kVar, UniversalCheckoutEnvironment universalCheckoutEnvironment, UniversalCheckoutDataManager universalCheckoutDataManager, UniversalCheckoutConfiguration universalCheckoutConfiguration, CommerceHybridSecretConfig commerceHybridSecretConfig, GlobalResourceManager globalResourceManager) {
        return new UCLifecycleHandlerImpl(remoteConfiguration, aVar, authenticationManager, profileManager, kVar, universalCheckoutEnvironment, universalCheckoutDataManager, universalCheckoutConfiguration, commerceHybridSecretConfig, globalResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UCLifecycleHandlerImpl m34get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (UniversalCheckoutEnvironment) this.environmentProvider.get(), (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get(), (UniversalCheckoutConfiguration) this.configurationProvider.get(), (CommerceHybridSecretConfig) this.commerceHybridSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
