package com.go.disney.disneycruise.onboard.remote;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.settings.DclSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RemoteConfig_Factory implements Factory<RemoteConfig> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<ConfigApiClient> configApiClientProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DclSettings> dclSettingsProvider;
    private final Provider<NetworkPreferences> networkPreferencesProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private RemoteConfig_Factory(Provider<ConfigApiClient> configApiClientProvider, Provider<DclSettings> dclSettingsProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        this.configApiClientProvider = configApiClientProvider;
        this.dclSettingsProvider = dclSettingsProvider;
        this.contextProvider = contextProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.networkPreferencesProvider = networkPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public RemoteConfig get() {
        return newInstance(this.configApiClientProvider.get(), this.dclSettingsProvider.get(), this.contextProvider.get(), this.parkAppConfigurationProvider.get(), this.appMetricsHelperProvider.get(), this.networkPreferencesProvider.get());
    }

    public static RemoteConfig_Factory create(Provider<ConfigApiClient> configApiClientProvider, Provider<DclSettings> dclSettingsProvider, Provider<Context> contextProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        return new RemoteConfig_Factory(configApiClientProvider, dclSettingsProvider, contextProvider, parkAppConfigurationProvider, appMetricsHelperProvider, networkPreferencesProvider);
    }

    public static RemoteConfig newInstance(ConfigApiClient configApiClient, DclSettings dclSettings, Context context, ParkAppConfiguration parkAppConfiguration, AppMetricsHelper appMetricsHelper, NetworkPreferences networkPreferences) {
        return new RemoteConfig(configApiClient, dclSettings, context, parkAppConfiguration, appMetricsHelper, networkPreferences);
    }
}
