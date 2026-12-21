package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FutureCruiseLandingMapper_Factory implements Factory<FutureCruiseLandingMapper> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private FutureCruiseLandingMapper_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FutureCruiseLandingMapper m1208get() {
        return newInstance((RemoteConfig) this.remoteConfigProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ContentMetricsAnalyticsHelper) this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseLandingMapper_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseLandingMapper_Factory(remoteConfigProvider, parkAppConfigurationProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseLandingMapper newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseLandingMapper(remoteConfig, parkAppConfiguration, contentMetricsAnalyticsHelper);
    }
}
