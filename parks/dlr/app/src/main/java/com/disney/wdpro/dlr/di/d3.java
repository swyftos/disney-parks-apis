package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d3 implements tk0.e<ProfileConfiguration> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<DLREnvironment> environmentProvider;
    private final a1 module;
    private final tk0.j<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProviderImpProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private d3(a1 a1Var, tk0.j<RemoteConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<DLRSecretConfig> jVar3, tk0.j<DLREnvironment> jVar4, tk0.j<ProfileNavEntriesBuilderProviderImpl> jVar5) {
        this.module = a1Var;
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.dlrSecretConfigProvider = jVar3;
        this.environmentProvider = jVar4;
        this.profileNavEntriesBuilderProviderImpProvider = jVar5;
    }

    public static d3 a(a1 a1Var, tk0.j<RemoteConfiguration> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<DLRSecretConfig> jVar3, tk0.j<DLREnvironment> jVar4, tk0.j<ProfileNavEntriesBuilderProviderImpl> jVar5) {
        return new d3(a1Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ProfileConfiguration c(a1 a1Var, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, DLRSecretConfig dLRSecretConfig, DLREnvironment dLREnvironment, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl) {
        return (ProfileConfiguration) tk0.i.e(a1Var.e0(remoteConfiguration, aVar, dLRSecretConfig, dLREnvironment, profileNavEntriesBuilderProviderImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileConfiguration get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), (DLREnvironment) this.environmentProvider.get(), (ProfileNavEntriesBuilderProviderImpl) this.profileNavEntriesBuilderProviderImpProvider.get());
    }
}
