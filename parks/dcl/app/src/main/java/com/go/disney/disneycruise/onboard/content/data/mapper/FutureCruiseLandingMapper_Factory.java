package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseLandingMapper_Factory implements Factory<FutureCruiseLandingMapper> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private FutureCruiseLandingMapper_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseLandingMapper get() {
        return newInstance(this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get(), this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseLandingMapper_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseLandingMapper_Factory(remoteConfigProvider, parkAppConfigurationProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseLandingMapper newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseLandingMapper(remoteConfig, parkAppConfiguration, contentMetricsAnalyticsHelper);
    }
}
