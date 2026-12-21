package com.go.disney.disneycruise.onboard.feature.virtualqueue.data;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueFeatureSettings_Factory implements Factory<VirtualQueueFeatureSettings> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private VirtualQueueFeatureSettings_Factory(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.gtmConfigProvider = gtmConfigProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueFeatureSettings m1473get() {
        return newInstance((GtmConfig) this.gtmConfigProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static VirtualQueueFeatureSettings_Factory create(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new VirtualQueueFeatureSettings_Factory(gtmConfigProvider, remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static VirtualQueueFeatureSettings newInstance(GtmConfig gtmConfig, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new VirtualQueueFeatureSettings(gtmConfig, remoteConfig, parkAppConfiguration);
    }
}
