package com.go.disney.flutter.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideFlutterUtilsFactory implements Factory<FlutterUtils> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<GuestData> guestDataProvider;
    private final FlutterModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private FlutterModule_ProvideFlutterUtilsFactory(FlutterModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.guestDataProvider = guestDataProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.cryptoSecurityUtilsProvider = cryptoSecurityUtilsProvider;
    }

    @Override // javax.inject.Provider
    public FlutterUtils get() {
        return provideFlutterUtils(this.module, this.remoteConfigProvider.get(), this.gtmConfigProvider.get(), this.guestDataProvider.get(), this.voyageShipDataProvider.get(), this.parkAppConfigurationProvider.get(), this.apiHeaderProvider.get(), this.cryptoSecurityUtilsProvider.get());
    }

    public static FlutterModule_ProvideFlutterUtilsFactory create(FlutterModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        return new FlutterModule_ProvideFlutterUtilsFactory(module, remoteConfigProvider, gtmConfigProvider, guestDataProvider, voyageShipDataProvider, parkAppConfigurationProvider, apiHeaderProvider, cryptoSecurityUtilsProvider);
    }

    public static FlutterUtils provideFlutterUtils(FlutterModule instance, RemoteConfig remoteConfig, GtmConfig gtmConfig, GuestData guestData, VoyageShipData voyageShipData, ParkAppConfiguration parkAppConfiguration, ApiHeaderProvider apiHeaderProvider, CryptoSecurityUtils cryptoSecurityUtils) {
        return (FlutterUtils) Preconditions.checkNotNullFromProvides(instance.provideFlutterUtils(remoteConfig, gtmConfig, guestData, voyageShipData, parkAppConfiguration, apiHeaderProvider, cryptoSecurityUtils));
    }
}
