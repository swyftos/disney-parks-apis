package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.remote.AtHomeApiClient;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeModule_ProvideAtHomeApiClientFactory implements Factory<AtHomeApiClient> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<DclApiClientHelper> dclApiClientHelperProvider;
    private final Provider<AtHomeConfigPreference> environmentProvider;
    private final AtHomeModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;

    private AtHomeModule_ProvideAtHomeApiClientFactory(AtHomeModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.module = module;
        this.dclApiClientHelperProvider = dclApiClientHelperProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.environmentProvider = environmentProvider;
        this.requestMetricsAnalyticsProvider = requestMetricsAnalyticsProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeApiClient get() {
        return provideAtHomeApiClient(this.module, this.dclApiClientHelperProvider.get(), this.apiHeaderProvider.get(), this.environmentProvider.get(), this.requestMetricsAnalyticsProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static AtHomeModule_ProvideAtHomeApiClientFactory create(AtHomeModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new AtHomeModule_ProvideAtHomeApiClientFactory(module, dclApiClientHelperProvider, apiHeaderProvider, environmentProvider, requestMetricsAnalyticsProvider, parkAppConfigurationProvider);
    }

    public static AtHomeApiClient provideAtHomeApiClient(AtHomeModule instance, DclApiClientHelper dclApiClientHelper, ApiHeaderProvider apiHeaderProvider, AtHomeConfigPreference environment, RequestMetricsAnalytics requestMetricsAnalytics, ParkAppConfiguration parkAppConfiguration) {
        return (AtHomeApiClient) Preconditions.checkNotNullFromProvides(instance.provideAtHomeApiClient(dclApiClientHelper, apiHeaderProvider, environment, requestMetricsAnalytics, parkAppConfiguration));
    }
}
