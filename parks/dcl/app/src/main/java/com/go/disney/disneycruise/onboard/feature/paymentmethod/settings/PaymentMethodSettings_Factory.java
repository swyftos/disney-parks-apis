package com.go.disney.disneycruise.onboard.feature.paymentmethod.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentMethodSettings_Factory implements Factory<PaymentMethodSettings> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private PaymentMethodSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public PaymentMethodSettings get() {
        return newInstance(this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static PaymentMethodSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new PaymentMethodSettings_Factory(remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static PaymentMethodSettings newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new PaymentMethodSettings(remoteConfig, parkAppConfiguration);
    }
}
