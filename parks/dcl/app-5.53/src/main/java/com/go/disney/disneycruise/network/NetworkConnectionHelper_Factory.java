package com.go.disney.disneycruise.network;

import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NetworkConnectionHelper_Factory implements Factory<NetworkConnectionHelper> {
    private final Provider<ConnectivityManager> connectivityManagerProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<WifiManager> wifiManagerProvider;

    private NetworkConnectionHelper_Factory(Provider<ConnectivityManager> provider, Provider<WifiManager> provider2, Provider<GtmConfig> provider3) {
        this.connectivityManagerProvider = provider;
        this.wifiManagerProvider = provider2;
        this.gtmConfigProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NetworkConnectionHelper m1151get() {
        return newInstance((ConnectivityManager) this.connectivityManagerProvider.get(), (WifiManager) this.wifiManagerProvider.get(), (GtmConfig) this.gtmConfigProvider.get());
    }

    public static NetworkConnectionHelper_Factory create(Provider<ConnectivityManager> provider, Provider<WifiManager> provider2, Provider<GtmConfig> provider3) {
        return new NetworkConnectionHelper_Factory(provider, provider2, provider3);
    }

    public static NetworkConnectionHelper newInstance(ConnectivityManager connectivityManager, WifiManager wifiManager, GtmConfig gtmConfig) {
        return new NetworkConnectionHelper(connectivityManager, wifiManager, gtmConfig);
    }
}
