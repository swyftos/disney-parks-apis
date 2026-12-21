package com.go.disney.disneycruise.onboard.di;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.DclSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideRemoteConfigFactory implements Factory<RemoteConfig> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<ConfigApiClient> configApiClientProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DclSettings> dclSettingsProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<NetworkPreferences> networkPreferencesProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private DclOnBoardCommonsModule_ProvideRemoteConfigFactory(DclOnBoardCommonsModule module, Provider<ConfigApiClient> configApiClientProvider, Provider<DclSettings> dclSettingsProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        this.module = module;
        this.configApiClientProvider = configApiClientProvider;
        this.dclSettingsProvider = dclSettingsProvider;
        this.contextProvider = contextProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.networkPreferencesProvider = networkPreferencesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfig m1401get() {
        return provideRemoteConfig(this.module, (ConfigApiClient) this.configApiClientProvider.get(), (DclSettings) this.dclSettingsProvider.get(), (Context) this.contextProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (AppMetricsHelper) this.appMetricsHelperProvider.get(), (NetworkPreferences) this.networkPreferencesProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideRemoteConfigFactory create(DclOnBoardCommonsModule module, Provider<ConfigApiClient> configApiClientProvider, Provider<DclSettings> dclSettingsProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        return new DclOnBoardCommonsModule_ProvideRemoteConfigFactory(module, configApiClientProvider, dclSettingsProvider, contextProvider, parkAppConfigurationProvider, appMetricsHelperProvider, networkPreferencesProvider);
    }

    public static RemoteConfig provideRemoteConfig(DclOnBoardCommonsModule instance, ConfigApiClient configApiClient, DclSettings dclSettings, Context context, ParkAppConfiguration parkAppConfiguration, AppMetricsHelper appMetricsHelper, NetworkPreferences networkPreferences) {
        return (RemoteConfig) Preconditions.checkNotNullFromProvides(instance.provideRemoteConfig(configApiClient, dclSettings, context, parkAppConfiguration, appMetricsHelper, networkPreferences));
    }
}
