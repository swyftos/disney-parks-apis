package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.presenter.APIRepoImplementation;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideAPIRepoImplementationFactory implements Factory<APIRepoImplementation> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<DclApiClientHelper> dclApiClientHelperProvider;
    private final Provider<AtHomeConfigPreference> environmentProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final DCLProfileModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;
    private final Provider<ResponseErrorHelper> responseErrorHelperProvider;

    private DCLProfileModule_ProvideAPIRepoImplementationFactory(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        this.module = module;
        this.dclApiClientHelperProvider = dclApiClientHelperProvider;
        this.environmentProvider = environmentProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.requestMetricsAnalyticsProvider = requestMetricsAnalyticsProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.responseErrorHelperProvider = responseErrorHelperProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APIRepoImplementation m424get() {
        return provideAPIRepoImplementation(this.module, (DclApiClientHelper) this.dclApiClientHelperProvider.get(), (AtHomeConfigPreference) this.environmentProvider.get(), (ApiHeaderProvider) this.apiHeaderProvider.get(), (RequestMetricsAnalytics) this.requestMetricsAnalyticsProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ResponseErrorHelper) this.responseErrorHelperProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get());
    }

    public static DCLProfileModule_ProvideAPIRepoImplementationFactory create(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        return new DCLProfileModule_ProvideAPIRepoImplementationFactory(module, dclApiClientHelperProvider, environmentProvider, apiHeaderProvider, requestMetricsAnalyticsProvider, gtmConfigProvider, parkAppConfigurationProvider, responseErrorHelperProvider, atHomeGuestDataProvider);
    }

    public static APIRepoImplementation provideAPIRepoImplementation(DCLProfileModule instance, DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, GtmConfig gtmConfig, ParkAppConfiguration parkAppConfiguration, ResponseErrorHelper responseErrorHelper, AtHomeGuestData atHomeGuestData) {
        return (APIRepoImplementation) Preconditions.checkNotNullFromProvides(instance.provideAPIRepoImplementation(dclApiClientHelper, environment, apiHeaderProvider, requestMetricsAnalytics, gtmConfig, parkAppConfiguration, responseErrorHelper, atHomeGuestData));
    }
}
