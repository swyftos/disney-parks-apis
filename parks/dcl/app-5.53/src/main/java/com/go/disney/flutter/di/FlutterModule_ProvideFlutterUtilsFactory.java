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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterUtils m1851get() {
        return provideFlutterUtils(this.module, (RemoteConfig) this.remoteConfigProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (GuestData) this.guestDataProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ApiHeaderProvider) this.apiHeaderProvider.get(), (CryptoSecurityUtils) this.cryptoSecurityUtilsProvider.get());
    }

    public static FlutterModule_ProvideFlutterUtilsFactory create(FlutterModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<CryptoSecurityUtils> cryptoSecurityUtilsProvider) {
        return new FlutterModule_ProvideFlutterUtilsFactory(module, remoteConfigProvider, gtmConfigProvider, guestDataProvider, voyageShipDataProvider, parkAppConfigurationProvider, apiHeaderProvider, cryptoSecurityUtilsProvider);
    }

    public static FlutterUtils provideFlutterUtils(FlutterModule instance, RemoteConfig remoteConfig, GtmConfig gtmConfig, GuestData guestData, VoyageShipData voyageShipData, ParkAppConfiguration parkAppConfiguration, ApiHeaderProvider apiHeaderProvider, CryptoSecurityUtils cryptoSecurityUtils) {
        return (FlutterUtils) Preconditions.checkNotNullFromProvides(instance.provideFlutterUtils(remoteConfig, gtmConfig, guestData, voyageShipData, parkAppConfiguration, apiHeaderProvider, cryptoSecurityUtils));
    }
}
