package com.go.disney.disneycruise.chat.data.remote.smack.providers;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SmackConfigValues_Factory implements Factory<SmackConfigValues> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<SharedPreferences> prefsProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<String> versionNameProvider;

    private SmackConfigValues_Factory(Provider<SharedPreferences> prefsProvider, Provider<String> versionNameProvider, Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider) {
        this.prefsProvider = prefsProvider;
        this.versionNameProvider = versionNameProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.guestDataProvider = guestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SmackConfigValues m607get() {
        return newInstance((SharedPreferences) this.prefsProvider.get(), (String) this.versionNameProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static SmackConfigValues_Factory create(Provider<SharedPreferences> prefsProvider, Provider<String> versionNameProvider, Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider) {
        return new SmackConfigValues_Factory(prefsProvider, versionNameProvider, gtmConfigProvider, remoteConfigProvider, guestDataProvider);
    }

    public static SmackConfigValues newInstance(SharedPreferences prefs, String versionName, GtmConfig gtmConfig, RemoteConfig remoteConfig, GuestData guestData) {
        return new SmackConfigValues(prefs, versionName, gtmConfig, remoteConfig, guestData);
    }
}
