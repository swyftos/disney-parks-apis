package com.go.disney.disneycruise.network;

import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkConnectionHelper_Factory implements Factory<NetworkConnectionHelper> {
    private final Provider<ConnectivityManager> connectivityManagerProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<WifiManager> wifiManagerProvider;

    private NetworkConnectionHelper_Factory(Provider<ConnectivityManager> provider, Provider<WifiManager> provider2, Provider<GtmConfig> provider3) {
        this.connectivityManagerProvider = provider;
        this.wifiManagerProvider = provider2;
        this.gtmConfigProvider = provider3;
    }

    @Override // javax.inject.Provider
    public NetworkConnectionHelper get() {
        return newInstance(this.connectivityManagerProvider.get(), this.wifiManagerProvider.get(), this.gtmConfigProvider.get());
    }

    public static NetworkConnectionHelper_Factory create(Provider<ConnectivityManager> provider, Provider<WifiManager> provider2, Provider<GtmConfig> provider3) {
        return new NetworkConnectionHelper_Factory(provider, provider2, provider3);
    }

    public static NetworkConnectionHelper newInstance(ConnectivityManager connectivityManager, WifiManager wifiManager, GtmConfig gtmConfig) {
        return new NetworkConnectionHelper(connectivityManager, wifiManager, gtmConfig);
    }
}
