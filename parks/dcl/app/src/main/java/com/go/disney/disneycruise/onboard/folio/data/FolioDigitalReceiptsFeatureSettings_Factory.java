package com.go.disney.disneycruise.onboard.folio.data;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioDigitalReceiptsFeatureSettings_Factory implements Factory<FolioDigitalReceiptsFeatureSettings> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private FolioDigitalReceiptsFeatureSettings_Factory(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.gtmConfigProvider = gtmConfigProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public FolioDigitalReceiptsFeatureSettings get() {
        return newInstance(this.gtmConfigProvider.get(), this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static FolioDigitalReceiptsFeatureSettings_Factory create(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new FolioDigitalReceiptsFeatureSettings_Factory(gtmConfigProvider, remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static FolioDigitalReceiptsFeatureSettings newInstance(GtmConfig gtmConfig, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new FolioDigitalReceiptsFeatureSettings(gtmConfig, remoteConfig, parkAppConfiguration);
    }
}
