package com.go.disney.disneycruise.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.util.DebugProxyInstaller;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideDebugProxyInstallerFactory implements Factory<DebugProxyInstaller> {
    private final DclCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<ProxyConfigurations> proxyConfigurationsProvider;

    private DclCommonsModule_ProvideDebugProxyInstallerFactory(DclCommonsModule dclCommonsModule, Provider<ParkAppConfiguration> provider, Provider<ProxyConfigurations> provider2) {
        this.module = dclCommonsModule;
        this.parkAppConfigurationProvider = provider;
        this.proxyConfigurationsProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DebugProxyInstaller m1069get() {
        return provideDebugProxyInstaller(this.module, (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ProxyConfigurations) this.proxyConfigurationsProvider.get());
    }

    public static DclCommonsModule_ProvideDebugProxyInstallerFactory create(DclCommonsModule dclCommonsModule, Provider<ParkAppConfiguration> provider, Provider<ProxyConfigurations> provider2) {
        return new DclCommonsModule_ProvideDebugProxyInstallerFactory(dclCommonsModule, provider, provider2);
    }

    public static DebugProxyInstaller provideDebugProxyInstaller(DclCommonsModule dclCommonsModule, ParkAppConfiguration parkAppConfiguration, ProxyConfigurations proxyConfigurations) {
        return (DebugProxyInstaller) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideDebugProxyInstaller(parkAppConfiguration, proxyConfigurations));
    }
}
