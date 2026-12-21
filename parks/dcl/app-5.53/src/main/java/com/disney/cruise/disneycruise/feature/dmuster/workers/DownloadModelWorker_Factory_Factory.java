package com.disney.cruise.disneycruise.feature.dmuster.workers;

import com.disney.cruise.disneycruise.feature.dmuster.DownloadModelNewRelicHandler;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DownloadModelWorker_Factory_Factory implements Factory<DownloadModelWorker.Factory> {
    private final Provider<DownloadModelManager> downloadModelManagerProvider;
    private final Provider<DownloadModelNewRelicHandler> downloadModelNewRelicHandlerProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DownloadModelWorker_Factory_Factory(Provider<DownloadModelManager> downloadModelManagerProvider, Provider<DownloadModelNewRelicHandler> downloadModelNewRelicHandlerProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<GuestData> guestDataProvider) {
        this.downloadModelManagerProvider = downloadModelManagerProvider;
        this.downloadModelNewRelicHandlerProvider = downloadModelNewRelicHandlerProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public DownloadModelWorker.Factory get() {
        return newInstance(this.downloadModelManagerProvider.get(), this.downloadModelNewRelicHandlerProvider.get(), this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get(), this.guestDataProvider.get());
    }

    public static DownloadModelWorker_Factory_Factory create(Provider<DownloadModelManager> downloadModelManagerProvider, Provider<DownloadModelNewRelicHandler> downloadModelNewRelicHandlerProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<GuestData> guestDataProvider) {
        return new DownloadModelWorker_Factory_Factory(downloadModelManagerProvider, downloadModelNewRelicHandlerProvider, remoteConfigProvider, parkAppConfigurationProvider, guestDataProvider);
    }

    public static DownloadModelWorker.Factory newInstance(DownloadModelManager downloadModelManager, DownloadModelNewRelicHandler downloadModelNewRelicHandler, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
        return new DownloadModelWorker.Factory(downloadModelManager, downloadModelNewRelicHandler, remoteConfig, parkAppConfiguration, guestData);
    }
}
